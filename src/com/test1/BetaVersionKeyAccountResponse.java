package com.test1;

public class BetaVersionKeyAccountResponse {
	private Integer betaVersionTemplateId;
	private String betaVersionTemplateOwner;
	private boolean activeAccount;
	private Integer betaVersionTemplateTyepId;
	private String betaVersionTemplateType;
	private String betaVersionTemplateStatus;
	private Integer betaVersionTemplateDescription;
	private Integer authorizerCount;
	private String accountCountryCode;
	private Integer accountRegionCode;
	private String accountDefinition;
	private String Status;
	private String remarks;

	public BetaVersionKeyAccountResponse() {

	}

	public BetaVersionKeyAccountResponse(Integer betaVersionTemplateId, String betaVersionTemplateOwner,
			boolean activeAccount, Integer betaVersionTemplateTyepId, String betaVersionTemplateType,
			String betaVersionTemplateStatus, Integer betaVersionTemplateDescription, Integer authorizerCount,
			String accountCountryCode, Integer accountRegionCode, String accountDefinition, String status,
			String remarks) {
		super();
		this.betaVersionTemplateId = betaVersionTemplateId;
		this.betaVersionTemplateOwner = betaVersionTemplateOwner;
		this.activeAccount = activeAccount;
		this.betaVersionTemplateTyepId = betaVersionTemplateTyepId;
		this.betaVersionTemplateType = betaVersionTemplateType;
		this.betaVersionTemplateStatus = betaVersionTemplateStatus;
		this.betaVersionTemplateDescription = betaVersionTemplateDescription;
		this.authorizerCount = authorizerCount;
		this.accountCountryCode = accountCountryCode;
		this.accountRegionCode = accountRegionCode;
		this.accountDefinition = accountDefinition;
		Status = status;
		this.remarks = remarks;
	}

	public Integer getBetaVersionTemplateId() {
		return betaVersionTemplateId;
	}

	public void setBetaVersionTemplateId(Integer betaVersionTemplateId) {
		this.betaVersionTemplateId = betaVersionTemplateId;
	}

	public String getBetaVersionTemplateOwner() {
		return betaVersionTemplateOwner;
	}

	public void setBetaVersionTemplateOwner(String betaVersionTemplateOwner) {
		this.betaVersionTemplateOwner = betaVersionTemplateOwner;
	}

	public boolean isActiveAccount() {
		return activeAccount;
	}

	public void setActiveAccount(boolean activeAccount) {
		this.activeAccount = activeAccount;
	}

	public Integer getBetaVersionTemplateTyepId() {
		return betaVersionTemplateTyepId;
	}

	public void setBetaVersionTemplateTyepId(Integer betaVersionTemplateTyepId) {
		this.betaVersionTemplateTyepId = betaVersionTemplateTyepId;
	}

	public String getBetaVersionTemplateType() {
		return betaVersionTemplateType;
	}

	public void setBetaVersionTemplateType(String betaVersionTemplateType) {
		this.betaVersionTemplateType = betaVersionTemplateType;
	}

	public String getBetaVersionTemplateStatus() {
		return betaVersionTemplateStatus;
	}

	public void setBetaVersionTemplateStatus(String betaVersionTemplateStatus) {
		this.betaVersionTemplateStatus = betaVersionTemplateStatus;
	}

	public Integer getBetaVersionTemplateDescription() {
		return betaVersionTemplateDescription;
	}

	public void setBetaVersionTemplateDescription(Integer betaVersionTemplateDescription) {
		this.betaVersionTemplateDescription = betaVersionTemplateDescription;
	}

	public Integer getAuthorizerCount() {
		return authorizerCount;
	}

	public void setAuthorizerCount(Integer authorizerCount) {
		this.authorizerCount = authorizerCount;
	}

	public String getAccountCountryCode() {
		return accountCountryCode;
	}

	public void setAccountCountryCode(String accountCountryCode) {
		this.accountCountryCode = accountCountryCode;
	}

	public Integer getAccountRegionCode() {
		return accountRegionCode;
	}

	public void setAccountRegionCode(Integer accountRegionCode) {
		this.accountRegionCode = accountRegionCode;
	}

	public String getAccountDefinition() {
		return accountDefinition;
	}

	public void setAccountDefinition(String accountDefinition) {
		this.accountDefinition = accountDefinition;
	}

	public String getStatus() {
		return Status;
	}

	public void setStatus(String status) {
		Status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

}
