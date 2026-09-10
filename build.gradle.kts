// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
}

// O projeto está num volume FAT32 (msdos), onde o macOS cria arquivos-sombra
// "._nome" que o AGP tenta ler como diretórios de recurso e o build quebra em
// packageDebugResources. Solução: manter os fontes aqui, mas gerar todos os
// intermediários no disco interno (APFS), que não produz esses arquivos.
subprojects {
    layout.buildDirectory.set(
        file("${System.getProperty("user.home")}/AndroidBuilds/AppIdade/$name")
    )
}
