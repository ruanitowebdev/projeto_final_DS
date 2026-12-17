package com.example.projetofinal.model;


/** Exceção lançada quando os dados de uma manutenção são inválidos. */
public class ValidacaoException extends Exception {
    public ValidacaoException(String message) { super(message); }
}
