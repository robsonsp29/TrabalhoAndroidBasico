package br.robson.com.trabalhoandroidbasico

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var tvJogador1: TextView
    private lateinit var tvJogador2: TextView
    private lateinit var tvPonto1: TextView
    private lateinit var tvPonto2: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvJogador1 = findViewById(R.id.tvJogador1)
        tvJogador2 = findViewById(R.id.tvJogador2)

        tvPonto1 = findViewById(R.id.tvPonto1)
        tvPonto2 = findViewById(R.id.tvPonto2)

        tvJogador1.text = intent.getStringExtra("Jog1")
        tvJogador2.text = intent.getStringExtra("Jog2")

        tvPonto1.text="0"
        tvPonto2.text="0"
    }
    fun btInformarJogadorOnCLick(view: View) {
        val intent = Intent(this, InformarJogadoresActivity::class.java)
            startActivity(intent)
    }

    fun bt11OnCLick(view: View) {
        tvPonto1.text ="1"
    }
    fun bt113nCLick(view: View) {
        tvPonto1.text ="3"
    }
    fun bt16OnCLick(view: View) {
        tvPonto1.text ="6"
    }
    fun bt19OnCLick(view: View) {
        tvPonto1.text ="9"
    }
    fun bt112OnCLick(view: View) {
        tvPonto1.text ="12"
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Marcador de Jogo de Truco")
        builder.setMessage("Jogador 1 Vencedor")
        builder.setPositiveButton("Confirmar"){
            dialog, which ->
            dialog.dismiss()
        }
        val alerta = builder.create()
        alerta.show()

        Toast.makeText(this,"Jogador 2 Vencedor",Toast.LENGTH_SHORT).show()
    }


    fun bt21OnCLick(view: View) {
        tvPonto2.text ="1"
    }
    fun bt23OnCLick(view: View) {
        tvPonto2.text ="3"
    }
    fun bt26OnCLick(view: View) {
        tvPonto2.text ="6"
    }
    fun bt29OnCLick(view: View) {
        tvPonto2.text ="9"
    }

    fun bt212OnCLick(view: View) {
        tvPonto2.text ="12"

        val builder = AlertDialog.Builder(this)
        builder.setTitle("Marcador de Jogo de Truco")
        builder.setMessage("Jogador 2 Vencedor")
        builder.setPositiveButton("Confirmar"){dialog, which ->
            dialog.dismiss()
        }
        val alerta = builder.create()
        alerta.show()

        Toast.makeText(this,"Jogador 2 Vencedor",Toast.LENGTH_SHORT).show()
    }

}
