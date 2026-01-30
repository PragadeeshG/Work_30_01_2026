package com.test1;

public class dcServerlessContainerUpdtSys {
	private Integer enterpriseCode;
	private Integer dcsConsoleCode;
	private String dcsConsoleCodePosition;
	private String dcsConsoleCodeLength;
	private String dcsConsoleDigitsPosition;
	private String dcsConsoleDigitsLength;
	private boolean fileHoldingPosition;
	private String fileLength;
	private String requiredMetaPosition;
	private String requiredMetaLength;
	private String delAllowed;
	private String forceDel;
	private String purgeSpaceName;
	private String futureDatedCode;

	public dcServerlessContainerUpdtSys() {

	}

	public dcServerlessContainerUpdtSys(Integer enterpriseCode, Integer dcsConsoleCode, String dcsConsoleCodePosition,
			String dcsConsoleCodeLength, String dcsConsoleDigitsPosition, String dcsConsoleDigitsLength,
			boolean fileHoldingPosition, String fileLength, String requiredMetaPosition, String requiredMetaLength,
			String delAllowed, String forceDel, String purgeSpaceName, String futureDatedCode) {
		super();
		this.enterpriseCode = enterpriseCode;
		this.dcsConsoleCode = dcsConsoleCode;
		this.dcsConsoleCodePosition = dcsConsoleCodePosition;
		this.dcsConsoleCodeLength = dcsConsoleCodeLength;
		this.dcsConsoleDigitsPosition = dcsConsoleDigitsPosition;
		this.dcsConsoleDigitsLength = dcsConsoleDigitsLength;
		this.fileHoldingPosition = fileHoldingPosition;
		this.fileLength = fileLength;
		this.requiredMetaPosition = requiredMetaPosition;
		this.requiredMetaLength = requiredMetaLength;
		this.delAllowed = delAllowed;
		this.forceDel = forceDel;
		this.purgeSpaceName = purgeSpaceName;
		this.futureDatedCode = futureDatedCode;
	}

	public Integer getEnterpriseCode() {
		return enterpriseCode;
	}

	public void setEnterpriseCode(Integer enterpriseCode) {
		this.enterpriseCode = enterpriseCode;
	}

	public Integer getDcsConsoleCode() {
		return dcsConsoleCode;
	}

	public void setDcsConsoleCode(Integer dcsConsoleCode) {
		this.dcsConsoleCode = dcsConsoleCode;
	}

	public String getDcsConsoleCodePosition() {
		return dcsConsoleCodePosition;
	}

	public void setDcsConsoleCodePosition(String dcsConsoleCodePosition) {
		this.dcsConsoleCodePosition = dcsConsoleCodePosition;
	}

	public String getDcsConsoleCodeLength() {
		return dcsConsoleCodeLength;
	}

	public void setDcsConsoleCodeLength(String dcsConsoleCodeLength) {
		this.dcsConsoleCodeLength = dcsConsoleCodeLength;
	}

	public String getDcsConsoleDigitsPosition() {
		return dcsConsoleDigitsPosition;
	}

	public void setDcsConsoleDigitsPosition(String dcsConsoleDigitsPosition) {
		this.dcsConsoleDigitsPosition = dcsConsoleDigitsPosition;
	}

	public String getDcsConsoleDigitsLength() {
		return dcsConsoleDigitsLength;
	}

	public void setDcsConsoleDigitsLength(String dcsConsoleDigitsLength) {
		this.dcsConsoleDigitsLength = dcsConsoleDigitsLength;
	}

	public boolean isFileHoldingPosition() {
		return fileHoldingPosition;
	}

	public void setFileHoldingPosition(boolean fileHoldingPosition) {
		this.fileHoldingPosition = fileHoldingPosition;
	}

	public String getFileLength() {
		return fileLength;
	}

	public void setFileLength(String fileLength) {
		this.fileLength = fileLength;
	}

	public String getRequiredMetaPosition() {
		return requiredMetaPosition;
	}

	public void setRequiredMetaPosition(String requiredMetaPosition) {
		this.requiredMetaPosition = requiredMetaPosition;
	}

	public String getRequiredMetaLength() {
		return requiredMetaLength;
	}

	public void setRequiredMetaLength(String requiredMetaLength) {
		this.requiredMetaLength = requiredMetaLength;
	}

	public String getDelAllowed() {
		return delAllowed;
	}

	public void setDelAllowed(String delAllowed) {
		this.delAllowed = delAllowed;
	}

	public String getForceDel() {
		return forceDel;
	}

	public void setForceDel(String forceDel) {
		this.forceDel = forceDel;
	}

	public String getPurgeSpaceName() {
		return purgeSpaceName;
	}

	public void setPurgeSpaceName(String purgeSpaceName) {
		this.purgeSpaceName = purgeSpaceName;
	}

	public String getFutureDatedCode() {
		return futureDatedCode;
	}

	public void setFutureDatedCode(String futureDatedCode) {
		this.futureDatedCode = futureDatedCode;
	}

}
