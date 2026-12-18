Deskripsi Project :

Project ini dilakukan pada halaman website https://www.saucedemo.com/ halaman login dan homepage. Dengan menggunakan java sebagai bahasa pemrograman untuk membuat kode automation testing. Selenium sebagai pengujian website melalui browser seperti mengisi username, password, dan klik button login secara otomatis. Cucumber untuk membuat skenario pengujian dengan menggunakan format Gherkin seperti (Given, When, And, Then) agar pengujian lebih mudah dibaca dan dipahami. Gradle untuk mengelola dependencies dan menjalankan task. Page Object Model (POM) yang digunakan untuk memisahkan kode berasarkan halaman website yang diuji, sehingga dapat dengan mudah dikelola.

Tools yang digunakan :
1. Java
2. Gradle
3. Selenium WebDriver
4. Cucumber
5. JUnit

Skenario Uji:
1. Positif Testing : Login menggunakan username dan password yang valid
2. Negatif Testing : Login dengan menggunakan password yang invalid
3. Boundary Testing : Login dengan mengosongkan username dan password

Menjalankan pengujian:
Web auto : ./gradlew cucumber
API auto : ./gradlew apiTest

Reports:
reports/cucumber.html

