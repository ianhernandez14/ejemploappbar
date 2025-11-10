package com.example.ejemploappbarmenudialogos

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView
import androidx.drawerlayout.widget.DrawerLayout

class MainActivity : AppCompatActivity()
{
    private lateinit var drawerLayout: DrawerLayout

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        val navigationView = findViewById<NavigationView>(R.id.navigationView)
        drawerLayout = findViewById(R.id.main)

        //Configurar App Bar
        setSupportActionBar(toolbar)

        //Evento del icono del menú
        toolbar.setNavigationOnClickListener{
            drawerLayout.openDrawer(GravityCompat.START)
        }

        //Acciones del menú lateral
        navigationView.setNavigationItemSelectedListener{ item ->

            when(item.itemId)
            {
                R.id.nav_inicio ->
                    Toast.makeText(this, "Inicio", Toast.LENGTH_SHORT).show()
                R.id.nav_perfil ->
                    Toast.makeText(this, "Perfil", Toast.LENGTH_SHORT).show()
                R.id.nav_config ->
                    Toast.makeText(this, "Configuración", Toast.LENGTH_SHORT).show()
            }

            drawerLayout.closeDrawer(GravityCompat.START)
            true
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean
    {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean
    {
        return when(item.itemId)
        {
            R.id.accion_info ->
            {
                mostrarDialogoInfo()
                true
            }
            R.id.accion_salir ->
            {
                mostrarDialogoSalir()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
    private fun mostrarDialogoInfo()
    {
        AlertDialog.Builder(this)
            .setTitle("Acerca de")
            .setMessage("Esta app demuestra AppBar, Menús, Diálogos y un Drawer lateral.")
            .setPositiveButton("Aceptar") { dialog, _ -> dialog.dismiss() }
            .show()
    }
    private fun mostrarDialogoSalir()
    {
        AlertDialog.Builder(this)
            .setTitle("Confirmar salida")
            .setMessage("¿Deseas cerrar la aplicación?")
            .setPositiveButton("Sí") { _, _ -> finish() }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
