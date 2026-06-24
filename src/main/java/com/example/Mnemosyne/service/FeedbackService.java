package com.example.Mnemosyne.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.Mnemosyne.dto.request.FeedbackRequest;
import com.example.Mnemosyne.model.entity.Feedback;
import com.example.Mnemosyne.repository.FeedbackRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class FeedbackService {

    private FeedbackRepository feedbackRepository;

    public FeedbackService(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }
    

    public Feedback saveFeedback(FeedbackRequest feedbackRequest) {
        Feedback feedback = new Feedback();

        feedback.setFeedbackType(feedbackRequest.getFeedbackType());
        feedback.setCreatedAt(LocalDateTime.now());

        return feedbackRepository.save(feedback);
    }
}
