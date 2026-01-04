package com.example.demo.service;

import com.example.demo.models.Message;

import java.util.List;

public interface IMessageService {
    List<Message> getAllMessages();

    List<Message> getAllReadMessages();

    Message markAsRead(Long id);

    Message getMessageById(Long id);

    long countUnreadMessages();
}