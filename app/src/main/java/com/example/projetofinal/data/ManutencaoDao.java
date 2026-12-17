package com.example.projetofinal.data;

import com.example.projetofinal.model.Manutencao;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;


import java.util.ArrayList;
import java.util.List;

/**
 * Executa operacoes CRUD em SQLite para {@link Manutencao} usando consultas parametrizadas.
 */
public class ManutencaoDao {

    private static final String TAG = "ManutencaoDao";
    private final DatabaseHelper dbHelper;
    private String ultimoErro;

    /**
     * Inicializa o DAO com o helper do banco de dados.
     *
     * @param context contexto da aplicacao ou tela
     */
    public ManutencaoDao(Context context) {
        this.dbHelper = new DatabaseHelper(context.getApplicationContext());
    }

    /**
     * Retorna a ultima mensagem de erro amigavel para exibicao ao usuario.
     *
     * @return mensagem de erro ou null quando a ultima operacao deu certo
     */
    public String getUltimoErro() {
        return ultimoErro;
    }

    /**
     * Cadastra uma nova manutencao no banco.
     *
     * @param manutencao objeto com os dados da manutencao
     * @return ID gerado no banco ou -1 em caso de falha
     */
    public long inserir(Manutencao manutencao) {
        limparErro();
        try {
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            long id = db.insert(DatabaseHelper.TABLE_MANUTENCOES, null, montarContentValues(manutencao));
            if (id == -1L) {
                registrarErro("Falha ao salvar a manutencao no banco.", null);
            }
            return id;
        } catch (SQLException | IllegalStateException e) {
            registrarErro("Erro ao inserir manutencao no banco.", e);
            return -1L;
        }
    }

    /**
     * Lista todas as manutencoes cadastradas.
     *
     * @return lista de manutencoes (vazia se nao houver registros ou em caso de erro)
     */
    public List<Manutencao> listarTodos() {
        limparErro();
        List<Manutencao> lista = new ArrayList<>();
        String[] colunas = colunasPadrao();

        try (SQLiteDatabase db = dbHelper.getReadableDatabase();
             Cursor cursor = db.query(
                     DatabaseHelper.TABLE_MANUTENCOES,
                     colunas,
                     null,
                     null,
                     null,
                     null,
                     DatabaseHelper.COL_ID + " DESC"
             )) {
            while (cursor.moveToNext()) {
                lista.add(lerManutencao(cursor));
            }
        } catch (SQLException | IllegalStateException e) {
            registrarErro("Erro ao consultar a lista de manutencoes.", e);
        }
        return lista;
    }

    /**
     * Busca uma manutencao pelo ID usando parametro seguro.
     *
     * @param id identificador da manutencao
     * @return manutencao encontrada ou null se nao existir ou ocorrer erro
     */
    public Manutencao buscarPorId(long id) {
        limparErro();
        String[] colunas = colunasPadrao();
        String where = DatabaseHelper.COL_ID + " = ?";
        String[] whereArgs = new String[]{String.valueOf(id)};

        try (SQLiteDatabase db = dbHelper.getReadableDatabase();
             Cursor cursor = db.query(
                     DatabaseHelper.TABLE_MANUTENCOES,
                     colunas,
                     where,
                     whereArgs,
                     null,
                     null,
                     null
             )) {
            if (cursor.moveToFirst()) {
                return lerManutencao(cursor);
            }
        } catch (SQLException | IllegalStateException e) {
            registrarErro("Erro ao buscar manutencao por ID.", e);
        }
        return null;
    }

    /**
     * Atualiza uma manutencao existente no banco.
     *
     * @param manutencao manutencao com ID valido e campos atualizados
     * @return quantidade de registros alterados
     */
    public int atualizar(Manutencao manutencao) {
        limparErro();
        String where = DatabaseHelper.COL_ID + " = ?";
        String[] whereArgs = new String[]{String.valueOf(manutencao.getId())};

        try {
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            return db.update(
                    DatabaseHelper.TABLE_MANUTENCOES,
                    montarContentValues(manutencao),
                    where,
                    whereArgs
            );
        } catch (SQLException | IllegalStateException e) {
            registrarErro("Erro ao atualizar a manutencao.", e);
            return 0;
        }
    }

    /**
     * Exclui uma manutencao pelo ID usando parametro seguro.
     *
     * @param id identificador da manutencao a remover
     * @return quantidade de registros excluidos
     */
    public int excluir(long id) {
        limparErro();
        String where = DatabaseHelper.COL_ID + " = ?";
        String[] whereArgs = new String[]{String.valueOf(id)};

        try {
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            return db.delete(DatabaseHelper.TABLE_MANUTENCOES, where, whereArgs);
        } catch (SQLException | IllegalStateException e) {
            registrarErro("Erro ao excluir a manutencao.", e);
            return 0;
        }
    }

    private String[] colunasPadrao() {
        return new String[]{
                DatabaseHelper.COL_ID,
                DatabaseHelper.COL_SERVICO,
                DatabaseHelper.COL_CATEGORIA,
                DatabaseHelper.COL_VALOR,
                DatabaseHelper.COL_KM,
                DatabaseHelper.COL_DATA
        };
    }

    private ContentValues montarContentValues(Manutencao manutencao) {
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COL_SERVICO, manutencao.getServico());
        values.put(DatabaseHelper.COL_CATEGORIA, manutencao.getCategoria());
        values.put(DatabaseHelper.COL_VALOR, manutencao.getValor());
        values.put(DatabaseHelper.COL_KM, manutencao.getQuilometragem());
        values.put(DatabaseHelper.COL_DATA, manutencao.getData());
        return values;
    }

    private Manutencao lerManutencao(Cursor cursor) {
        Manutencao manutencao = new Manutencao();
        manutencao.setId(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_ID)));
        manutencao.setServico(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_SERVICO)));
        manutencao.setCategoria(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_CATEGORIA)));
        manutencao.setValor(cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_VALOR)));
        manutencao.setQuilometragem(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_KM)));
        manutencao.setData(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_DATA)));
        return manutencao;
    }

    private void limparErro() {
        this.ultimoErro = null;
    }

    private void registrarErro(String mensagemUsuario, Throwable erro) {
        this.ultimoErro = mensagemUsuario;
        if (erro != null) {
            Log.e(TAG, mensagemUsuario, erro);
        } else {
            Log.e(TAG, mensagemUsuario);
        }
    }
}