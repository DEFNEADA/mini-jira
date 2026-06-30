package org.microservice.userservice.Controller;

import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.microservice.userservice.Service.VoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/votes")
@RequiredArgsConstructor
public class VoteController {

        private final VoteService voteService;

        @PostMapping("/{votedUserId}")
        public ResponseEntity<Void> vote(@PathVariable Integer votedUserId,
                                         @RequestHeader("X-User-Id") Integer voterId) {
            voteService.vote(voterId, votedUserId);
            return ResponseEntity.ok().build();
        }

        @GetMapping("/{votedUserId}")
        public ResponseEntity<Integer> getUserVoteCount(@PathVariable Integer votedUserId)
        {
            return ResponseEntity.ok(voteService.getUserVoteCount(votedUserId));
        }

        @GetMapping()
        public Map<String,Long> getVotes(){
            return voteService.getAllVotes();
        }

    }

