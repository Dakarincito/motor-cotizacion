package cl.desafio.application;

/** Para cuando NO existe la cotización o la póliza buscada. */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}