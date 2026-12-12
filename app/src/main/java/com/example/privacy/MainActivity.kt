package com.example.privacy

import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private val vaultKey = "private_setting"
    private lateinit var vault: CryptoVault
    private lateinit var statusText: TextView
    private lateinit var privateSetting: EditText
    private lateinit var saveButton: Button
    private lateinit var clearButton: Button
    private lateinit var unlockButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            window.setHideOverlayWindows(true)
        }

        setContentView(R.layout.activity_main)
        vault = CryptoVault(this)

        statusText = findViewById(R.id.statusText)
        privateSetting = findViewById(R.id.privateSetting)
        saveButton = findViewById(R.id.saveButton)
        clearButton = findViewById(R.id.clearButton)
        unlockButton = findViewById(R.id.unlockButton)

        saveButton.setOnClickListener {
            vault.save(vaultKey, privateSetting.text.toString())
            statusText.setText(R.string.saved)
            privateSetting.text.clear()
        }

        clearButton.setOnClickListener {
            vault.clear()
            privateSetting.text.clear()
            statusText.setText(R.string.cleared)
        }

        unlockButton.setOnClickListener { unlock() }
        lock()
    }

    override fun onPause() {
        super.onPause()
        lock()
    }

    private fun unlock() {
        BiometricGate(this).authenticate(
            onSuccess = {
                statusText.setText(R.string.screen_protected)
                unlockButton.visibility = View.GONE
                privateSetting.visibility = View.VISIBLE
                privateSetting.setText(vault.read(vaultKey).orEmpty())
                privateSetting.setSelection(privateSetting.text.length)
                saveButton.visibility = View.VISIBLE
                clearButton.visibility = View.VISIBLE
            },
            onFailure = { message ->
                statusText.text = message
            }
        )
    }

    private fun lock() {
        if (::statusText.isInitialized) {
            statusText.setText(R.string.locked)
            privateSetting.visibility = View.GONE
            saveButton.visibility = View.GONE
            clearButton.visibility = View.GONE
            unlockButton.visibility = View.VISIBLE
            privateSetting.text.clear()
        }
    }
}
