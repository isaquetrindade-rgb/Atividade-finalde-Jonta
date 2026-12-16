package com.example.guardador_de_senhas;

import static org.junit.Assert.assertThrows;

import com.example.guardador_de_senhas.Model.DadosInvalidosException;
import com.example.guardador_de_senhas.Model.Senha;
import com.example.guardador_de_senhas.Model.ValidadorSenha;

import org.junit.Before;
import org.junit.Test;

public class ValidarSenhaTest {
    private ValidadorSenha val;

    @Test
    public void validar_dadosValidos_passa()
            throws DadosInvalidosException {
        Senha senhaInvalida = new Senha("Validacao" , "123");

    }

    @Test
    public void criarSenha_Sem_Nome(){
        assertThrows(DadosInvalidosException.class, () -> {
            new Senha("","123");
        });

    }

    @Test
    public void verificar_Espaco_nulos(){
        assertThrows(DadosInvalidosException.class, () -> {
            new Senha("","");
        });
    }


}
