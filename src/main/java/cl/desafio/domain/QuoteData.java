package cl.desafio.domain;


public interface QuoteData {

    ProductType product();

    /** Indica si se puede emitir una póliza con estos datos. Por defecto, sí. */
    default boolean canBeIssued() {
        return true;
    }
}