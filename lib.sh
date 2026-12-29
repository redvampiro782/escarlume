# Copyright 2026 Aerium Browser
# SPDX-License-Identifier: GPL-3.0-only

SCRIPT_DIR=$(realpath "$(dirname "$0")")
export SCRIPT_DIR

set_keys() {
    local dir="$SCRIPT_DIR/keys"
    mkdir -p "$dir"
    if [ -n "${LOCAL_TEST_JKS:-}" ] && [ -n "${STORE_TEST_JKS:-}" ]; then
        printf '%s' "$LOCAL_TEST_JKS" | base64 -d > "$dir/local.properties"
        printf '%s' "$STORE_TEST_JKS" | base64 -d > "$dir/test.jks"
    else
        # Kairuma fork: no signing secrets configured yet. Generate a
        # throwaway proof key so the build can finish; replace with the
        # real Kairuma keystore via secrets before any public release.
        local pass="kairuma-proof"
        keytool -genkeypair -keystore "$dir/test.jks" -storepass "$pass" \
            -keypass "$pass" -alias kairuma -keyalg RSA -keysize 2048 \
            -validity 3650 -dname "CN=Kairuma" > /dev/null 2>&1
        printf 'storePassword=%s\nkeyPassword=%s\nkeyAlias=kairuma\n' \
            "$pass" "$pass" > "$dir/local.properties"
    fi
    unset LOCAL_TEST_JKS STORE_TEST_JKS
}

sign_apk() {
    local signer
    signer=$(ls -d "$ANDROID_HOME"/build-tools/*/apksigner 2>/dev/null | sort -V | tail -n1)
    if [ -z "$signer" ]; then
        echo "[aerium] FATAL: apksigner not found under $ANDROID_HOME/build-tools" >&2
        exit 1
    fi
    (
        set -a
        . "$SCRIPT_DIR/keys/local.properties"
        "$signer" sign --ks "$SCRIPT_DIR/keys/test.jks" --ks-key-alias "$keyAlias" \
            --ks-pass "pass:$storePassword" --key-pass "pass:$keyPassword" --out "$2" "$1"
    ) || exit 1
}

sign_bundle() {
    local signer
    signer=$(command -v jarsigner || true)
    if [ -z "$signer" ]; then
        echo "[aerium] FATAL: jarsigner not found" >&2
        exit 1
    fi
    cp "$1" "$2"
    (
        set -a
        . "$SCRIPT_DIR/keys/local.properties"
        "$signer" -keystore "$SCRIPT_DIR/keys/test.jks" -storepass:env storePassword \
            -keypass:env keyPassword "$2" "$keyAlias" > /dev/null
        "$signer" -verify "$2" | grep -q 'jar verified'
    ) || {
        rm -f "$2"
        echo "[aerium] FATAL: the bundle could not be signed" >&2
        exit 1
    }
}
