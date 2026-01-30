package com.test1;

public class dcServerlessContainerUpdtSysAuth {
	private Integer dcsConsoleId;
	private String dcsConsoleOwner;
	private boolean activeAccount;
	private Integer dcsConsoleTypeId;
	private String dcsConsoleType;
	private String dcsConsoleStatus;
	private Integer dcsConsoleDescription;
	private Integer authorizerCount;
	private String authCountry;
	private Integer authRegionCode;
	private String exceptions;
	private String Status;
	private String remarks;

	public dcServerlessContainerUpdtSysAuth() {

	}

	public dcServerlessContainerUpdtSysAuth(Integer dcsConsoleId, String dcsConsoleOwner, boolean activeAccount,
			Integer dcsConsoleTypeId, String dcsConsoleType, String dcsConsoleStatus, Integer dcsConsoleDescription,
			Integer authorizerCount, String authCountry, Integer authRegionCode, String exceptions, String status,
			String remarks) {
		super();
		this.dcsConsoleId = dcsConsoleId;
		this.dcsConsoleOwner = dcsConsoleOwner;
		this.activeAccount = activeAccount;
		this.dcsConsoleTypeId = dcsConsoleTypeId;
		this.dcsConsoleType = dcsConsoleType;
		this.dcsConsoleStatus = dcsConsoleStatus;
		this.dcsConsoleDescription = dcsConsoleDescription;
		this.authorizerCount = authorizerCount;
		this.authCountry = authCountry;
		this.authRegionCode = authRegionCode;
		this.exceptions = exceptions;
		Status = status;
		this.remarks = remarks;
	}

	public Integer getDcsConsoleId() {
		return dcsConsoleId;
	}

	public void setDcsConsoleId(Integer dcsConsoleId) {
		this.dcsConsoleId = dcsConsoleId;
	}

	public String getDcsConsoleOwner() {
		return dcsConsoleOwner;
	}

	public void setDcsConsoleOwner(String dcsConsoleOwner) {
		this.dcsConsoleOwner = dcsConsoleOwner;
	}

	public boolean isActiveAccount() {
		return activeAccount;
	}

	public void setActiveAccount(boolean activeAccount) {
		this.activeAccount = activeAccount;
	}

	public Integer getDcsConsoleTypeId() {
		return dcsConsoleTypeId;
	}

	public void setDcsConsoleTypeId(Integer dcsConsoleTypeId) {
		this.dcsConsoleTypeId = dcsConsoleTypeId;
	}

	public String getDcsConsoleType() {
		return dcsConsoleType;
	}

	public void setDcsConsoleType(String dcsConsoleType) {
		this.dcsConsoleType = dcsConsoleType;
	}

	public String getDcsConsoleStatus() {
		return dcsConsoleStatus;
	}

	public void setDcsConsoleStatus(String dcsConsoleStatus) {
		this.dcsConsoleStatus = dcsConsoleStatus;
	}

	public Integer getDcsConsoleDescription() {
		return dcsConsoleDescription;
	}

	public void setDcsConsoleDescription(Integer dcsConsoleDescription) {
		this.dcsConsoleDescription = dcsConsoleDescription;
	}

	public Integer getAuthorizerCount() {
		return authorizerCount;
	}

	public void setAuthorizerCount(Integer authorizerCount) {
		this.authorizerCount = authorizerCount;
	}

	public String getAuthCountry() {
		return authCountry;
	}

	public void setAuthCountry(String authCountry) {
		this.authCountry = authCountry;
	}

	public Integer getAuthRegionCode() {
		return authRegionCode;
	}

	public void setAuthRegionCode(Integer authRegionCode) {
		this.authRegionCode = authRegionCode;
	}

	public String getExceptions() {
		return exceptions;
	}

	public void setExceptions(String exceptions) {
		this.exceptions = exceptions;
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
