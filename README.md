<div align="center">

<img src="assets/escarlume-rubi.png" width="150" alt="Urso de diamante vermelho rubi do Escarlume">

# Escarlume Chromium

**Launcher e navegador gigante em um app só.**

Home limpa, vidro escuro, rubi só no destaque e extensões de verdade por baixo.

</div>

## O que é

O Escarlume Chromium está sendo construído para juntar duas coisas sem virar um app genérico:

- **Launcher Escarlume** como tela inicial, com home limpa, meio livre para o papel de parede, Central de ferramentas, gestos e volume fino.
- **Navegador Chromium gigante** dentro do mesmo app, com extensões reais da Chrome Web Store e arquivos `.crx`.

A compilação atual é a prova do motor. A identidade final, a launcher integrada e as ferramentas próprias entram nas próximas etapas, antes de qualquer entrega como produto final.

## Ferramentas planejadas

- Extensões reais, com um kit inicial removível escolhido pelo usuário.
- **Ferramentas do Rubi**: download em faixas com porcentagem, baixar mídia segurando o dedo, clonar site em ZIP e limpar rastreio de link.
- **Posturas do Rubi**: Muralha, Equilíbrio e Brisa, ligando conjuntos de extensões e DNS em um toque.
- **Lâminas do Rubi**: scripts próprios para deixar páginas do jeito do usuário.
- Ponte entre launcher e navegador: aba virando atalho na home, download aparecendo na Central e gesto abrindo a aba certa.
- Modo Bolso, abas em repouso, navegação anônima, backup e laboratório interno de inspeção de página.
- DNS seguro com opções escolhidas pelo usuário.

## Estado

- Repositório público do Escarlume Chromium.
- Build de prova do núcleo aberto em andamento no GitHub Actions.
- Ainda não há APK final do Escarlume Chromium para baixar nesta página.
- Não baixe APK de outro projeto achando que é o Escarlume: quando houver uma versão nossa, ela será publicada aqui com o código correspondente e o SHA-256.

## Origem e licença

Este projeto é um fork do núcleo aberto [aerium-browser-core](https://github.com/aerium-browser/aerium-browser-core), construído sobre o Chromium. A origem é mantida nos créditos e nos avisos de licença, mas o produto em construção tem identidade própria: **Escarlume**, com nome, visual, launcher e ferramentas próprias. Nome, logo e pacote do projeto de origem não fazem parte da identidade final do Escarlume.

O código deste repositório segue a licença [GPL-3.0](LICENSE), e o Chromium mantém suas licenças próprias. Cada APK distribuído deve acompanhar o código-fonte correspondente neste repositório público.

## Compilação

A compilação roda pelo workflow **Build** do GitHub Actions, em etapas retomáveis, porque compilar o Chromium completo é pesado demais para uma máquina comum. A configuração atual compila somente o núcleo aberto, sem depender da camada privada de interface do projeto de origem.
