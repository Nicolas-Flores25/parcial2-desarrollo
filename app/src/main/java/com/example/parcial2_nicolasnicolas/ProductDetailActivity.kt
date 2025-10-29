package com.example.parcial2_nicolasnicolas

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.parcial2_nicolasnicolas.databinding.ActivityProductDetailBinding
import com.example.parcial2_nicolasnicolas.model.Product

class dProductDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailBinding

    companion object {
        const val EXTRA_PRODUCT = "extra_product"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_product_detail)

        val product = intent.getParcelableExtra<Product>(EXTRA_PRODUCT)

        if (product != null) {
            binding.product = product
        } else {
            // cuando un prductop es nulo
            finish()
        }
    }
}
