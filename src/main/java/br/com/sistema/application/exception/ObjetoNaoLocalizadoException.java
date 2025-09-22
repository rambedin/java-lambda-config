package br.com.sistema.application.exception;

public class ObjetoNaoLocalizadoException extends Exception{

    public ObjetoNaoLocalizadoException(String msg){
        super(msg);
    }

    public ObjetoNaoLocalizadoException(String msg, Throwable cause){
        super(msg, cause);
    }
}
