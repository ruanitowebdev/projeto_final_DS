package com.example.projetofinal.data;


import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

    /**
     * Gerencia a criacao e a atualizacao do banco SQLite de manutencoes.
     */
    public class DatabaseHelper extends SQLiteOpenHelper {

        public static final String DB_NAME = "manutencoes.db";
        public static final int DB_VERSION = 1;

        public static final String TABLE_MANUTENCOES = "manutencoes";
        public static final String COL_ID = "id";
        public static final String COL_SERVICO = "servico";
        public static final String COL_CATEGORIA = "categoria";
        public static final String COL_VALOR = "valor";
        public static final String COL_KM = "quilometragem";
        public static final String COL_DATA = "data";

        private static final String SQL_CREATE_TABLE =
                "CREATE TABLE " + TABLE_MANUTENCOES + " (" +
                        COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COL_SERVICO + " TEXT NOT NULL, " +
                        COL_CATEGORIA + " TEXT NOT NULL, " +
                        COL_VALOR + " REAL NOT NULL, " +
                        COL_KM + " INTEGER NOT NULL, " +
                        COL_DATA + " TEXT NOT NULL" +
                        ")";

        /**
         * Cria uma instancia do helper do banco SQLite.
         *
         * @param context contexto da aplicacao ou tela
         */
        public DatabaseHelper(Context context) {
            super(context, DB_NAME, null, DB_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL(SQL_CREATE_TABLE);
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_MANUTENCOES);
            onCreate(db);
        }
    }

