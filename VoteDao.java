package com.onlineVoting.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.onlineVoting.config.HibernateUtil;
import com.onlineVoting.model.Vote;

public class VoteDao {

	// ================= SAVE =================
	public void saveVote(Vote vote) {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			session.persist(vote); // modern Hibernate recommendation (instead of save)
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}
			e.printStackTrace();
			throw new RuntimeException("Failed to save vote", e);
		}
	}

	// ================= UPDATE =================
	public void updateVote(Vote vote) {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			session.merge(vote);
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}
			e.printStackTrace();
			throw new RuntimeException("Failed to update vote", e);
		}
	}

	// ================= GET BY ID =================
	public Vote getVoteById(Long id) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			return session.get(Vote.class, id);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	// ================= GET BY VOTER ID =================
	// Most useful for "View My Vote" feature
	public Vote getVoteByVoterId(Long voterId) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			Query<Vote> query = session.createQuery("SELECT v FROM Vote v " + "WHERE v.voter.id = :voterId",
					Vote.class);
			query.setParameter("voterId", voterId);
			return query.uniqueResult(); // null if no vote found
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	// ================= DELETE =================
	public void deleteVote(Long id) {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();

			Vote vote = session.get(Vote.class, id);
			if (vote != null) {
				session.remove(vote); // modern Hibernate (instead of delete)
			} else {
				System.out.println("Vote not found with ID: " + id);
			}

			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}
			e.printStackTrace();
			throw new RuntimeException("Failed to delete vote", e);
		}
	}
}