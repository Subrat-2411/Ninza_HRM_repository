package com.crm.ninza_hrm.constants.endpointsTest;

public interface IEndPoints {

	
	String addProject="/addProject";
	
	String getProject="/project/{projectId}";
	
	String updateProject="/project/{projectId}";
	
	String deleteProject="/project/{projectId}";
	
	String getAllProjects="/projects";
	
	String getPaginatedAllProjects="/projects-paginated";
}
