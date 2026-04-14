plugins {
    id("com.android.application")
}

android {
    namespace = "com.multiprocess.power_manager"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.multiprocess.power_manager"
        minSdk = 23
        targetSdk = 33
        versionCode = 2
        versionName = "1.2"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

    //implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.navigation:navigation-fragment:2.7.6")
    implementation("androidx.navigation:navigation-runtime:2.7.6")
    implementation("androidx.appcompat:appcompat:1.6.1")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")

    //Volley est une bibliothèque HTTP qui rend la mise en réseau des applications Android plus facile
    implementation ("com.android.volley:volley:1.2.1")

    implementation ("nl.joery.animatedbottombar:library:1.1.0") //botton navbar

    implementation ("de.hdodenhof:circleimageview:3.1.0")

    implementation ("com.google.code.gson:gson:2.8.9") //Parse value Object

    implementation ("com.caverock:androidsvg:1.4") //svg image
    implementation ("commons-io:commons-io:2.11.0")

    implementation ("com.ramotion.expandingcollection:expanding-collection:0.9.2")

    // implementation ("com.github.ceryle:RadioRealButton:v2.1.1") //image choose

    implementation ("com.github.patgdut:RadioRealButton:v2.1.2") //image choose compatible with androidX

//compatible with androidX
    implementation ("com.github.florent37:singledateandtimepicker:2.2.7")

   // implementation ("com.google.android.gms:play-services:17.0.0")

}