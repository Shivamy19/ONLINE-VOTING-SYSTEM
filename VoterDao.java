package com.onlineVoting.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.onlineVoting.config.HibernateUtil;
import com.onlineVoting.model.Voter;

public class VoterDao {

    // ================= SAVE =================
    public void saveVoter(Voter voter) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(voter);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // ================= GET BY ID =================
    public Voter getVoterById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Voter.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ================= UPDATE =================
    public void updateVoter(Voter voter) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // 🔥 update ❌ → merge ✅
            session.merge(voter);

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // ================= DELETE =================
    public void deleteVoter(Long id) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Voter voter = session.get(Voter.class, id);
            if (voter != null) {
                session.delete(voter);
            } else {
                System.out.println("❌ Voter not found with ID: " + id);
            }

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}
