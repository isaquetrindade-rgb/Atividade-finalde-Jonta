package com.example.guardador_de_senhas;

import static android.webkit.ConsoleMessage.MessageLevel.LOG;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.guardador_de_senhas.Adapter.SenhaAdapter;
import com.example.guardador_de_senhas.DAO.SenhasDAO;
import com.example.guardador_de_senhas.Model.Senha;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private EditText campoBuscarPorId;
    private SenhasDAO senhasDAO;
    private SenhaAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        senhasDAO = new SenhasDAO(this);


        campoBuscarPorId = findViewById(R.id.campoBuscarPorId);
        Button buttonBuscarPorId = findViewById(R.id.buttonBuscarPorId);
        Button buttonVisualizarTodos = findViewById(R.id.buttonVisualizarTodos);
        RecyclerView recyclerSenhas = findViewById(R.id.recyclerSenhas);
        Button buttonCastroSenha = findViewById(R.id.buttonCastroSenha);

        recyclerSenhas.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SenhaAdapter(new ArrayList<>(), new SenhaAdapter.OnSenhaActionListenner() {
            @Override
            public void onEditartarClick(Senha senha) {

                Intent intent = new Intent(MainActivity.this, CadastroSenha.class);
                intent.putExtra("idSenha", senha.getIdSenha());
                startActivity(intent);
            }

            @Override
            public void onExcluirClick(Senha senha) {
                confirmarExcluir(senha);
            }
        });

        recyclerSenhas.setAdapter(adapter);
        buttonBuscarPorId.setOnClickListener(v -> buscarPorId());
        buttonVisualizarTodos.setOnClickListener(v -> {
            campoBuscarPorId.setText("");
            carregarSenhas();
        });

        buttonCastroSenha.setOnClickListener(v -> {
            Intent intente = new Intent(MainActivity.this, CadastroSenha.class);
            startActivity(intente);
        });

    }

        @Override
        protected void onResume(){
            super.onResume();
            carregarSenhas();

        }

        private void carregarSenhas() {
            try {
                List<Senha> lista = senhasDAO.listarSenhas();
                adapter.atualizarLista(lista);
            } catch (Exception e) {
                Log.e("MainActivity", "Erro ao listar Senhas", e);
                Toast.makeText(this, "Erro ao carregar senha.", Toast.LENGTH_SHORT).show();
            }
        }

        private void buscarPorId() {
            String textoId = campoBuscarPorId.getText().toString().trim();
            if (textoId.isEmpty()) {
                Toast.makeText(this, "Digite um ID para buscar.", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int id = Integer.parseInt(textoId);
                Senha encontrada = senhasDAO.buscarporId(id);
                List<Senha> resultado = new ArrayList<>();
                if (encontrada != null) {
                    resultado.add(encontrada);
                } else {
                    Toast.makeText(this, "Senha n encontrada", Toast.LENGTH_SHORT).show();
                }
                adapter.atualizarLista(resultado);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "o id deve ser inteiro", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Log.e("MainActivity", "Erro ao buscar por ID", e);
                Toast.makeText(this, "Erro ao consultar o banco.", Toast.LENGTH_SHORT).show();
            }
        }

        private void confirmarExcluir(Senha senha){
            new AlertDialog.Builder(this)
                    .setTitle("Cnfirmar Exclusaopermanente")
                    .setMessage("Deseja excluir permanentemente\"" + senha.getNomeSenha() + "\"?")
                    .setPositiveButton("Excluir",(dialog, which) -> {
                    try{
                        senhasDAO.excluir(senha.getIdSenha());
                        carregarSenhas();
                        Toast.makeText(this, "senha excluido", Toast.LENGTH_SHORT).show();
                    }catch (Exception e) {
                        Log.e("MainActivity", "Erro ao excluir senha", e);
                        Toast.makeText(this, "Erro ao excluir do banco.", Toast.LENGTH_SHORT).show();
                    }
                })
                    .setNegativeButton("Camcelar", null)
                    .show();
        }
    }
