package br.com.sistema.application.exception;

public class ObjetoEmUsoException extends Exception{

    public ObjetoEmUsoException(String msg){
        super(msg);
    }

    public ObjetoEmUsoException(String msg, Throwable cause){
        super(msg, cause);
    }
}
