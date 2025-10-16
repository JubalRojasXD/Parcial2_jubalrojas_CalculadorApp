package com.example.parcial2_jubalrojas_1005320861;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.content.Context;
import android.widget.Toast;
import java.math.BigDecimal;

public class MainActivity extends AppCompatActivity {

    private EditText etNumber1, etNumber2;
    private Button btnSumar, btnRestar, btnMultiplicar, btnDividir;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNumber1 = findViewById(R.id.etNumber1);
        etNumber2 = findViewById(R.id.etNumber2);
        btnSumar = findViewById(R.id.btnSumar);
        btnRestar = findViewById(R.id.btnRestar);
        btnMultiplicar = findViewById(R.id.btnMultiplicar);
        btnDividir = findViewById(R.id.btnDividir);
        tvResult = findViewById(R.id.tvResult);

        btnSumar.setOnClickListener(view -> {
            hideKeyboard();
            sumar();
        });

        btnRestar.setOnClickListener(view -> {
            hideKeyboard();
            restar();
        });

        btnMultiplicar.setOnClickListener(view -> {
            hideKeyboard();
            multiplicar();
        });

        btnDividir.setOnClickListener(view -> {
            hideKeyboard();
            dividir();
        });
    }

    private void sumar() {
        if (!validarEntradas()) return;
        try {
            BigDecimal n1 = new BigDecimal(etNumber1.getText().toString().trim());
            BigDecimal n2 = new BigDecimal(etNumber2.getText().toString().trim());
            BigDecimal resultado = n1.add(n2);
            tvResult.setText("Resultado: " + formatBigDecimal(resultado));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Formato de número inválido", Toast.LENGTH_SHORT).show();
        }
    }

    private void restar() {
        if (!validarEntradas()) return;
        try {
            BigDecimal n1 = new BigDecimal(etNumber1.getText().toString().trim());
            BigDecimal n2 = new BigDecimal(etNumber2.getText().toString().trim());
            BigDecimal resultado = n1.subtract(n2);
            tvResult.setText("Resultado: " + formatBigDecimal(resultado));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Formato de número inválido", Toast.LENGTH_SHORT).show();
        }
    }

    private void multiplicar() {
        if (!validarEntradas()) return;
        try {
            BigDecimal n1 = new BigDecimal(etNumber1.getText().toString().trim());
            BigDecimal n2 = new BigDecimal(etNumber2.getText().toString().trim());
            BigDecimal resultado = n1.multiply(n2);
            tvResult.setText("Resultado: " + formatBigDecimal(resultado));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Formato de número inválido", Toast.LENGTH_SHORT).show();
        }
    }

    private void dividir() {
        if (!validarEntradas()) return;
        try {
            BigDecimal n1 = new BigDecimal(etNumber1.getText().toString().trim());
            BigDecimal n2 = new BigDecimal(etNumber2.getText().toString().trim());

            if (n2.compareTo(BigDecimal.ZERO) == 0) {
                Toast.makeText(this, "No se puede dividir por cero", Toast.LENGTH_SHORT).show();
                return;
            }

            BigDecimal resultado = n1.divide(n2, 10, BigDecimal.ROUND_HALF_UP);
            tvResult.setText("Resultado: " + formatBigDecimal(resultado));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Formato de número inválido", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean validarEntradas() {
        String s1 = etNumber1.getText().toString().trim();
        String s2 = etNumber2.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Ingrese ambos números", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private String formatBigDecimal(BigDecimal value) {
        try {
            if (value.stripTrailingZeros().scale() <= 0) {
                return value.toBigInteger().toString();
            } else {
                return value.stripTrailingZeros().toPlainString();
            }
        } catch (Exception e) {
            return value.toPlainString();
        }
    }

    private void hideKeyboard() {
        View view = this.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
}
