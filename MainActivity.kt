package com.example.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}


open class Account(
    val accountNumber: String,
    val ownerName: String
) {
    //kafsulatori
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Depositi : $$amount . axali odenoba: $$balance")
        } else {
            println("waruatebelia")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("warmatebuli withdrawal  $$amount . balansi: $$balance")
        } else {
            println("warumatebelia")
        }
    }

    fun printInfo() {
        println("Acc Numb: $accountNumber")
        println("Owner: $ownerName")
        println("Balance: $$balance")
        println("  ")
    }

    protected fun decreaseBalance(amount: Double) {
        balance -= amount
    }

    protected fun canWithdraw(amount: Double): Boolean {
        return balance >= amount
    }
}

class SavingsAccount(accountNumber: String, ownerName: String) :
    Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("sheudzlebelia 500ze meti.")
        } else {
            super.withdraw(amount)
        }
    }
}

class VIPAccount(accountNumber: String, ownerName: String, val transactionFee: Double = 2.0) :
    Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val total = amount + transactionFee
        if (canWithdraw(total)) {
            decreaseBalance(total)
            println("VIP withdrawal: $$amount + fee $$transactionFee (Total: $$total)")
        } else {
            println("dafailda")
        }
    }
}

fun main() {
    val savings = SavingsAccount("900000", "zira")
    val vip = VIPAccount("100000", "kotlin")

    savings.deposit(1000.0)
    vip.deposit(1000.0)


    savings.withdraw(600.0) // :/
    savings.withdraw(400.0) // like

    println()

    vip.withdraw(100.0)

    println()

    println("Final info:")
    savings.printInfo()
    vip.printInfo()
}
