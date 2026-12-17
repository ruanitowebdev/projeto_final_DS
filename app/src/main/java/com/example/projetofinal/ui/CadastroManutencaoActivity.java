package com.example.projetofinal.ui;

import com.example.projetofinal.model.Manutencao;
import com.example.projetofinal.model.ValidacaoException;
import com.example.projetofinal.data.ManutencaoDao;
import com.example.projetofinal.validation.ManutencaoValidator;
import com.example.projetofinal.R;

import android.os.Bundle;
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
        findViewById(R.id.btnSalvar).setOnClickListener(v -> salvar());
        id = getIntent().getLongExtra(MainActivity.Manutencao_ID_Extra, -1L);
        if (id > 0) {
            ((TextView) findViewById(R.id.txtCabecalho)).setText("Editar manutenção #" + id);
            if (estado == null) preencher();
        }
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
