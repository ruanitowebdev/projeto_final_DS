package com.example.projetofinal.ui;

import com.example.projetofinal.model.Manutencao;
import com.example.projetofinal.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import java.util.List;
import java.util.Locale;

/**
 * Adapter do RecyclerView para exibir registros de {@link Manutencao} e delegar ações.
 */
public class ManutencaoAdapter extends RecyclerView.Adapter<ManutencaoAdapter.ManutencaoViewHolder> {

    /**
     * Interface para notificar a Activity quando o usuário toca em editar ou excluir.
     */
    public interface OnItemActionListener {
        void onEditarClick(Manutencao manutencao);
        void onExcluirClick(Manutencao manutencao);
    }

    private final List<Manutencao> itens;
    private final OnItemActionListener listener;

    /**
     * Cria uma nova instância do adapter.
     *
     * @param itens lista de manutenções exibidas na tela
     * @param listener callback de ações por item
     */
    public ManutencaoAdapter(List<Manutencao> itens, OnItemActionListener listener) {
        this.itens = itens;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ManutencaoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_manutencao, parent, false);
        return new ManutencaoViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ManutencaoViewHolder holder, int position) {
        Manutencao manutencao = itens.get(position);
        holder.vincular(manutencao, listener);
    }

    @Override
    public int getItemCount() {
        return itens.size();
    }

    /**
     * Armazena as referências de view de cada linha do RecyclerView.
     */
    static class ManutencaoViewHolder extends RecyclerView.ViewHolder {

        private final TextView txtTituloItem;
        private final TextView txtDetalhesItem;
        private final Button btnEditarItem;
        private final Button btnExcluirItem;

        ManutencaoViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTituloItem = itemView.findViewById(R.id.txtTituloItem);
            txtDetalhesItem = itemView.findViewById(R.id.txtDetalhesItem);
            btnEditarItem = itemView.findViewById(R.id.btnEditarItem);
            btnExcluirItem = itemView.findViewById(R.id.btnExcluirItem);
        }

        void vincular(Manutencao manutencao, OnItemActionListener listener) {
            txtTituloItem.setText(String.format(
                    Locale.getDefault(),
                    "#%d • %s (%s)",
                    manutencao.getId(),
                    manutencao.getServico(),
                    manutencao.getCategoria()
            ));

            txtDetalhesItem.setText(String.format(
                    Locale.getDefault(),
                    "R$ %.2f • %d km • %s",
                    manutencao.getValor(),
                    manutencao.getQuilometragem(),
                    manutencao.getData()
            ));

            btnEditarItem.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onEditarClick(manutencao);
                }
            });

            btnExcluirItem.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onExcluirClick(manutencao);
                }
            });
        }
    }
}