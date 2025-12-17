package de.schauderhaft.jdbc2201;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jdbc.core.JdbcAggregateOperations;

@SpringBootTest
class Jdbc2201ApplicationTests {

	@Autowired
	private TenantUserRepository tenantUserRepository;

	@Test
	void contextLoads() {
		tenantUserRepository.findById(new TenantUserID("1", "2"));
	}

}
