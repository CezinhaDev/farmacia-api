package com.ApiFarmacia.demo.exceptions;

public class RecursoNaoEncontrado extends RuntimeException {

    // exceção personalizada para recurso não encontrado
    public RecursoNaoEncontrado(String mensagem) {
        super(mensagem);
    }

}
