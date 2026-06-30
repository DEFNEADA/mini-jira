package org.microservice.userservice.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.microservice.userservice.Client.TaskClient;
import org.microservice.userservice.Model.User;
import org.microservice.userservice.Model.Vote;
import org.microservice.userservice.Repository.UserRepository;
import org.microservice.userservice.Repository.VotesRepo;
import org.microservice.userservice.notFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.comparator.Comparators;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VoteService {

    private final VotesRepo voteRepository;
    private final UserRepository userRepository;
    private final TaskClient taskClient;

    private static final long LIMIT = 4;

    @Transactional
    public void vote(Integer voterId, Integer votedUserId) {

        if (voterId.equals(votedUserId)) {
            throw new IllegalArgumentException("Kendine oy veremezsin.");
        }

        User voter = userRepository.findById(voterId)
                .orElseThrow(() -> new notFoundException("Sen yoksun."));
        User votedUser = userRepository.findById(votedUserId)
                .orElseThrow(() -> new notFoundException("Böyle bir aday bulunamadı."));


        if (voteRepository.existsByVoter_IdAndVotedUser_Id(voterId, votedUserId)) {
            throw new IllegalStateException("Bu kişiye zaten oy verdin.");
        }


        Vote vote = new Vote();
        vote.setVoter(voter);
        vote.setVotedUser(votedUser);
        vote.setCreatedAt(LocalDateTime.now());

        voteRepository.save(vote);

        long count = voteRepository.countByVotedUser_Id(votedUserId);

        if (count > LIMIT) {
            deleteUserCompletely(votedUser);
        }
    }

    private void deleteUserCompletely(User user) {
        Integer userId = user.getId();

        taskClient.removeUserFromTasks(userId);

        voteRepository.deleteByVotedUser_Id(userId);
        voteRepository.deleteByVoter_Id(userId);

        userRepository.delete(user);
    }

    public Map<String,Long> getAllVotes() {
        return voteRepository.findAll().stream().collect(Collectors.groupingBy(
                v -> v.getVotedUser().getName(),
                Collectors.counting()))
    ;}

    public Integer getUserVoteCount(Integer votedUserId){
         return voteRepository.findByVotedUser_Id(votedUserId).size();
    }
}

