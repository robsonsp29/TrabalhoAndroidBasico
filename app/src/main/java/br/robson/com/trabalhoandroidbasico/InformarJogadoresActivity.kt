package br.robson.com.trabalhoandroidbasico

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.view.View
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class InformarJogadoresActivity : AppCompatActivity() {

    private lateinit var etJogador1: EditText
    private lateinit var etJogador2: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_informar_jogadores)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etJogador1 = findViewById(R.id.etJogador1)
        etJogador2 = findViewById(R.id.etJogador2)



    }

    fun btConfirmarJogador(view: View) {
        val intent = Intent(this, MainActivity::class.java)
        intent.putExtra("Jog1",etJogador1.text.toString())
        intent.putExtra("Jog2",etJogador2.text.toString())
        startActivity(intent)
    }
}