package de.schauderhaft.jdbc2201;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

public class TenantUser {
	@Id
	private TenantUserID id;
	private String alias;

	public TenantUserID getId() {
		return id;
	}

	public void setId(TenantUserID id) {
		this.id = id;
	}

	public String getAlias() {
		return alias;
	}

	public void setAlias(String alias) {
		this.alias = alias;
	}
}