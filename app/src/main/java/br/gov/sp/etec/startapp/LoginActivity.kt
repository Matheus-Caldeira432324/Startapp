package br.gov.sp.etec.startapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val intentHome = Intent(this, HomeActivity::class.java)
        val intentCadastra = Intent(this, CadastroActivity::class.java)

        val edittextEmailLogin = findViewById<EditText>(R.id.edittextEmailLogin)
        val edittextSenhaLogin = findViewById<EditText>(R.id.editTextSenhaLogin)



        val btnLogin = findViewById<Button>(R.id.buttonLogin)
        btnLogin.setOnClickListener {
            if (edittextEmailLogin.text.isEmpty() || edittextSenhaLogin.text.isEmpty()) {
                Toast.makeText(this,"O Email ou senha estão vazios",Toast.LENGTH_LONG).show()
            } else {
                if (edittextEmailLogin.text.toString().equals("teste@teste.com") && edittextSenhaLogin.text.toString().equals("123456")) {
                    startActivity(intentHome)
                } else {
                    Toast.makeText(this,"Os dados estão invalidos",Toast.LENGTH_LONG).show()
                }
            }
        }

        val btnCadastro = findViewById<Button>(R.id.buttonCadastrar)
        btnCadastro.setOnClickListener {
            startActivity(intentCadastra)
        }
    }
}