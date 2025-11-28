package com.crm.ninza_hrm.pojoUtility;

/**
 * @author Subrat Kumar Sahoo
 * 
 * This pojo class is used for Creating a Project.
 */
public class ProjectTest {

	private String projectName;
	private String createdBy;
	private int teamSize;

	private String status;

	/*
	 * InvalidDefinitionException will display if not present during Deserialization
	 */
	public ProjectTest() {

	}

	/**
	 *
	 * @param projectName
	 * @param createdBy
	 * @param teamSize
	 * @param status
	 */
	public ProjectTest(String projectName, String createdBy, int teamSize, String status) {

		super();

		this.projectName = projectName;

		this.createdBy = createdBy;

		this.teamSize = teamSize;

		this.status = status;
	}
	
	/*This is without providing teamSize*/
	
	public ProjectTest(String projectName, String createdBy, String status) {

		super();

		this.projectName = projectName;

		this.createdBy = createdBy;

		this.status = status;
	}
	
	/*This is without providing CreatedBy*/
	public ProjectTest(String projectName, int teamSize, String status) {

		super();

		this.projectName = projectName;

		this.teamSize = teamSize;

		this.status = status;
	}
	
	/*This is  without providing status */
	public ProjectTest(String projectName, String createdBy, int teamSize) {

		super();

		this.projectName = projectName;

		this.createdBy = createdBy;

		this.teamSize = teamSize;

	}

	/*This is  without providing Project Name */
	
	public ProjectTest(int teamSize,String createdBy,String status) {

		super();

		this.createdBy = createdBy;

		this.teamSize = teamSize;

		this.status = status;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public int getTeamSize() {
		return teamSize;
	}

	public void setTeamSize(int teamSize) {
		this.teamSize = teamSize;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
