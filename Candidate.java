package com.onlineVoting.model;


import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "candidate")
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "candidate_name", nullable = false, length = 100)
    private String name;

    @Column(name = "party", nullable = false, length = 100)
    private String party;

    @Column(name = "vote_count", nullable = false)
    private long voteCount = 0;

    @OneToMany(mappedBy = "candidate", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Vote> votes = new ArrayList<>();

    // Constructors
    public Candidate() {
    }

    public Candidate(String name, String party) {
        this.name = name;
        this.party = party;
        this.voteCount = 0;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getParty() {
        return party;
    }

    public void setParty(String party) {
        this.party = party;
    }

    public long getVoteCount() {
        return voteCount;
    }

    public void setVoteCount(long voteCount) {
        this.voteCount = voteCount;
    }

    // Increment vote count safely
    public void incrementVoteCount() {
        this.voteCount++;
    }

    public List<Vote> getVotes() {
        return votes;
    }

    // Add a vote and maintain bidirectional relationship
    public void addVote(Vote vote) {
        if (!votes.contains(vote)) {
            votes.add(vote);
            vote.setCandidate(this);
            incrementVoteCount(); // automatically update vote count
        }
    }

    // Remove a vote safely
    public void removeVote(Vote vote) {
        if (votes.contains(vote)) {
            votes.remove(vote);
            vote.setCandidate(null);
            voteCount = Math.max(0, voteCount - 1); // prevent negative vote count
        }
    }

    @Override
    public String toString() {
        return "Candidate{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", party='" + party + '\'' +
                ", voteCount=" + voteCount +
                '}';
    }
}
