package com.example.mobilelabtasks

import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.FragmentActivity

class MenuActivity : FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        title = "Menu Samples"

        val contextText = findViewById<TextView>(R.id.context_text)
        registerForContextMenu(contextText)

        val popupButton = findViewById<Button>(R.id.btn_popup)

        popupButton.setOnClickListener {
            val popup = PopupMenu(this, popupButton)

            popup.menu.add("Edit")
            popup.menu.add("Share")
            popup.menu.add("Delete")

            popup.setOnMenuItemClickListener { item ->
                showMessage("${item.title} selected")
                true
            }

            popup.show()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_search -> {
                showMessage("Search selected")
                true
            }

            R.id.menu_settings -> {
                showMessage("Settings selected")
                true
            }

            R.id.menu_help -> {
                showMessage("Help selected")
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onCreateContextMenu(
        menu: ContextMenu,
        v: View,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)

        menu.setHeaderTitle("Context Menu")
        menu.add(0, 1, 0, "Copy")
        menu.add(0, 2, 1, "Share")
        menu.add(0, 3, 2, "Delete")
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            1 -> {
                showMessage("Copy selected")
                true
            }

            2 -> {
                showMessage("Share selected")
                true
            }

            3 -> {
                showMessage("Delete selected")
                true
            }

            else -> super.onContextItemSelected(item)
        }
    }

    private fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
