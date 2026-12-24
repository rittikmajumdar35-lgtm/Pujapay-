package com.pujapay.demo

import android.app.Activity
import android.app.AlertDialog
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private var balance = 25000.0
    private val history = mutableListOf<String>()
    private lateinit var root: LinearLayout

    private val purple = Color.rgb(95, 37, 159)
    private val light = Color.rgb(245, 239, 252)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun text(
        value: String,
        size: Float = 16f,
        color: Int = Color.BLACK,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
            setPadding(8, 8, 8, 8)
        }
    }

    private fun button(
        label: String,
        action: () -> Unit
    ): Button {
        return Button(this).apply {
            text = label
            setTextColor(Color.WHITE)
            backgroundTintList =
                android.content.res.ColorStateList.valueOf(purple)
            setOnClickListener { action() }
        }
    }

    private fun showHome() {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(248, 246, 250))
            setPadding(16, 12, 16, 12)
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(20, 24, 20, 24)
            background = GradientDrawable().apply {
                setColor(purple)
                cornerRadius = 28f
            }
        }

        header.addView(text("PujaPay", 30f, Color.WHITE, true))
        header.addView(text("DEMO WALLET", 12f, Color.WHITE))
        header.addView(text("Available Demo Balance", 15f, Color.WHITE))
        header.addView(
            text("₹ ${"%,.2f".format(balance)}", 32f, Color.WHITE, true)
        )
        header.addView(
            text("No real money • Simulation only", 12f, Color.WHITE)
        )

        root.addView(header)

        root.addView(text("Payment Services", 21f, Color.BLACK, true))

        root.addView(button("↗  Send Money", ::sendMoney))
        root.addView(button("▦  Scan & Pay (Demo)", ::showQR))
        root.addView(button("▣  Mobile Recharge", ::recharge))

        root.addView(text("Other Services", 20f, Color.BLACK, true))
        root.addView(text("💡 Electricity Bill (Demo)"))
        root.addView(text("🏦 Bank Services (Demo)"))
        root.addView(text("🎁 Rewards (Demo)"))

        root.addView(text("Recent Transactions", 20f, Color.BLACK, true))
        root.addView(button("View Transaction History", ::showHistory))
        root.addView(button("My Profile", ::showProfile))

        root.addView(
            text(
                "PUJAPAY DEMO • NOT A REAL PAYMENT SERVICE",
                11f,
                Color.GRAY,
                true
            )
        )

        setContentView(
            ScrollView(this).apply {
                addView(root)
            }
        )
    }

    private fun sendMoney() {
        val name = EditText(this).apply {
            hint = "Receiver name"
        }

        val amount = EditText(this).apply {
            hint = "Amount in ₹"
            inputType = 8194
        }

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 8, 24, 8)
            addView(name)
            addView(amount)
            addView(text("Demo only. No actual transfer.", 12f, purple))
        }

        AlertDialog.Builder(this)
            .setTitle("Send Demo Money")
            .setView(box)
            .setPositiveButton("Pay Demo") { _, _ ->
                val value = amount.text.toString().toDoubleOrNull() ?: 0.0

                if (value > 0 && value <= balance) {
                    balance -= value
                    history.add(
                        "Sent to ${name.text.ifBlank { "Demo User" }} : ₹$value"
                    )
                    success("Demo payment successful!")
                } else {
                    success("Invalid amount or insufficient balance.")
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun recharge() {
        val number = EditText(this).apply {
            hint = "10-digit mobile number"
            inputType = 3
        }

        val amount = EditText(this).apply {
            hint = "Recharge amount ₹"
            inputType = 2
            setText("199")
        }

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 8, 24, 8)
            addView(number)
            addView(amount)
        }

        AlertDialog.Builder(this)
            .setTitle("Mobile Recharge Demo")
            .setView(box)
            .setPositiveButton("Recharge Demo") { _, _ ->
                val value = amount.text.toString().toDoubleOrNull() ?: 0.0

                if (number.text.length == 10 &&
                    value > 0 && value <= balance
                ) {
                    balance -= value
                    history.add("Recharge ${number.text} : ₹$value")
                    success("Demo recharge successful!")
                } else {
                    success("Please check mobile number and balance.")
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showQR() {
        AlertDialog.Builder(this)
            .setTitle("PujaPay QR Demo")
            .setMessage(
                "▦ ▣ ▦ ▣ ▦\n" +
                "▣ ▦ ▣ ▦ ▣\n" +
                "▦ ▣ ▦ ▣ ▦\n\n" +
                "Sample QR screen only.\nNo real payment supported."
            )
            .setPositiveButton("Close", null)
            .show()
    }

    private fun showHistory() {
        val content = if (history.isEmpty()) {
            "No demo transactions yet."
        } else {
            history.joinToString("\n\n")
        }

        AlertDialog.Builder(this)
            .setTitle("Transaction History")
            .setMessage(content)
            .setPositiveButton("Close", null)
            .show()
    }

    private fun showProfile() {
        AlertDialog.Builder(this)
            .setTitle("My Profile")
            .setMessage(
                "PujaPay User\n\n" +
                "Account: Demo Account\n" +
                "Version: 1.0\n" +
                "Payment: Simulation only\n\n" +
                "No bank or UPI connection."
            )
            .setPositiveButton("Close", null)
            .show()
    }

    private fun success(message: String) {
        AlertDialog.Builder(this)
            .setTitle("PujaPay Demo")
            .setMessage(message)
            .setPositiveButton("OK") { _, _ ->
                showHome()
            }
            .show()
    }
}
