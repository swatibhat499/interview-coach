package com.system.interviewcoach.model;

public class QnA {

	  private int sequenceNumber;
	    private String question;
	    private String candidateAnswer;
	    private String idealAnswer;
	    private String missedPoints;
	    private Integer score;

	    public QnA(int sequenceNumber, String question) {
	        this.sequenceNumber = sequenceNumber;
	        this.question = question;
	    }

	    // Getters and Setters
	    public int getSequenceNumber() { 
	        return sequenceNumber; 
	    }

	    public String getQuestion() { 
	        return question; 
	    }

	    public String getCandidateAnswer() { 
	        return candidateAnswer; 
	    }

	    public void setCandidateAnswer(
	            String candidateAnswer) { 
	        this.candidateAnswer = candidateAnswer; 
	    }

	    public String getIdealAnswer() { 
	        return idealAnswer; 
	    }

	    public void setIdealAnswer(String idealAnswer) { 
	        this.idealAnswer = idealAnswer; 
	    }

	    public String getMissedPoints() { 
	        return missedPoints; 
	    }

	    public void setMissedPoints(String missedPoints) { 
	        this.missedPoints = missedPoints; 
	    }

	    public Integer getScore() { 
	        return score; 
	    }

	    public void setScore(Integer score) { 
	        this.score = score; 
	    }
}
