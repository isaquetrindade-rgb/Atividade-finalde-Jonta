package com.example.guardador_de_senhas.Model;

public class ValidadorSenha {


    /**
     * Valida os dados basicos da senha antes de cadastrar ou editar.
     *
     * @param senha senha a ser validada.
     * @throws DadosInvalidosException Caso o nome seja vazio ou a senha seja vazia
     */
    public void validarSenha(Senha senha) throws DadosInvalidosException {

        if (senha.getNomeSenha() == null || senha.getNomeSenha().trim().isEmpty()) {
            throw new DadosInvalidosException("O nome da senha é obrigatório.");
        }
        if (senha.getSenha() == null || senha.getSenha().trim().isEmpty()) {
            throw new DadosInvalidosException("A senha seu jumento");
        }
    }


}