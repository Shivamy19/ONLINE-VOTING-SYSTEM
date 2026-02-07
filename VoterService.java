package com.onlineVoting.service;

import com.onlineVoting.dao.VoterDao;
import com.onlineVoting.model.Voter;

public class VoterService {

    private VoterDao voterDao = new VoterDao();

    public boolean registerVoter(Voter voter) {
        voterDao.saveVoter(voter);
		return false;
    }

    public void updateVoter(Voter voter) {
        voterDao.updateVoter(voter);
    }

    public Voter getVoterById(Long id) {
        return voterDao.getVoterById(id);
    }

    public void deleteVoter(Long id) {
        voterDao.deleteVoter(id);
    }
}
