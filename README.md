# Online Voting System (Console Application)

A simple yet complete **console-based Online Voting System** built in **Java** using **Hibernate ORM** and **MySQL** database.  
This project demonstrates core voting functionalities like voter registration, candidate management, one-time voting, and result viewing.

---

## Features

- Register new voters (with age validation ≥ 18)
- Add / Delete candidates
- Cast vote (one voter = one vote only)
- Update voter details
- View specific vote details by Vote ID
- View who I voted for (My Vote)
- Clean console UI with proper messages & formatting
- Persistent data storage using MySQL + Hibernate
- Safe input handling (prevents crashes from wrong input)

**Planned / Future Enhancements**:
- User login with password
- View all candidates list
- Live election results / leaderboard
- Admin role & authentication
- Password hashing
- Web interface (Spring Boot + Thymeleaf / React)

---

## Tech Stack

- **Language**: Java (JDK 8+)
- **Framework / ORM**: Hibernate 5.6
- **Database**: MySQL
- **Build Tool**: Maven
- **IDE used for development**: Eclipse
- **Database connection**: Hibernate built-in connection pool

---

## Project Structure

```onlineVotingSystem/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/onlineVoting/
│   │   │       ├── App.java                  # Main menu & application flow
│   │   │       ├── model/
│   │   │       │   ├── Voter.java
│   │   │       │   ├── Candidate.java
│   │   │       │   └── Vote.java
│   │   │       ├── service/
│   │   │       │   ├── VoterService.java
│   │   │       │   ├── CandidateService.java
│   │   │       │   └── VoteService.java
│   │   │       └── config/
│   │   │           └── HibernateUtil.java
│   │   └── resources/
│   │       └── hibernate.cfg.xml
├── pom.xml
└── README.md
```
