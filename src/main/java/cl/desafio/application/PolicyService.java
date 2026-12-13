package cl.desafio.application;

import cl.desafio.domain.Policy;
import cl.desafio.domain.Quote;
import jakarta.enterprise.context.ApplicationScoped;

/** Casos de uso: emitir y consultar pólizas. */
@ApplicationScoped
public class PolicyService {

    private final QuoteRepository quoteRepository;
    private final PolicyRepository policyRepository;

    public PolicyService(QuoteRepository quoteRepository, PolicyRepository policyRepository) {
        this.quoteRepository = quoteRepository;
        this.policyRepository = policyRepository;
    }

    public Policy emit(String quoteId) {
        Quote quote = quoteRepository.findById(quoteId)
                .orElseThrow(() -> new ResourceNotFoundException("Cotización no encontrada: " + quoteId));

        if (policyRepository.existsByQuoteId(quoteId)) {
            throw new PolicyRejectedException("La cotización ya fue emitida");
        }

        if (!quote.data().canBeIssued()) {
            throw new PolicyRejectedException("La cotización no cumple las condiciones para emitir la póliza");
        }

        Policy policy = Policy.emitFrom(quote);
        policyRepository.save(policy);
        return policy;
    }

    public Policy findById(String id) {
        return policyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Póliza no encontrada: " + id));
    }
}