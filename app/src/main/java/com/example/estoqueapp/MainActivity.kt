package com.example.estoqueapp

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.TextView


class ItemEstoque(
    var nome: String,
    var quantidade: Int,
    var preco: Double
)
class MainActivity : AppCompatActivity() {

    //Lista de Itens
    val listaItens = mutableListOf<ItemEstoque>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //Declaração de variaveis
        val etNome = findViewById<EditText>(R.id.etNome)
        val etQuantidade = findViewById<EditText>(R.id.etQuantidade)
        val etPreco = findViewById<EditText>(R.id.etPreco)
        val btnAdicionar = findViewById<Button>(R.id.btnAdicionar)
        val tvAdicionado = findViewById<TextView>(R.id.tvAdicionado)

        // Ao clicar no botão executar oque estiver entre as chaves (soma total)
        btnAdicionar.setOnClickListener {
            val nome = etNome.text.toString().trim()
            val quantidadeTexto = etQuantidade.text.toString()
            val precoTexto = etPreco.text.toString()

        // verificação de campo vazio
            if (nome.isEmpty() || quantidadeTexto.isEmpty() || precoTexto.isEmpty()) {
                tvAdicionado.text = "Preencha todos os campos!"

            } else {
                //Adicionando itens na lista
                val quantidade = quantidadeTexto.toInt()
                val preco = precoTexto.toDouble()

                val item = ItemEstoque(nome, quantidade, preco)
                listaItens.add(item)
                var texto = "Itens no estoque: " + listaItens.size + "\n"

                tvAdicionado.text = "Preencha todos os campos!"
            }

            // Mostrar itens da lista
            var total = 0.0
            var texto = ""
            for(item in listaItens){
                texto += "Item: ${item.nome}\n"
                texto += "Quantidade: ${item.quantidade}\n"
                texto += "Preço: ${item.preco}\n\n"

                total += item.quantidade * item.preco
            }
            texto += "Valor total do estoque é: $total"
            tvAdicionado.text = texto
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }// fecha Oncreate
} //fecha MainActivity

