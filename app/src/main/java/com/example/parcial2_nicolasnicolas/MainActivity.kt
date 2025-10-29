package com.example.parcial2_nicolasnicolas

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.parcial2_nicolasnicolas.databinding.ActivityMainBinding
import com.example.parcial2_nicolasnicolas.viewmodel.ProductViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: ProductViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        binding.viewModel = viewModel
        binding.lifecycleOwner = this

        binding.saveProductButton.setOnClickListener {
            val name = binding.productName.text.toString()
            val price = binding.productPrice.text.toString()
            val description = binding.productDescription.text.toString()

            if (name.isNotEmpty() && price.isNotEmpty() && description.isNotEmpty()) {
                viewModel.addProduct(name, price, description)
            } else {
                Toast.makeText(this, "Por favor, complete todos los campos :)", Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.addResult.observe(this) { success ->
            if (success) {
                Toast.makeText(this, "Producto guardado con éxito", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, ProductListActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Error al guardar el producto", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
