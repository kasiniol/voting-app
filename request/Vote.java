package com.voting.votingapp.request;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data //getters + setters
@NoArgsConstructor
public class Vote {
    private Long pollId;
    private int optionIndex;
}
