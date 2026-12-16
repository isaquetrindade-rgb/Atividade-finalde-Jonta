package com.example.guardador_de_senhas;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.guardador_de_senhas.DAO.SenhasDAO;
import com.example.guardador_de_senhas.Model.Senha;
import com.example.guardador_de_senhas.Model.ValidadorSenha;

import java.sql.SQLOutput;

public class CadastroSenha extends AppCompatActivity {

    private EditText nomeSenha, senha;
    private TextView CadastroSenhas;
    private SenhasDAO senhasDAO;
    private ValidadorSenha validadorSenha;
    private int idSenha =-1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_cadastro_senha);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        senhasDAO= new SenhasDAO(this);
        validadorSenha = new ValidadorSenha();

        CadastroSenhas = findViewById(R.id.CadastroSenhas);
        nomeSenha = findViewById(R.id.nomeSenha);
        senha = findViewById(R.id.Senha);
        Button buttonSalvarSenha = findViewById(R.id.buttonSalvarSenha);
        Button buttonCancelar = findViewById(R.id.buttonCancelarSenha);

        if(getIntent().hasExtra("idSenha")){
            idSenha = getIntent().getIntExtra("idProduto",-1);
            carregardadosParaEdicao(idSenhaEdicao);
        }

        buttonSalvarSenha.setOnClickListener(v -> salvarProduto());
        btnCancelar.setOnClickListenne(onPrepareNavigateUpTaskStack(v -> finish());

    }

    private void  carregardadosParaEdicao(int id){
        Senha senha1 = senhasDAO.buscarPorId(id);
        if(senha != null){
            CadastroSenhas.setText("Editar Senha");
            nomeSenha.setText(String.valueOf(senha1.getNomeSenha()));
            senha.setText(String.valueOf(senha1.getSenha()));
        }else{
            System.out.println("produto n encontrado");
        }
    }

    private void salvarProduto(){
        String nome = nomeSenha.getText().toString().trim();
        String senha1 = senha.getText().toString().trim();

        if (nome.isEmpty() || senha1.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos.", Toast.LENGTH_SHORT).show();
            return;
        }

        Senha senha = (idSenha == -1)
                ? new Senha(nome, senha1)
                : new Senha(idSenha, nome, senha1);

        if(idSenha == -1){
            String res = senhasDAO.cadastrar(senha);
            if( res != "-1"){
                Toast.makeText(this, "Senha cadastrada", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Erro ao cadastrar a senha.", Toast.LENGTH_SHORT).show();
            }
        }else{
            int linhas = senhasDAO.editar(senha);
            if(linhas > 0){
                Toast.makeText(this, "Senha atualizada", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Erro ao atualizar Senha.", Toast.LENGTH_SHORT).show();
            }
        }
    }
}