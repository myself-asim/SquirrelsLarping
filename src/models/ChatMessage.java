package models;

public class ChatMessage {

    private int senderId;
    private String senderName;
    private int roomId;
    private String content;
    private String messageType;

    public ChatMessage(int senderId, String senderName, int roomId,
                       String content, String messageType) {
        this.senderId = senderId;
        this.senderName = senderName;
        this.roomId = roomId;
        this.content = content;
        this.messageType = messageType;
    }

    public int getSenderId() {
        return senderId;
    }

    public String getSenderName() {
        return senderName;
    }

    public int getRoomId() {
        return roomId;
    }

    public String getContent() {
        return content;
    }

    public String getMessageType() {
        return messageType;
    }
}
