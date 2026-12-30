#!/data/data/com.termux/files/usr/bin/bash

if [ -z "$1" ]; then
    echo "❌ Uso: ./deploy.sh \"Mensaje del commit\""
    exit 1
fi

COMMIT_MSG="$1"

echo "🚀 1. Subiendo cambios a GitHub..."
git add .
git commit -m "$COMMIT_MSG"
git push origin main

if [ $? -ne 0 ]; then
    echo "❌ Error al hacer push."
    exit 1
fi

echo "⏳ 2. Esperando compilación en GitHub Actions..."
gh run watch --workflow=build-blood-native.yml

LAST_RUN_STATUS=$(gh run list --workflow=build-blood-native.yml --limit 1 --json conclusion -q '.[0].conclusion')

if [ "$LAST_RUN_STATUS" != "success" ]; then
    echo "❌ Compilación falló. Revisa los logs."
    exit 1
fi

echo "📥 3. Descargando APK..."
gh run download --name filmcraft-blood-apk

echo "📁 4. Moviendo APK a Descargas..."
mkdir -p ~/storage/downloads/FilmCraftBlood
find . -maxdepth 2 -name "*.apk" -exec mv -v {} ~/storage/downloads/FilmCraftBlood/ \;

echo "✅ APK lista en: ~/storage/downloads/FilmCraftBlood/"
