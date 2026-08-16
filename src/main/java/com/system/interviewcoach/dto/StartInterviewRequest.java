package com.system.interviewcoach.dto;

import com.system.interviewcoach.model.Difficulty;

public class StartInterviewRequest {

	   private String candidateName;
	    private Difficulty difficulty;
	    private String topic; // optional - fintech, social media etc

	    public String getCandidateName() { 
	        return candidateName; 
	    }

	    public void setCandidateName(String candidateName) { 
	        this.candidateName = candidateName; 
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
}
