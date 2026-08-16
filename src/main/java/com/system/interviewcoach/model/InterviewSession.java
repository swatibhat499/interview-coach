package com.system.interviewcoach.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class InterviewSession {

	 private String sessionId;
	    private String candidateName;
	    private String problem;
	    private Difficulty difficulty;
	    private String topic;
	    private InterviewStatus status;
	    private LocalDateTime startTime;
	    private LocalDateTime endTime;
	    private List<QnA> qnaList;

	    public InterviewSession(
	            String sessionId,
	            String candidateName,
	            Difficulty difficulty,
	            String topic) {
	        this.sessionId = sessionId;
	        this.candidateName = candidateName;
	        this.difficulty = difficulty;
	        this.topic = topic;
	        this.status = InterviewStatus.NOT_STARTED;
	        this.qnaList = new ArrayList<>();
	    }

	    // Getters and Setters
	    public String getSessionId() { 
	        return sessionId; 
	    }
	    
	    public String getCandidateName() { 
	        return candidateName; 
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
	    
	    public String getTopic() { 
	        return topic; 
	    }
	    
	    public InterviewStatus getStatus() { 
	        return status; 
	    }
	    
	    public void setStatus(InterviewStatus status) { 
	        this.status = status; 
	    }
	    
	    public LocalDateTime getStartTime() { 
	        return startTime; 
	    }
	    
	    public void setStartTime(LocalDateTime startTime) { 
	        this.startTime = startTime; 
	    }
	    
	    public LocalDateTime getEndTime() { 
	        return endTime; 
	    }
	    
	    public void setEndTime(LocalDateTime endTime) { 
	        this.endTime = endTime; 
	    }
	    
	    public List<QnA> getQnaList() { 
	        return qnaList; 
	    }
	    
	    public void addQnA(QnA qna) { 
	        this.qnaList.add(qna); 
	    }
	
}
