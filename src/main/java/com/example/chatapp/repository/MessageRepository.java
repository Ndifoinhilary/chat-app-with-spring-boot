package com.example.chatapp.repository;

import com.example.chatapp.entity.Message;
import com.example.chatapp.entity.MessageConstants;
import com.example.chatapp.entity.MessageState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    @Query(name = MessageConstants.FIND_ALL_MESSAGES_BY_CHAT_ID)
    List<Message> findAllMessagesByChatId(@Param("chatId") String chatId);

    @Query(name = MessageConstants.SET_MESSAGES_TO_SEEN_BY_CHAT)
    @Modifying
    void setMessagesToSeenByChatId(@Param("chatId") String chatId, @Param("state") MessageState state);
}
