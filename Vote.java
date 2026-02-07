package com.onlineVoting.model;

import java.time.LocalDateTime;
import javax.persistence.*;

@Entity
@Table(name = "vote", uniqueConstraints = @UniqueConstraint(name = "uk_voter_candidate", columnNames = {"voter_id", "candidate_id"}))
public class Vote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vote_id")
    private Long id;

    @ManyToOne                      // Default EAGER → candidate/voter easily load ho jayega
    @JoinColumn(name = "voter_id", nullable = false)
    private Voter voter;

    @ManyToOne
    @JoinColumn(name = "candidate_id", nullable = false)
    private Candidate candidate;

    @Column(name = "vote_time", nullable = false)
    private LocalDateTime voteTime;

    public Vote() {
        this.voteTime = LocalDateTime.now();
    }

    public Vote(Voter voter, Candidate candidate) {
        this.voteTime = LocalDateTime.now();
        if (voter != null) voter.addVote(this);
        if (candidate != null) candidate.addVote(this);
    }

    // Getters & Setters (recursion wala code hata diya)
    public Voter getVoter() { return voter; }
    public void setVoter(Voter voter) { this.voter = voter; }

    public Candidate getCandidate() { return candidate; }
    public void setCandidate(Candidate candidate) { this.candidate = candidate; }

    public LocalDateTime getVoteTime() { return voteTime; }
    public void setVoteTime(LocalDateTime voteTime) { this.voteTime = voteTime; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    @Override
    public String toString() {
        return "Vote{id=" + id + ", party=" + (candidate != null ? candidate.getParty() : null) + "}";
    }
}