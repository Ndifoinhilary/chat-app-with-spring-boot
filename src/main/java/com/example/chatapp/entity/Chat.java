package com.example.chatapp.entity;


import com.example.chatapp.common.BaseAuditingEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@NamedQuery(name = ChatConstants.FIND_CHAT_BY_SENDER_ID, query = "SELECT DISTINCT c FROM Chat c WHERE c.sender.id = :senderId or c.recipient.id = :senderId ORDER BY c.createdDate")
@NamedQuery(name = ChatConstants.FIND_CHAT_BY_SENDER_ID_AND_RECEIVER, query = "SELECT DISTINCT c FROM Chat c WHERE( c.sender.id = :senderId and c.recipient.id = :recipientId ) or (c.sender.id = :recipientId and c.recipient.id = :senderId) ORDER BY c.createdDate")
public class Chat extends BaseAuditingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    @JoinColumn(name = "sender_id")
    private User sender;

    @ManyToOne
    @JoinColumn(name = "recipient_id")
    private User recipient;

    @OneToMany(mappedBy = "chat", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @OrderBy("createdDate DESC ")
    private List<Message> messages;


    @Transient
    public  String getChatName(String senderId){
        if(recipient.getId().equals(senderId)){
            return sender.getFirstName() + " " + sender.getLastName();
        }
        return recipient.getFirstName() + " " + recipient.getLastName();
    }

    @Transient
    public  long getUnreadMessages(final String senderId){
        return messages.stream().filter(
                msg -> msg.getState() == MessageState.SENT
        ).filter(msg -> msg.getReceiverId().equals(senderId))
                .count();
    }

    @Transient
    public String getLastMessage(){
       if(!messages.isEmpty()){
           if (messages.get(0).getType() != MessageType.TEXT) {
               return "Attachment";
           }
           return messages.get(0).getContent();
       }
       return null;
    }

    @Transient
    public LocalDateTime getLastMessageTime(){
        if(!messages.isEmpty()){
            return messages.get(0).getCreatedDate();
        }
        return null;
    }

}
