package com.appmaster.app

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private lateinit var emailInput: EditText
    private lateinit var passwordInput: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(buildLoginLayout())
    }

    private fun buildLoginLayout(): View {
        val scrollView = ScrollView(this).apply {
            setBackgroundColor(Color.parseColor("#F5F5F5"))
            isFillViewport = true
        }

        val rootLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(32), dp(48), dp(32), dp(48))
        }

        val logoIcon = ImageView(this).apply {
            setImageResource(android.R.drawable.sym_def_app_icon)
            layoutParams = LinearLayout.LayoutParams(dp(96), dp(96)).apply {
                gravity = Gravity.CENTER_HORIZONTAL
                bottomMargin = dp(16)
            }
        }

        val titleText = TextView(this).apply {
            text = "AppMaster"
            textSize = 28f
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.parseColor("#1565C0"))
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(8)
            }
        }

        val subtitleText = TextView(this).apply {
            text = "Faça login para continuar"
            textSize = 16f
            setTextColor(Color.parseColor("#757575"))
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(32)
            }
        }

        val cardLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = createCardBackground()
            setPadding(dp(24), dp(32), dp(24), dp(32))
            elevation = dp(4).toFloat()
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(24)
            }
        }

        val emailLabel = createLabel("E-mail")

        emailInput = EditText(this).apply {
            hint = "Digite seu e-mail"
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
            background = createInputBackground()
            setPadding(dp(16), dp(14), dp(16), dp(14))
            textSize = 16f
            setTextColor(Color.parseColor("#212121"))
            setHintTextColor(Color.parseColor("#BDBDBD"))
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(20)
            }
        }

        val passwordLabel = createLabel("Senha")

        passwordInput = EditText(this).apply {
            hint = "Digite sua senha"
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            background = createInputBackground()
            setPadding(dp(16), dp(14), dp(16), dp(14))
            textSize = 16f
            setTextColor(Color.parseColor("#212121"))
            setHintTextColor(Color.parseColor("#BDBDBD"))
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(12)
            }
        }

        val forgotPasswordText = TextView(this).apply {
            text = "Esqueceu a senha?"
            textSize = 14f
            setTextColor(Color.parseColor("#1565C0"))
            gravity = Gravity.END
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(24)
            }
            setOnClickListener {
                Toast.makeText(this@MainActivity, "Recuperação de senha em breve", Toast.LENGTH_SHORT).show()
            }
        }

        val loginButton = Button(this).apply {
            text = "ENTRAR"
            textSize = 16f
            setTextColor(Color.WHITE)
            setTypeface(null, Typeface.BOLD)
            background = createButtonBackground("#1565C0")
            isAllCaps = false
            setPadding(dp(16), dp(14), dp(16), dp(14))
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(52)
            ).apply {
                bottomMargin = dp(16)
            }
            stateListAnimator = null
            elevation = dp(2).toFloat()
            setOnClickListener { handleLogin() }
        }

        val registerText = TextView(this).apply {
            text = "Não tem uma conta? Cadastre-se"
            textSize = 14f
            setTextColor(Color.parseColor("#1565C0"))
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            setOnClickListener {
                Toast.makeText(this@MainActivity, "Tela de cadastro em breve", Toast.LENGTH_SHORT).show()
            }
        }

        cardLayout.addView(emailLabel)
        cardLayout.addView(emailInput)
        cardLayout.addView(passwordLabel)
        cardLayout.addView(passwordInput)
        cardLayout.addView(forgotPasswordText)
        cardLayout.addView(loginButton)

        rootLayout.addView(logoIcon)
        rootLayout.addView(titleText)
        rootLayout.addView(subtitleText)
        rootLayout.addView(cardLayout)
        rootLayout.addView(registerText)

        scrollView.addView(rootLayout)
        return scrollView
    }

    private fun handleLogin() {
        val email = emailInput.text.toString().trim()
        val password = passwordInput.text.toString().trim()

        when {
            email.isEmpty() -> {
                emailInput.error = "Informe seu e-mail"
                emailInput.requestFocus()
            }
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                emailInput.error = "E-mail inválido"
                emailInput.requestFocus()
            }
            password.isEmpty() -> {
                passwordInput.error = "Informe sua senha"
                passwordInput.requestFocus()
            }
            password.length < 6 -> {
                passwordInput.error = "A senha deve ter pelo menos 6 caracteres"
                passwordInput.requestFocus()
            }
            else -> {
                Toast.makeText(this, "Login realizado com sucesso!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun createLabel(text: String): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = 14f
            setTextColor(Color.parseColor("#424242"))
            setTypeface(null, Typeface.BOLD)
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(8)
            }
        }
    }

    private fun createCardBackground(): GradientDrawable {
        return GradientDrawable().apply {
            setColor(Color.WHITE)
            cornerRadius = dp(16).toFloat()
        }
    }

    private fun createInputBackground(): GradientDrawable {
        return GradientDrawable().apply {
            setColor(Color.parseColor("#FAFAFA"))
            setStroke(dp(1), Color.parseColor("#E0E0E0"))
            cornerRadius = dp(12).toFloat()
        }
    }

    private fun createButtonBackground(colorHex: String): GradientDrawable {
        return GradientDrawable().apply {
            setColor(Color.parseColor(colorHex))
            cornerRadius = dp(12).toFloat()
        }
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }
}
