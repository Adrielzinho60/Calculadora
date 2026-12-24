# Calculadora Android

Aplicativo nativo Android, leve e compatível com Android 6.0 ou superior (inclui Android 11 Go).

## Recursos
- Operações básicas: adição, subtração, multiplicação e divisão.
- Porcentagem, sinal e apagar.
- Interface escura e adaptável.
- Após 10 resultados, mostra uma tela **Premium de demonstração**.
- A tela Premium informa claramente que não existe cobrança e pode ser fechada arrastando o controle até o fim.

> O botão Premium é demonstrativo: não coleta dados, não inicia assinatura e não realiza pagamentos.

## APK
O GitHub Actions compila automaticamente o APK de depuração. Abra a aba **Actions**, selecione a execução mais recente e baixe o artefato `calculadora-debug-apk`.

## Compilar localmente
Com JDK 17, Android SDK e Gradle 8.9:
```bash
gradle assembleDebug
```
O APK será gerado em `app/build/outputs/apk/debug/app-debug.apk`.
