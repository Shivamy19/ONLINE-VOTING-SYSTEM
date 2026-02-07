package com.onlineVoting;

import com.onlineVoting.model.Candidate;
import com.onlineVoting.model.Vote;
import com.onlineVoting.model.Voter;
import com.onlineVoting.service.CandidateService;
import com.onlineVoting.service.VoteService;
import com.onlineVoting.service.VoterService;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        VoterService voterService = new VoterService();
        CandidateService candidateService = new CandidateService();
        VoteService voteService = new VoteService();

        boolean exit = false;

        while (!exit) {
            System.out.println("\n══════════════════════════════════════");
            System.out.println("      VOTING MACHINE - MAIN MENU      ");
            System.out.println("══════════════════════════════════════");
            System.out.println(" 1. Register New Voter");
            System.out.println(" 2. Add New Candidate");
            System.out.println(" 3. Cast Vote");
            System.out.println(" 4. Update Voter Details");
            System.out.println(" 5. Delete Candidate");
            System.out.println(" 6. View Vote by Vote ID");
            System.out.println(" 7. View My Vote (Who I voted for)");
            System.out.println(" 0. Exit Application");
            System.out.println("══════════════════════════════════════");
            System.out.print("Enter your choice (0-7): ");

            int choice = getIntInput(sc);

            switch (choice) {
                case 1 : registerVoter(sc, voterService);
                case 2 : addCandidate(sc, candidateService);
                case 3 : castVote(sc, voterService, candidateService, voteService);
                case 4 : updateVoter(sc, voterService);
                case 5 : deleteCandidate(sc, candidateService);
                case 6 : viewVoteById(sc, voteService);
                case 7 : viewMyVote(sc, voterService, voteService);
                case 0 : {
                    exit = true;
                    System.out.println("\nThank you for using Voting Machine. Goodbye!");
                }
                default : System.out.println("❌ Invalid choice. Please enter a number between 0 and 7.");
            }
        }

        sc.close();
        // HibernateUtil.shutdown();  // Uncomment if you want to cleanly close session factory
    }

    // ────────────────────────────────────────────────
    //                HELPER METHODS
    // ────────────────────────────────────────────────

    private static void registerVoter(Scanner sc, VoterService voterService) {
        System.out.print("Enter Voter Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Age: ");
        int age = getIntInput(sc);

        if (age < 18) {
            System.out.println("❌ Age must be 18 or above to register as voter.");
            return;
        }

        Voter voter = new Voter(name, age);
        voterService.registerVoter(voter);

        if (voter.getId() != null) {
            System.out.println("✅ Voter registered successfully!");
            System.out.println("   Voter ID   : " + voter.getId());
            System.out.println("   Name       : " + voter.getName());
            System.out.println("   Age        : " + voter.getAge());
        } else {
            System.out.println("❌ Failed to register voter. Please try again.");
        }
    }

    private static void addCandidate(Scanner sc, CandidateService candidateService) {
        System.out.print("Enter Candidate Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Party Name: ");
        String party = sc.nextLine().trim();

        Candidate candidate = new Candidate(name, party);
        candidateService.addCandidate(candidate);

        if (candidate.getId() != null) {
            System.out.println("✅ Candidate added successfully!");
            System.out.println("   ID       : " + candidate.getId());
            System.out.println("   Name     : " + candidate.getName());
            System.out.println("   Party    : " + candidate.getParty());
        } else {
            System.out.println("❌ Failed to add candidate.");
        }
    }

    private static void castVote(Scanner sc, VoterService voterService,
                                 CandidateService candidateService, VoteService voteService) {
        System.out.print("Enter Voter ID: ");
        long voterId = getLongInput(sc);

        System.out.print("Enter Candidate ID: ");
        long candidateId = getLongInput(sc);

        Voter voter = voterService.getVoterById(voterId);
        Candidate candidate = candidateService.getCandidateById(candidateId);

        if (voter == null) {
            System.out.println("❌ Voter with ID " + voterId + " not found.");
            return;
        }
        if (candidate == null) {
            System.out.println("❌ Candidate with ID " + candidateId + " not found.");
            return;
        }

        boolean success = voteService.castVote(voter, candidate);

        if (success) {
            System.out.println("\n╔════════════════════════════════════╗");
            System.out.println("║         VOTE CAST SUCCESSFULLY     ║");
            System.out.println("╚════════════════════════════════════╝");
            System.out.println(" You voted for party → " + candidate.getParty());
            System.out.println(" Candidate          → " + candidate.getName());
            System.out.println(" Current vote count → " + candidate.getVoteCount());
            System.out.println("══════════════════════════════════════");
        }
    }

    private static void updateVoter(Scanner sc, VoterService voterService) {
        System.out.print("Enter Voter ID to update: ");
        long id = getLongInput(sc);

        Voter voter = voterService.getVoterById(id);
        if (voter == null) {
            System.out.println("❌ Voter not found with ID: " + id);
            return;
        }

        System.out.println("Current details:");
        System.out.println("  Name: " + voter.getName());
        System.out.println("  Age : " + voter.getAge());

        System.out.print("New name (press Enter to keep current): ");
        String newName = sc.nextLine().trim();
        if (!newName.isEmpty()) {
            voter.setName(newName);
        }

        System.out.print("New age (press Enter to keep current): ");
        String ageInput = sc.nextLine().trim();
        if (!ageInput.isEmpty()) {
            try {
                int newAge = Integer.parseInt(ageInput);
                voter.setAge(newAge);
            } catch (NumberFormatException e) {
                System.out.println("Invalid age format → keeping current age.");
            }
        }

        voterService.updateVoter(voter);
        System.out.println("✅ Voter details updated successfully.");
    }

    private static void deleteCandidate(Scanner sc, CandidateService candidateService) {
        System.out.print("Enter Candidate ID to delete: ");
        long id = getLongInput(sc);

        Candidate candidate = candidateService.getCandidateById(id);
        if (candidate == null) {
            System.out.println("❌ Candidate not found with ID: " + id);
            return;
        }

        System.out.print("Are you sure you want to delete " + candidate.getName() + " (" + candidate.getParty() + ")? (yes/no): ");
        String confirm = sc.nextLine().trim().toLowerCase();

        if (confirm.equals("yes") || confirm.equals("y")) {
            candidateService.deleteCandidate(id);
            System.out.println("✅ Candidate deleted successfully.");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static void viewVoteById(Scanner sc, VoteService voteService) {
        System.out.print("Enter Vote ID: ");
        long voteId = getLongInput(sc);

        Vote vote = voteService.getVoteById(voteId);
        printVoteDetails(vote);
    }

    private static void viewMyVote(Scanner sc, VoterService voterService, VoteService voteService) {
        System.out.print("Enter your Voter ID: ");
        long voterId = getLongInput(sc);

        Vote vote = voteService.getVoteByVoterId(voterId);

        if (vote == null) {
            Voter voter = voterService.getVoterById(voterId);
            if (voter == null) {
                System.out.println("❌ No voter found with ID: " + voterId);
            } else if (!voter.isHasVoted()) {
                System.out.println("❌ You have not cast any vote yet.");
            } else {
                System.out.println("❌ Vote record not found (possible data inconsistency).");
            }
            return;
        }

        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║           YOUR VOTE RECORD         ║");
        System.out.println("╚════════════════════════════════════╝");
        printVoteDetails(vote);
    }

    private static void printVoteDetails(Vote vote) {
        if (vote == null) {
            System.out.println("❌ Vote not found.");
            return;
        }

        System.out.println("Vote ID      : " + vote.getId());
        System.out.println("Voter        : " + (vote.getVoter() != null ? vote.getVoter().getName() : "N/A"));
        System.out.println("Candidate    : " + (vote.getCandidate() != null ? vote.getCandidate().getName() : "N/A"));
        System.out.println("Party        : " + (vote.getCandidate() != null ? vote.getCandidate().getParty() : "N/A"));
        System.out.println("Voted at     : " + vote.getVoteTime());
        System.out.println("══════════════════════════════════════");
    }

    // ────────────────────────────────────────────────
    //           SAFE INPUT METHODS
    // ────────────────────────────────────────────────

    private static int getIntInput(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private static long getLongInput(Scanner sc) {
        while (true) {
            try {
                return Long.parseLong(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}