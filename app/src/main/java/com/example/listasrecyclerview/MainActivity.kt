package com.example.listasrecyclerview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    var personas:ArrayList<Persona>?=null
    var lista:RecyclerView?=null
    var layoutManager:RecyclerView.LayoutManager?=null
    var adaptador:AdaptadorCustom?=null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        personas=ArrayList()
        personas?.add(Persona("wilmer",R.drawable.wapy))
        personas?.add(Persona("Erick",R.drawable.pastel1))
        personas?.add(Persona("David",R.drawable.pastel2))
        personas?.add(Persona("Tomas",R.drawable.restaurante1))
        personas?.add(Persona("cornelio",R.drawable.restaurante2))

        lista=findViewById(R.id.lista)
        layoutManager=LinearLayoutManager(this)
        adaptador=AdaptadorCustom(personas!!)
        lista?.layoutManager=layoutManager
        lista.adapter=adaptador
    }
}