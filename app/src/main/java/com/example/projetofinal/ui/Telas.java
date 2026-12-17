package com.example.projetofinal.ui;

import com.example.projetofinal.R;

import android.app.Activity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

final class Telas {
    private Telas() { }

    /** Impede que o conteúdo fique sob as barras do sistema ou o teclado. */
    static void ajustarBordas(Activity tela) {
        ViewCompat.setOnApplyWindowInsetsListener(tela.findViewById(android.R.id.content), (v, insets) -> {
            androidx.core.graphics.Insets b = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
            v.setPadding(b.left, b.top, b.right, b.bottom);
            return insets;
        });
    }
}
