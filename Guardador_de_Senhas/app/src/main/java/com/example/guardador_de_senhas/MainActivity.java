package com.example.guardador_de_senhas;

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

import com.example.guardador_de_senhas.Adapter.SenhaAdapter;
import com.example.guardador_de_senhas.DAO.SenhasDAO;
import com.example.guardador_de_senhas.Model.Senha;

import java.util.ArrayList;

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
        senhasDAO = new SenhasDAO (this);


        campoBuscarPorId = findViewById(R.id.campoBuscarPorId);
        Button buttonBuscarPorId = findViewById(R.id.buttonBuscarPorId);
        Button buttonVisualizarTodos = findViewById(R.id.buttonVisualizarTodos);
        RecyclerView recyclerSenhas = findViewById(R.id.recyclerSenhas);
        Button buttonCastroSenha = findViewById(R.id.buttonCastroSenha);

        recyclerSenhas.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SenhaAdapter(new ArrayList<>(), new SenhaAdapter.OnSenhaActionListenner() {
            @Override
            public void onEditarClick(Senha senha) {///////////////////////////////////

                Intent intent = new Intent(MainActivity.this, CadastroSenha.class);
                intent.putExtra("idSenha", senha.getIdSenha());
                startActivity(intent);
            }


          }
        );
    }
}