package com.example.guardador_de_senhas.DAO;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DbHelper extends SQLiteOpenHelper {

    public DbHelper(Context context) {
        super(context, "senhas.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE senhas ("
                + "idSenha INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nomeSenha TEXT NOT NULL,"
                + "Senha INT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int antiga, int nova) {
        db.execSQL("DROP TABLE IF EXISTS senhas");
        onCreate(db);

    }
}
