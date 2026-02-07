package com.onlineVoting.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.onlineVoting.config.HibernateUtil;
import com.onlineVoting.model.Candidate;

public class CandidateDao {

    // ================= SAVE =================
    public void saveCandidate(Candidate candidate) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(candidate);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // ================= UPDATE =================
    public void updateCandidate(Candidate candidate) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // 🔥 IMPORTANT: merge instead of update (safer for detached objects)
            session.merge(candidate);

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // ================= GET BY ID =================
    public Candidate getCandidateById(Long id) {
        Candidate candidate = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // ❌ Transaction not required for read
            candidate = session.get(Candidate.class, id);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return candidate; // null if not found
    }

    // ================= DELETE =================
    public void deleteCandidate(Long id) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Candidate candidate = session.get(Candidate.class, id);
            if (candidate != null) {
                session.delete(candidate);
            } else {
                System.out.println("❌ Candidate not found with ID: " + id);
            }

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

	public Candidate findById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	public List<Candidate> getAllCandidates() {
		// TODO Auto-generated method stub
		return null;
	}
}
