package com.example.ac1mobile;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private List<Livro> livros = new ArrayList();
    private List<CheckBox> checkBoxList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button botaoEnviar = findViewById(R.id.buttonEnviar);
        botaoEnviar.setOnClickListener(v->{
            EditText tituloLivro = findViewById(R.id.editTextTituloLivro);
            String titulo = tituloLivro.getText().toString();

            EditText nomeAutor = findViewById(R.id.editTextNomeAutor);
            String autor = nomeAutor.getText().toString();

            RadioGroup opcoes = findViewById(R.id.radioGroup);
            String opcao = ((RadioButton)findViewById(opcoes.getCheckedRadioButtonId())).getText().toString();

            Livro livro = new Livro(titulo,autor,opcao);
            livros.add(livro);

            LinearLayout checkBoxContainer = findViewById(R.id.checkBoxContainer);

            checkBoxContainer.removeAllViews();
            checkBoxList.clear();

            for (Livro livros: livros){
                CheckBox checkBox = new CheckBox(this);
                checkBox.setText("Titulo:" + livros.getTitulo() + "\nAutor:" + livros.getAutor() + "\nLeitura Concluida:" + livros.getStatusLeitura());
                checkBoxContainer.addView(checkBox);
                checkBoxList.add(checkBox);
            }
            tituloLivro.setText("");
            nomeAutor.setText("");
            opcoes.clearCheck();
        });



    }

    public class Livro {
        private String titulo;

        private String autor;

        private String statusLeitura;

        public String getTitulo() {
            return titulo;
        }

        public void setTitulo(String titulo) {
            this.titulo = titulo;
        }

        public String getAutor() {
            return autor;
        }

        public void setAutor(String autor) {
            this.autor = autor;
        }

        public String getStatusLeitura() {
            return statusLeitura;
        }

        public void setStatusLeitura(String statusLeitura) {
            this.statusLeitura = statusLeitura;
        }

        public Livro(String titulo, String autor, String statusLeitura){
            this.titulo = titulo;
            this.autor = autor;
            this.statusLeitura = statusLeitura;
        }
    }
}