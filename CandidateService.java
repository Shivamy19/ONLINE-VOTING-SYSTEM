package com.onlineVoting.service;

import com.onlineVoting.dao.CandidateDao;
import com.onlineVoting.model.Candidate;

import java.util.List;

public class CandidateService {

    private final CandidateDao candidateDao = new CandidateDao();

    public boolean addCandidate(Candidate candidate) {
        // You can add validation here (name not empty, etc.)
        if (candidate.getName() == null || candidate.getName().trim().isEmpty()) {
            return false;
        }
        candidateDao.saveCandidate(candidate);
        return true;
    }

    public Candidate getCandidateById(Long id) {
        return candidateDao.findById(id);
    }

    public List<Candidate> getAllCandidates() {
        return candidateDao.getAllCandidates();
    }

    public void updateCandidate(Candidate candidate) {
        candidateDao.updateCandidate(candidate);
    }

    public void deleteCandidate(Long id) {
        candidateDao.deleteCandidate(id);
    }

    public void incrementVoteCount(Long candidateId) {
        Candidate candidate = candidateDao.findById(candidateId);
        if (candidate != null) {
            candidate.setVoteCount(candidate.getVoteCount() + 1);
            candidateDao.updateCandidate(candidate);
        }
    }
}