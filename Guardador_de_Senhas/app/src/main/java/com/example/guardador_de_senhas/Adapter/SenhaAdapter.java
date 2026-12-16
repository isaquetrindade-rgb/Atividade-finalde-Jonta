package com.example.guardador_de_senhas.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.example.guardador_de_senhas.Model.Senha;
import com.example.guardador_de_senhas.R;

import java.util.List;
import java.util.Locale;

public class SenhaAdapter extends RecyclerView.Adapter<SenhaAdapter.SenhaViewHolder> {

    public interface OnSenhaActionListenner{
        void onEditartarClick(Senha senha);
        void onExcluirClick(Senha senha);
    }

    private List<Senha> listarSenhas;
    private final OnSenhaActionListenner listenner;

    public SenhaAdapter(List<Senha> listarSenhas, OnSenhaActionListenner listenner){
        this.listarSenhas = listarSenhas;
        this.listenner = listenner;
    }

    public void atualizarLista(List<Senha> novaLista){
        this.listarSenhas = novaLista;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SenhaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_senha, parent, false);
        return new SenhaViewHolder(view);
    }

    @Override//////////////////////////////////////////////////////////////////////////////////
    public void onBindViewHolder(@NonNull SenhaViewHolder holder, int position) {
        Senha s = listarSenhas.get(position);
        holder.Nome.setText(String.format(Locale.getDefault(),
                "ID %d - %s", s.getIdSenha(),s.getNomeSenha()));
        holder.Senha.setText(String.format(Locale.getDefault(),
                "%s",s.getSenha()));
        holder.btnEditar.setOnClickListener(v -> listenner.onEditartarClick(s));
        holder.btnExcluir.setOnClickListener(v -> listenner.onExcluirClick(s));

    }

    @Override//////////////////////////////////////////////////////////////////////////////////
    public int getItemCount() {
        return listarSenhas != null ? listarSenhas.size() : 0;
    }


    static class SenhaViewHolder extends RecyclerView.ViewHolder {
        TextView Nome, Senha;
        Button  btnEditar, btnExcluir;

        SenhaViewHolder(@NonNull View itemView) {
            super(itemView);
            Nome = itemView.findViewById(R.id.nomeSenha);
            Senha = itemView.findViewById(R.id.Senha);
            btnEditar = itemView.findViewById(R.id.buttonEditarSenha);
            btnExcluir = itemView.findViewById(R.id.buttonEditarSenha);
        }
    }




}
