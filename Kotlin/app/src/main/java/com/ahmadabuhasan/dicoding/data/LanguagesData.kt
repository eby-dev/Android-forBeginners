package com.ahmadabuhasan.dicoding.data

import com.ahmadabuhasan.dicoding.R
import com.ahmadabuhasan.dicoding.model.Language

object LanguagesData {
    val items: List<Language> = listOf(
        Language(
            name = "JavaScript",
            description = "JavaScript adalah bahasa pemrograman tingkat tinggi yang merupakan salah satu teknologi inti dari World Wide Web. Ini digunakan sebagai bahasa pemrograman sisi klien oleh 97,8 persen dari semua situs web. JavaScript pada awalnya hanya digunakan untuk mengembangkan browser web, tetapi sekarang digunakan untuk penerapan situs web sisi server dan juga aplikasi browser non-web.",
            requiredSkills = "HTML dan CSS untuk menentukan konten dan tata letak halaman web",
            learningUrl = "https://www.javascript.com/",
            imageResId = R.drawable.icon_javascript
        ),
        Language(
            name = "Python",
            description = "Python adalah salah satu bahasa pemrograman yang paling populer saat ini dan mudah dipelajari oleh pemula karena keterbacaannya. Ini adalah bahasa pemrograman sumber terbuka gratis dengan modul dukungan ekstensif dan pengembangan komunitas, integrasi yang mudah dengan layanan web, struktur data yang mudah digunakan, dan aplikasi desktop berbasis GUI. Ini adalah bahasa pemrograman populer untuk machine learning dan aplikasi deep learning.",
            requiredSkills = "Pemecahan masalah, pemikiran abstrak",
            learningUrl = "https://www.python.org/",
            imageResId = R.drawable.icon_python
        ),
        Language(
            name = "Go",
            description = "Go dikembangkan oleh Google pada tahun 2007 untuk API dan aplikasi web. Go baru-baru ini menjadi salah satu bahasa pemrograman yang tumbuh paling cepat karena kesederhanaannya, serta kemampuannya untuk menangani sistem multicore dan jaringan serta basis kode yang masif.",
            requiredSkills = "Mudah dipelajari jika Anda sudah mengetahui setidaknya satu bahasa pemrograman lain; jika tidak, Anda hanya perlu kesabaran dan kemauan untuk belajar.",
            learningUrl = "https://go.dev/",
            imageResId = R.drawable.icon_go
        ),
        Language(
            name = "Java",
            description = "Java adalah salah satu bahasa pemrograman yang paling populer digunakan saat ini.\n\nDimiliki oleh Oracle Corporation, bahasa pemrograman tujuan umum dengan struktur berorientasi objek ini telah menjadi standar untuk aplikasi yang dapat digunakan terlepas dari platform (misalnya, Mac, Windows, Android, iOS, dll.) karena kemampuan Write Once, Run Anywhere (WORA). Akibatnya, Java dikenal karena portabilitasnya di seluruh platform, dari pusat data mainframe hingga smartphone. Saat ini ada lebih dari 3 miliar perangkat yang menjalankan aplikasi yang dibangun dengan Java.",
            requiredSkills = "Pemecahan masalah, pengetahuan tentang struktur berorientasi objek",
            learningUrl = "https://www.java.com/en/",
            imageResId = R.drawable.icon_java
        ),
        Language(
            name = "Kotlin",
            description = "Kotlin adalah bahasa pemrograman tujuan umum yang awalnya dikembangkan dan diresmikan sebagai Project Kotlin oleh JetBrains pada tahun 2011. Versi pertama secara resmi dirilis pada tahun 2016. Ini dapat dioperasikan dengan Java dan mendukung bahasa pemrograman fungsional.",
            requiredSkills = "Pengalaman sebelumnya dengan bahasa pemrograman, khususnya Java",
            learningUrl = "https://kotlinlang.org/",
            imageResId = R.drawable.icon_kotlin
        ),
        Language(
            name = "PHP",
            description = "PHP adalah bahasa pemrograman open-source yang dibuat pada tahun 1990. Banyak pengembang web merasa penting untuk mempelajari PHP, karena bahasa ini digunakan untuk membangun lebih dari 80% situs web di Internet, termasuk situs terkenal seperti Facebook dan Yahoo.",
            requiredSkills = "Sederhana jika Anda memiliki latar belakang bahasa pemrograman, tetapi relatif mudah dipelajari untuk pendatang baru",
            learningUrl = "https://www.php.net/",
            imageResId = R.drawable.icon_php
        ),
        Language(
            name = "C#",
            description = "Dikembangkan oleh Microsoft, C# menjadi terkenal di tahun 2000-an karena mendukung konsep pemrograman berorientasi objek. Ini adalah salah satu bahasa pemrograman yang paling banyak digunakan untuk kerangka .NET. Anders Hejlsberg, pencipta C#, mengatakan bahasa ini lebih mirip C++ daripada Java.",
            requiredSkills = "Pemahaman dasar tentang cara menulis kode",
            learningUrl = "https://www.w3schools.com/cs/index.php",
            imageResId = R.drawable.icon_csharp
        ),
        Language(
            name = "Swift",
            description = "Bahasa pemrograman open-source yang mudah dipelajari, Swift mendukung hampir semua hal mulai dari bahasa pemrograman Objective-C. Swift membutuhkan lebih sedikit keterampilan pengkodean dibandingkan dengan bahasa pemrograman lain, dan dapat digunakan dengan IBM Swift Sandbox dan IBM Bluemix. Swift digunakan di aplikasi iOS populer seperti WordPress, Mozilla Firefox, SoundCloud, dan bahkan di game Flappy Bird.",
            requiredSkills = "Kesediaan untuk meluangkan waktu membaca tutorial; tidak diperlukan pengalaman sebelumnya dengan bahasa pemrograman",
            learningUrl = "https://www.swift.com/",
            imageResId = R.drawable.icon_swift
        ),
        Language(
            name = "R",
            description = "R adalah bahasa open-source yang pada dasarnya merupakan versi berbeda dari bahasa S. Sebagian besar kode yang ditulis pengembang untuk S berjalan di R tanpa modifikasi.",
            requiredSkills = "Lebih mudah jika Anda sudah mengetahui JavaScript atau Python, tetapi disarankan untuk orang yang memiliki pemahaman matematika yang kuat",
            learningUrl = "https://www.r-project.org/",
            imageResId = R.drawable.icon_r
        ),
        Language(
            name = "Ruby",
            description = "Jika Anda ingin memulai dengan bahasa yang dikenal relatif mudah dipelajari, pertimbangkan Ruby. Dikembangkan pada 1990-an, bahasa ini dirancang dengan sintaks yang lebih ramah manusia dan arsitektur berorientasi objek yang mendukung notasi pemrograman prosedural dan fungsional. Kerangka kerja aplikasi web yang diimplementasikan di Ruby adalah Ruby on Rails (RoR).",
            requiredSkills = "Pemecahan masalah, pemikiran abstrak dan kemampuan memvisualisasikan kebutuhan pengguna aplikasi",
            learningUrl = "https://www.ruby-lang.org/en/",
            imageResId = R.drawable.icon_ruby
        ),
        Language(
            name = "C",
            description = "C mungkin adalah bahasa pemrograman tertua dan populer serta merupakan akar dari bahasa pemrograman lain seperti C#, Java, dan JavaScript. C++ adalah versi C yang disempurnakan. Banyak pengembang saat ini mengabaikan pembelajaran C sendiri, sementara yang lain berpikir bahwa belajar C terlebih dahulu memberikan dasar yang berharga untuk pengembangan C++. Kedua bahasa tersebut banyak digunakan dalam ilmu komputer dan pemrograman.",
            requiredSkills = "Digunakan untuk mempelajari dasar-dasar pemrograman pada level hardware terendah",
            learningUrl = "https://www.w3schools.com/c/",
            imageResId = R.drawable.icon_c
        ),
        Language(
            name = "C++",
            description = "Pengembang C dan C++ dapat menggunakan kompiler untuk berbagai platform, membuat aplikasi yang dikembangkan dalam bahasa ini sebagian besar dapat dipindahkan. Baik C dan C++ dianggap sebagai bahasa berkinerja tinggi. Dengan demikian, keduanya banyak digunakan untuk aplikasi yang membutuhkan kinerja tinggi, seperti aplikasi klien/server, produk komersial seperti Firefox dan Adobe, serta video game.",
            requiredSkills = "C++ memungkinkan kontrol yang jauh lebih tinggi daripada bahasa lain",
            learningUrl = "https://www.w3schools.com/cpp/",
            imageResId = R.drawable.icon_cplusplus
        ),
        Language(
            name = "Matlab",
            description = "Matlab adalah bahasa pemrograman berpemilik yang dimiliki oleh MathWorks dan awalnya dirilis pada pertengahan 1980-an. Bahasa ini dibangun khusus untuk digunakan oleh para ilmuwan dan insinyur.",
            requiredSkills = "Pengetahuan dasar tentang pemrograman direkomendasikan, tetapi tidak diperlukan",
            learningUrl = "https://www.mathworks.com/",
            imageResId = R.drawable.icon_matlab
        ),
        Language(
            name = "TypeScript",
            description = "TypeScript dikembangkan pada tahun 2012 oleh Microsoft dan merupakan versi JavaScript bertipe yang cocok untuk basis kode besar. TypeScript digunakan untuk membuat proyek berbasis JavaScript di sisi klien dan server, serta membantu menangkap kesalahan dan mencegah masalah sistemik.",
            requiredSkills = "Pengetahuan dasar tentang JavaScript diperlukan",
            learningUrl = "https://www.typescriptlang.org/",
            imageResId = R.drawable.icon_typescript
        ),
        Language(
            name = "Scala",
            description = "Scala adalah bahasa mesin virtual Java untuk keperluan umum dan aman yang menggabungkan pemrograman berorientasi objek dan fungsional. Scala ideal untuk mengurangi dan menghapus bug dalam aplikasi yang besar dan kompleks.",
            requiredSkills = "Pengetahuan dasar Java, C, C++, atau Python direkomendasikan, tetapi tidak diperlukan",
            learningUrl = "https://www.scala-lang.org/",
            imageResId = R.drawable.icon_scala
        )
    )
}
