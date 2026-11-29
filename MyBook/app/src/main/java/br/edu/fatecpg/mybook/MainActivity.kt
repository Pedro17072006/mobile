package br.edu.fatecpg.mybook

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val btnEnviar = findViewById<Button>(R.id.btn_enviar)
        val edtTitulo = findViewById<EditText>(R.id.edt_titulo)
        val edtAutor = findViewById<EditText>(R.id.edt_autor)

        btnEnviar.setOnClickListener {
            val intent = Intent(this, BookActivity::class.java)
            intent.putExtra("titulo_livro", edtTitulo.text.toString())
            intent.putExtra("autor_livro", edtAutor.text.toString())
            startActivity(intent)
        }
    }
}