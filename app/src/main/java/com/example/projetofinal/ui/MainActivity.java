package com.example.projetofinal.ui;

import com.example.projetofinal.model.Manutencao;
import com.example.projetofinal.data.ManutencaoDao;
import com.example.projetofinal.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements ManutencaoAdapter.OnItemActionListener{
    private ManutencaoAdapter adapter;
    public static final String Manutencao_ID_Extra= "extra_manutencao_id";
    private EditText EdtBuscarId;
    private Button btn_BuscarId;
    private Button btn_LimparBusca;
    private Button btn_NovaManutencao;
    private TextView txtvazio;
    private RecyclerView recyclerManutencao;
    private ManutencaoDao dao;
    private final List<Manutencao> itens = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        dao = new ManutencaoDao(this);
        mapearcomponents();
        Telas.ajustarBordas(this);
        configurarRecyclerView();
        configurarEventos();
    }
    @Override
    protected  void onResume(){
        super.onResume();
        carregarListaCompleta();
   }
    private void mapearcomponents(){
        EdtBuscarId = findViewById(R.id.edtBuscarId);
        btn_BuscarId = findViewById(R.id.btnBuscarId);
        btn_LimparBusca = findViewById(R.id.btnLimparBusca);
        btn_NovaManutencao = findViewById(R.id.btnNovaManutencao);
        txtvazio = findViewById(R.id.txtVazio);
        recyclerManutencao = findViewById(R.id.recyclerManutencoes);
    }
    private void configurarRecyclerView(){
        adapter = new ManutencaoAdapter(itens , this);
        recyclerManutencao.setLayoutManager(new LinearLayoutManager(this));
        recyclerManutencao.setAdapter(adapter);

    }
    private void configurarEventos(){
        btn_NovaManutencao.setOnClickListener( v-> abrirFormulario(-1L));
        btn_BuscarId.setOnClickListener(v -> buscarPorId());
        btn_LimparBusca.setOnClickListener(v->{
            EdtBuscarId.setText("");
            carregarListaCompleta();

               }
               );
    }
    private void  abrirFormulario(long manutencaoId){
        Intent intent = new Intent(this, CadastroManutencaoActivity.class);
        if (manutencaoId >0){
            intent.putExtra(Manutencao_ID_Extra , manutencaoId);
        }
        startActivity(intent);
    }

    private void buscarPorId() {
        String textoId = EdtBuscarId.getText().toString().trim();
        if (textoId.isEmpty()) {
            exibirMensagem("Informe um ID para buscar.");
            return;
        }
        long idBuscado;
        try {
            idBuscado = Long.parseLong(textoId);
        } catch (NumberFormatException e) {
            exibirMensagem("ID inválido.");
            return;
        }

        Manutencao encontrada = dao.buscarPorId(idBuscado);
        if (dao.getUltimoErro() != null) {
            exibirMensagem(dao.getUltimoErro());
            return;
        }

        List<Manutencao> resultado = new ArrayList<>();
        if (encontrada != null) {
            resultado.add(encontrada);
        } else {
            exibirMensagem("Nenhuma manutenção encontrada com ID " + idBuscado + ".");
        }
        atualizarListaNaTela(resultado);
    }
    private void carregarListaCompleta() {
        List<Manutencao> registros = dao.listarTodos();
        if (dao.getUltimoErro() != null) {
            exibirMensagem(dao.getUltimoErro());
        }
        atualizarListaNaTela(registros);
    }

    private void atualizarListaNaTela(List<Manutencao> novosItens) {
        itens.clear();
        itens.addAll(novosItens);
        adapter.notifyDataSetChanged();
        txtvazio.setVisibility(itens.isEmpty() ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onEditarClick(Manutencao manutencao) {
        abrirFormulario(manutencao.getId());
    }

    @Override
    public void onExcluirClick(Manutencao manutencao) {
        new AlertDialog.Builder(this)
                .setTitle("Confirmar exclusão")
                .setMessage("Deseja realmente excluir #" + manutencao.getId() + " - " + manutencao.getServico() + "?")
                .setPositiveButton("Excluir", (dialog, which) -> confirmarExclusao(manutencao.getId()))
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void confirmarExclusao(long id) {
        int removidos = dao.excluir(id);
        if (dao.getUltimoErro() != null) {
            exibirMensagem(dao.getUltimoErro());
            return;
        }

        if (removidos > 0) {
            exibirMensagem("Manutenção excluída.");
            carregarListaCompleta();
        } else {
            exibirMensagem("Registro não encontrado para exclusão.");
        }
    }

    private void exibirMensagem(String mensagem) {
        Toast.makeText(this, mensagem, Toast.LENGTH_SHORT).show();
    }
}



