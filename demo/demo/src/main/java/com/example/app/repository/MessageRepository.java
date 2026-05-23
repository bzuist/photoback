package com.example.app.repository;

import com.example.app.entity.Message;
import com.example.app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    // диалог между двумя пользователями
    List<Message> findBySenderAndReceiverOrSenderAndReceiverOrderByCreatedAtAsc(
            User sender1, User receiver1,
            User sender2, User receiver2
    );

    // все сообщения пользователя
    List<Message> findBySenderOrReceiverOrderByCreatedAtDesc(User sender, User receiver);
}