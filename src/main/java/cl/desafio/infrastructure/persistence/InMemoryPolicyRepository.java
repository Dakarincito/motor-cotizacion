package cl.desafio.infrastructure.persistence;

import cl.desafio.application.PolicyRepository;
import cl.desafio.domain.Policy;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/** Adaptador de salida: guarda las pólizas en memoria. */
@ApplicationScoped
public class InMemoryPolicyRepository implements PolicyRepository {

    private final Map<String, Policy> policies = new ConcurrentHashMap<>();


    @Override
    public void save(Policy policy) {
        policies.put(policy.id(), policy);
    }

    @Override
    public Optional<Policy> findById(String id) {
        return Optional.ofNullable(policies.get(id));
    }

    @Override
    public boolean existsByQuoteId(String quoteId) {
        for (Policy policy : policies.values()) {
            if (policy.quoteId().equals(quoteId)) {
                return true;
            }
        }
        return false;
    }


}