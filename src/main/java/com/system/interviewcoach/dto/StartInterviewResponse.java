package com.system.interviewcoach.dto;

import com.system.interviewcoach.model.Difficulty;
import com.system.interviewcoach.model.InterviewStatus;

public class StartInterviewResponse {

	  private String sessionId;
	    private String candidateName;
	    private String problem;
	    private Difficulty difficulty;
	    private String topic;
	    private InterviewStatus status;
	    private String openingMessage;

	    // Getters and Setters
	    public String getSessionId() { 
	        return sessionId; 
	    }

	    public void setSessionId(String sessionId) { 
	        this.sessionId = sessionId; 
	    }

	    public String getCandidateName() { 
	        return candidateName; 
	    }

	    public void setCandidateName(
	            String candidateName) { 
	        this.candidateName = candidateName; 
	    }

	    public String getProblem() { 
	        return problem; 
	    }

	    public void setProblem(String problem) { 
	        this.problem = problem; 
	    }

	    public Difficulty getDifficulty() { 
	        return difficulty; 
	    }

	    public void setDifficulty(Difficulty difficulty) { 
	        this.difficulty = difficulty; 
	    }

	    public String getTopic() { 
	        return topic; 
	    }

	    public void setTopic(String topic) { 
	        this.topic = topic; 
	    }

	    public InterviewStatus getStatus() { 
	        return status; 
	    }

	    public void setStatus(InterviewStatus status) { 
	        this.status = status; 
	    }

	    public String getOpeningMessage() { 
	        return openingMessage; 
	    }

	    public void setOpeningMessage(
	            String openingMessage) { 
	        this.openingMessage = openingMessage; 
	    }
}
