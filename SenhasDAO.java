package com.example.guardador_de_senhas.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.guardador_de_senhas.Model.Senha;

import java.util.ArrayList;
import java.util.List;

public class SenhasDAO {

    private DbHelper dbHelper;

    public SenhasDAO(Context context){
        dbHelper = new DbHelper(context);
    }

    public String cadastrar(Senha senha){
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues valores = new ContentValues();
        valores.put("nomeSenha", senha.getNomeSenha());
        valores.put("Senha", senha.getSenha());

        long resultado = db.insert("senhas",null,valores);

        db.close();;

        return "Item Salvo";
    }

    public List<Senha> listarSenhas(){
        List<Senha> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT * FROM senhas", null);
        while (c.moveToNext()){
            int id = c.getInt(0);
            String nome = c.getString(1);
            String senha = c.getString(2);

            lista.add(new Senha(id, nome, senha));
        }
        c.close();
        db.close();
        return lista;
    }

    public Senha buscarporId(int idSenha){
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Senha senha = null;

        Cursor c = db.rawQuery(
                "SELECT * FROM produtos WHERE idProduto = ?",
                new String[]{String.valueOf(idSenha)}
        );

        if(c.moveToNext()){
            int id = c.getInt(0);
            String nome =c.getString(1);
            String senhas = c.getString(2);

            senha = new Senha (id, nome, senhas);
        }
        c.close();
        db.close();
        return senha;
    }

    public int editar(Senha senha){
        SQLiteDatabase db =dbHelper.getWritableDatabase();
        ContentValues valores = new ContentValues();

        valores.put("nomeSenha", senha.getNomeSenha());
        valores.put("senha" , senha.getSenha());

        int linhasAfetadas = db.update(
                "senhas",
                valores,
                "idSenha = ?",
                new String[]{String.valueOf(senha.getIdSenha())}
        );
        db.close();
        return linhasAfetadas;
    }

    public int excluir(int idSenha){
        SQLiteDatabase db= dbHelper.getWritableDatabase();

        int linhasafetadas = db.delete(
                "senhas",
                "idSenha = ?",
                new String[]{String.valueOf(idSenha)}
        );
        db.close();
        return linhasafetadas;
    }


}
