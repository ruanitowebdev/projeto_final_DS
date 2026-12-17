package com.example.projetofinal.ui;

import com.example.projetofinal.model.Manutencao;
import com.example.projetofinal.model.ValidacaoException;
import com.example.projetofinal.data.ManutencaoDao;
import com.example.projetofinal.validation.ManutencaoValidator;
import com.example.projetofinal.R;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/** Tela de cadastro e edição de uma manutenção. */
public class CadastroManutencaoActivity extends AppCompatActivity {
    private ManutencaoDao dao;
    private long id;
    private EditText servico, categoria, valor, km, data;

    @Override
    protected void onCreate(Bundle estado) {
        super.onCreate(estado);
        setContentView(R.layout.activity_cadastro);
        Telas.ajustarBordas(this);
        dao = new ManutencaoDao(this);
        servico = findViewById(R.id.edtServico);
        categoria = findViewById(R.id.edtCategoria);
        valor = findViewById(R.id.edtValor);
        km = findViewById(R.id.edtKm);
        data = findViewById(R.id.edtData);
        data.addTextChangedListener(mascaraData());
        findViewById(R.id.btnSalvar).setOnClickListener(v -> salvar());
        id = getIntent().getLongExtra(MainActivity.Manutencao_ID_Extra, -1L);
        if (id > 0) {
            ((TextView) findViewById(R.id.txtCabecalho)).setText("Editar manutenção #" + id);
            if (estado == null) preencher();
        }
    }

    /** Insere as barras da data enquanto o usuário digita só os números. */
    private TextWatcher mascaraData() {
        return new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int inicio, int qtd, int depois) { }

            @Override
            public void onTextChanged(CharSequence s, int inicio, int antes, int qtd) { }

            @Override
            public void afterTextChanged(Editable texto) {
                String n = texto.toString().replace("/", "");
                StringBuilder formatado = new StringBuilder();
                for (int i = 0; i < n.length() && i < 8; i++) {
                    if (i == 2 || i == 4) formatado.append('/');
                    formatado.append(n.charAt(i));
                }
                if (!formatado.toString().equals(texto.toString())) {
                    texto.replace(0, texto.length(), formatado);
                }
            }
        };
    }

    private void preencher() {
        Manutencao m = dao.buscarPorId(id);
        if (m == null) {
            avisar(dao.getUltimoErro() != null ? dao.getUltimoErro() : "Registro não encontrado.");
            finish();
            return;
        }
        servico.setText(m.getServico());
        categoria.setText(m.getCategoria());
        valor.setText(String.valueOf(m.getValor()));
        km.setText(String.valueOf(m.getQuilometragem()));
        data.setText(m.getData());
    }

    private void salvar() {
        try {
            Manutencao m = new ManutencaoValidator().criar(texto(servico), texto(categoria),
                    texto(valor), texto(km), texto(data));
            boolean ok;
            if (id > 0) {
                m.setId(id);
                ok = dao.atualizar(m) > 0;
            } else {
                ok = dao.inserir(m) != -1L;
            }
            if (ok) {
                avisar("Manutenção salva.");
                finish();
            } else {
                avisar(dao.getUltimoErro() != null ? dao.getUltimoErro() : "Registro não encontrado.");
            }
        } catch (ValidacaoException e) {
            avisar(e.getMessage());
        }
    }

    private String texto(EditText campo) {
        return campo.getText().toString();
    }

    private void avisar(String mensagem) {
        Toast.makeText(this, mensagem, Toast.LENGTH_SHORT).show();
    }
}
