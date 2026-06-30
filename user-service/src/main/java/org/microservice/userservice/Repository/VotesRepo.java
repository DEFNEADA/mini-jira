package org.microservice.userservice.Repository;

import org.microservice.userservice.Model.Vote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VotesRepo extends JpaRepository<Vote, Integer> {

        boolean existsByVoter_IdAndVotedUser_Id(Integer voterId, Integer votedUserId);
        long countByVotedUser_Id(Integer votedUserId);
        void deleteByVotedUser_Id(Integer userId);
        void deleteByVoter_Id(Integer userId);

        List<Vote> findByVotedUser_Id(Integer votedUserİd);
}
