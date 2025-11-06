package com.example.quijotedekrypton

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.quijotedekrypton.ui.catalog.CatalogActivity
import androidx.appcompat.widget.Toolbar;

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Abre directamente el catálogo al iniciar la app
        val intent = Intent(this, CatalogActivity::class.java)
        startActivity(intent)

        // Finaliza esta activity para que no vuelva al presionar "atrás"
        finish()
    }
}
