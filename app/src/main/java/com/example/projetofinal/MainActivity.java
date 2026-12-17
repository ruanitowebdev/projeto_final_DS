package com.example.projetofinal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity implements ManuntencaoAdapter.OnItemActionListener{
    private ManutencaoAdapter adapter;
    public static final String Manutencao_ID_Extra= "extra_manutencao_id";
    private EditText EdtBuscarId;
    private Button btn_BuscarId;
    private Button btn_LimparBusca;
    private Button btn_NovaManutencao;
    private TextView txtvazio;
    private RecyclerView recyclerManutencao;
    private ManutencaoDao dao ;
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        dao = new ManutencaoDao(this);
        mapearcomponents();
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
        btn_NovaManutencao.setOnClickListener( v-> AbrirFormulario(-1L));
        btn_BuscarId.setOnClickListener(v -> BuscarPorId());
        btn_LimparBusca.setOnClickListener(v->{
            EdtBuscarId.setText("");
            carregarListaCompleta();

               }
               );
    }
    private void  AbrirFormulario(long manutencaoId){
        Intent intent = new Intent(this, CadastroManutencaoActivity.class);
        if (manutencaoId >0){
            intent.putExtra(Manutencao_ID_Extra , manutencaoId);
        }
        startActivity(intent);
    }

}