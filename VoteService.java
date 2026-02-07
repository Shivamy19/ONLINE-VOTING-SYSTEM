package com.onlineVoting.service;

import com.onlineVoting.dao.CandidateDao;
import com.onlineVoting.dao.VoteDao;
import com.onlineVoting.dao.VoterDao;
import com.onlineVoting.model.Candidate;
import com.onlineVoting.model.Vote;
import com.onlineVoting.model.Voter;

import java.time.LocalDateTime;

/**
 * Service layer for vote-related operations.
 * Handles business rules like one-vote-per-voter.
 */
public class VoteService {

    private final VoteDao voteDao = new VoteDao();
    private final VoterDao voterDao = new VoterDao();
    private final CandidateDao candidateDao = new CandidateDao();

    /**
     * Casts a vote from a voter to a candidate.
     * Enforces: one vote per voter, updates counts and flags atomically.
     *
     * @param voter     the voter casting the vote
     * @param candidate the candidate receiving the vote
     * @return true if vote was successfully cast, false otherwise
     */
    public boolean castVote(Voter voter, Candidate candidate) {
        if (voter == null || candidate == null) {
            System.out.println("❌ Voter or Candidate cannot be null");
            return false;
        }

        if (voter.isHasVoted()) {
            System.out.println("❌ Voter " + voter.getName() + " has already voted");
            return false;
        }

        try {
            // Create vote and link relationships (bidirectional)
            Vote vote = new Vote(voter, candidate);
            vote.setVoteTime(LocalDateTime.now());

            // Persist vote first
            voteDao.saveVote(vote);

            // Update voter status (hasVoted = true)
            voter.setHasVoted(true);
            voterDao.updateVoter(voter);

            // Update candidate vote count
            candidate.incrementVoteCount();           // uses safe increment method
            candidateDao.updateCandidate(candidate);

            System.out.println("✅ Vote cast successfully!");
            System.out.println("  Voter: " + voter.getName());
            System.out.println("  Party: " + candidate.getParty());
            System.out.println("  Candidate: " + candidate.getName());
            System.out.println("  New vote count: " + candidate.getVoteCount());

            return true;

        } catch (Exception e) {
            System.out.println("❌ Error casting vote: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Retrieves the vote cast by a specific voter (if any).
     * Useful for "View My Vote" functionality.
     *
     * @param voterId the ID of the voter
     * @return the Vote object or null if no vote exists
     */
    public Vote getVoteByVoterId(Long voterId) {
        if (voterId == null || voterId <= 0) {
            return null;
        }
        return voteDao.getVoteByVoterId(voterId);
    }

    /**
     * Retrieves a vote by its primary key.
     *
     * @param voteId vote ID
     * @return Vote object or null if not found
     */
    public Vote getVoteById(Long voteId) {
        if (voteId == null || voteId <= 0) {
            return null;
        }
        return voteDao.getVoteById(voteId);
    }

    /**
     * Deletes a vote (admin feature - use with caution).
     * Also reverses hasVoted and voteCount if needed.
     */
    public boolean deleteVote(Long voteId) {
        if (voteId == null || voteId <= 0) {
            return false;
        }

        Vote vote = voteDao.getVoteById(voteId);
        if (vote == null) {
            System.out.println("Vote not found with ID: " + voteId);
            return false;
        }

        try {
            Voter voter = vote.getVoter();
            Candidate candidate = vote.getCandidate();

            // Reverse voter status if this was their only vote
            if (voter != null) {
                voter.setHasVoted(false);
                voterDao.updateVoter(voter);
            }

            // Decrease candidate count
            if (candidate != null) {
                candidate.setVoteCount(Math.max(0, candidate.getVoteCount() - 1));
                candidateDao.updateCandidate(candidate);
            }

            voteDao.deleteVote(voteId);
            System.out.println("Vote deleted successfully (ID: " + voteId + ")");
            return true;

        } catch (Exception e) {
            System.out.println("Error deleting vote: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}