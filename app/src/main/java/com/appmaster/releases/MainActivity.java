package com.appmaster.releases;

import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private EditText emailEditText;
    private EditText passwordEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.setBackgroundColor(Color.WHITE);

        LinearLayout rootLayout = new LinearLayout(this);
        rootLayout.setOrientation(LinearLayout.VERTICAL);
        rootLayout.setGravity(Gravity.CENTER);
        rootLayout.setPadding(dpToPx(32), dpToPx(48), dpToPx(32), dpToPx(48));

        // App icon / logo placeholder
        TextView logoText = new TextView(this);
        logoText.setText("AppMaster");
        logoText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 32);
        logoText.setTypeface(Typeface.DEFAULT_BOLD);
        logoText.setTextColor(Color.parseColor("#1565C0"));
        logoText.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams logoParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        logoParams.bottomMargin = dpToPx(8);
        rootLayout.addView(logoText, logoParams);

        // Subtitle
        TextView subtitleText = new TextView(this);
        subtitleText.setText("Faça login para continuar");
        subtitleText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        subtitleText.setTextColor(Color.parseColor("#757575"));
        subtitleText.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subtitleParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        subtitleParams.bottomMargin = dpToPx(40);
        rootLayout.addView(subtitleText, subtitleParams);

        // Email label
        TextView emailLabel = new TextView(this);
        emailLabel.setText("E-mail");
        emailLabel.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        emailLabel.setTextColor(Color.parseColor("#424242"));
        emailLabel.setTypeface(Typeface.DEFAULT_BOLD);
        LinearLayout.LayoutParams labelParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        labelParams.bottomMargin = dpToPx(6);
        rootLayout.addView(emailLabel, labelParams);

        // Email input
        emailEditText = new EditText(this);
        emailEditText.setHint("Digite seu e-mail");
        emailEditText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        emailEditText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        emailEditText.setPadding(dpToPx(16), dpToPx(14), dpToPx(16), dpToPx(14));
        emailEditText.setBackground(createInputBackground());
        emailEditText.setSingleLine(true);
        LinearLayout.LayoutParams emailParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        emailParams.bottomMargin = dpToPx(20);
        rootLayout.addView(emailEditText, emailParams);

        // Password label
        TextView passwordLabel = new TextView(this);
        passwordLabel.setText("Senha");
        passwordLabel.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        passwordLabel.setTextColor(Color.parseColor("#424242"));
        passwordLabel.setTypeface(Typeface.DEFAULT_BOLD);
        LinearLayout.LayoutParams passwordLabelParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        passwordLabelParams.bottomMargin = dpToPx(6);
        rootLayout.addView(passwordLabel, passwordLabelParams);

        // Password input
        passwordEditText = new EditText(this);
        passwordEditText.setHint("Digite sua senha");
        passwordEditText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        passwordEditText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        passwordEditText.setPadding(dpToPx(16), dpToPx(14), dpToPx(16), dpToPx(14));
        passwordEditText.setBackground(createInputBackground());
        passwordEditText.setSingleLine(true);
        LinearLayout.LayoutParams passwordParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        passwordParams.bottomMargin = dpToPx(12);
        rootLayout.addView(passwordEditText, passwordParams);

        // Forgot password
        TextView forgotPasswordText = new TextView(this);
        forgotPasswordText.setText("Esqueceu a senha?");
        forgotPasswordText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        forgotPasswordText.setTextColor(Color.parseColor("#1565C0"));
        forgotPasswordText.setGravity(Gravity.END);
        forgotPasswordText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Recuperação de senha em breve!", Toast.LENGTH_SHORT).show();
            }
        });
        LinearLayout.LayoutParams forgotParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        forgotParams.bottomMargin = dpToPx(32);
        rootLayout.addView(forgotPasswordText, forgotParams);

        // Login button
        Button loginButton = new Button(this);
        loginButton.setText("ENTRAR");
        loginButton.setTextColor(Color.WHITE);
        loginButton.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        loginButton.setTypeface(Typeface.DEFAULT_BOLD);
        loginButton.setAllCaps(true);
        loginButton.setBackground(createButtonBackground());
        loginButton.setPadding(dpToPx(16), dpToPx(14), dpToPx(16), dpToPx(14));
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleLogin();
            }
        });
        LinearLayout.LayoutParams loginButtonParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dpToPx(52)
        );
        loginButtonParams.bottomMargin = dpToPx(24);
        rootLayout.addView(loginButton, loginButtonParams);

        // Register link
        LinearLayout registerLayout = new LinearLayout(this);
        registerLayout.setOrientation(LinearLayout.HORIZONTAL);
        registerLayout.setGravity(Gravity.CENTER);

        TextView noAccountText = new TextView(this);
        noAccountText.setText("Não tem uma conta? ");
        noAccountText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        noAccountText.setTextColor(Color.parseColor("#757575"));
        registerLayout.addView(noAccountText);

        TextView registerText = new TextView(this);
        registerText.setText("Cadastre-se");
        registerText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        registerText.setTextColor(Color.parseColor("#1565C0"));
        registerText.setTypeface(Typeface.DEFAULT_BOLD);
        registerText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Tela de cadastro em breve!", Toast.LENGTH_SHORT).show();
            }
        });
        registerLayout.addView(registerText);

        rootLayout.addView(registerLayout);

        scrollView.addView(rootLayout);
        setContentView(scrollView);
    }

    private void handleLogin() {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        if (email.isEmpty()) {
            emailEditText.setError("Informe o e-mail");
            emailEditText.requestFocus();
            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailEditText.setError("E-mail inválido");
            emailEditText.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            passwordEditText.setError("Informe a senha");
            passwordEditText.requestFocus();
            return;
        }

        if (password.length() < 6) {
            passwordEditText.setError("A senha deve ter pelo menos 6 caracteres");
            passwordEditText.requestFocus();
            return;
        }

        Toast.makeText(this, "Login realizado com sucesso!", Toast.LENGTH_SHORT).show();
    }

    private GradientDrawable createInputBackground() {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(GradientDrawable.RECTANGLE);
        drawable.setCornerRadius(dpToPx(8));
        drawable.setStroke(dpToPx(1), Color.parseColor("#BDBDBD"));
        drawable.setColor(Color.parseColor("#FAFAFA"));
        return drawable;
    }

    private GradientDrawable createButtonBackground() {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(GradientDrawable.RECTANGLE);
        drawable.setCornerRadius(dpToPx(8));
        drawable.setColor(Color.parseColor("#1565C0"));
        return drawable;
    }

    private int dpToPx(int dp) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                dp,
                getResources().getDisplayMetrics()
        );
    }
}
