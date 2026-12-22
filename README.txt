Projekt Android (WebView) dla: Konwerter offline

Jak zrobić APK:
A) Android Studio: File > Open > wybierz ten folder > Build > Build APK(s).
B) Bez instalowania czegokolwiek: wrzuć zawartość do repozytorium GitHub.
   Zakładka Actions > Build APK > po zakończeniu pobierz artefakt "apk".
C) Terminal (Gradle 8.7 + JDK 17 + Android SDK): gradle assembleDebug
   Wynik: app/build/outputs/apk/debug/app-debug.apk

Pliki aplikacji są w app/src/main/assets/.
