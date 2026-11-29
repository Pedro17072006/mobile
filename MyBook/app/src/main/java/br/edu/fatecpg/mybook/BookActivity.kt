package br.edu.fatecpg.mybook

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton

class BookActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_book)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txvLivro = findViewById<TextView>(R.id.txv_livro)
        val txvAutor = findViewById<TextView>(R.id.txv_autor)
        txvLivro.setText(intent.getStringExtra("titulo_livro"))
        txvAutor.setText(intent.getStringExtra("autor_livro"))

        val fabVoltar = findViewById<FloatingActionButton>(R.id.fab_voltar)
        fabVoltar.setOnClickListener{
            finish()
        }
    }
}