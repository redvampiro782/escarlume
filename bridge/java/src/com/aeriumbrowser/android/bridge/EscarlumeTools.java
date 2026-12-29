// Copyright 2026 Escarlume
// SPDX-License-Identifier: GPL-3.0-only

package com.aeriumbrowser.android.bridge;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.chromium.chrome.browser.tab.Tab;
import org.chromium.content_public.browser.LoadUrlParams;
import org.chromium.ui.base.PageTransition;

/**
 * Ferramentas do Rubi: folha própria do Escarlume mostrada quando a camada
 * de interface opcional não está presente. Vidro escuro, rubi só no
 * destaque, nada de caixa cinza genérica.
 */
final class EscarlumeTools {
    private EscarlumeTools() {}

    static View create(Activity activity, Tab tab, Runnable close) {
        LinearLayout root = new LinearLayout(activity);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.BOTTOM);
        root.setBackgroundColor(Color.argb(140, 5, 2, 4));
        root.setOnClickListener(v -> close.run());

        LinearLayout sheet = new LinearLayout(activity);
        sheet.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(activity, 20);
        sheet.setPadding(pad, pad, pad, pad);
        GradientDrawable bg = new GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                new int[] {Color.rgb(38, 10, 18), Color.rgb(14, 6, 10)});
        bg.setCornerRadii(new float[] {dp(activity, 28), dp(activity, 28),
                dp(activity, 28), dp(activity, 28), 0, 0, 0, 0});
        bg.setStroke(dp(activity, 1), Color.rgb(150, 30, 55));
        sheet.setBackground(bg);
        sheet.setOnClickListener(v -> {});

        sheet.addView(title(activity, "◆  Ferramentas do Rubi"));
        sheet.addView(subtitle(activity,
                "Escarlume — nossas funções dentro do motor gigante"));

        sheet.addView(entry(activity, "Extensões de verdade",
                "Bloqueador e kit do Rubi, removível quando quiser",
                () -> open(tab, "chrome://extensions/", close)));
        sheet.addView(entry(activity, "DNS à tua escolha",
                "DNS seguro com provedor escolhido por ti",
                () -> open(tab, "chrome://settings/security", close)));
        sheet.addView(entry(activity, "Laboratório do Rubi",
                "Inspecionar a página sem furar nada de ninguém",
                () -> open(tab, "chrome://inspect/", close)));
        sheet.addView(entry(activity, "Pula-encurtador",
                "Espera o contador e clica no que o site liberar; captcha é teu toque",
                () -> open(tab, "chrome://extensions/", close)));
        sheet.addView(entry(activity, "Download rápido",
                "Baixar em faixas com porcentagem, igual ao nosso navegador",
                () -> open(tab, "chrome://downloads/", close)));
        sheet.addView(entry(activity, "Downloads",
                "Baixar mídia e arquivos com acompanhamento",
                () -> open(tab, "chrome://downloads/", close)));
        sheet.addView(entry(activity, "Sobre o Escarlume",
                "Versão, origem e créditos da licença",
                () -> open(tab, "chrome://version/", close)));

        ScrollView scroll = new ScrollView(activity);
        scroll.addView(sheet);
        root.addView(scroll, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));
        return root;
    }

    private static void open(Tab tab, String url, Runnable close) {
        close.run();
        if (tab != null) {
            tab.loadUrl(new LoadUrlParams(url, PageTransition.TYPED));
        }
    }

    private static TextView title(Activity a, String text) {
        TextView v = new TextView(a);
        v.setText(text);
        v.setTextColor(Color.rgb(255, 214, 224));
        v.setTextSize(22);
        v.setTypeface(Typeface.DEFAULT_BOLD);
        return v;
    }

    private static TextView subtitle(Activity a, String text) {
        TextView v = new TextView(a);
        v.setText(text);
        v.setTextColor(Color.rgb(216, 178, 190));
        v.setTextSize(14);
        v.setPadding(0, dp(a, 4), 0, dp(a, 14));
        return v;
    }

    private static View entry(Activity a, String name, String desc, Runnable action) {
        LinearLayout row = new LinearLayout(a);
        row.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(a, 14);
        row.setPadding(pad, pad, pad, pad);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.argb(90, 255, 255, 255));
        bg.setCornerRadius(dp(a, 18));
        bg.setStroke(dp(a, 1), Color.argb(120, 190, 60, 90));
        row.setBackground(bg);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.bottomMargin = dp(a, 10);
        row.setLayoutParams(lp);
        row.setOnClickListener(v -> action.run());

        TextView n = new TextView(a);
        n.setText(name);
        n.setTextColor(Color.WHITE);
        n.setTextSize(17);
        n.setTypeface(Typeface.DEFAULT_BOLD);
        row.addView(n);

        TextView d = new TextView(a);
        d.setText(desc);
        d.setTextColor(Color.rgb(226, 198, 208));
        d.setTextSize(13);
        row.addView(d);
        return row;
    }

    private static int dp(Activity a, int value) {
        return Math.round(value * a.getResources().getDisplayMetrics().density);
    }
}
