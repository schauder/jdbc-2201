package de.schauderhaft.jdbc2201;

import org.springframework.data.repository.ListCrudRepository;

public interface TenantUserRepository extends ListCrudRepository<TenantUser, TenantUserID> {
}
