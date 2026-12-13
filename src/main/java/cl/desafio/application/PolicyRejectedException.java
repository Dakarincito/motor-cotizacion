package cl.desafio.application;

/** Para cuando la regla rechaza la emision, es decir,Vida con más de 70 años */
public class PolicyRejectedException extends RuntimeException {

    public PolicyRejectedException(String message) {
        super(message);
    }
}
