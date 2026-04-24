public class Communication {
    private String commId;
    private String commType;
    private String content;
    private String sender;
    private String recipient;
    private String commDate;

    public Communication(String commId, String commType, String content,
                         String sender, String recipient, String commDate) {
        this.commId = commId;
        this.commType = commType;
        this.content = content;
        this.sender = sender;
        this.recipient = recipient;
        this.commDate = commDate;
    }

    public void sendMessage() {
        System.out.println("Message sent from " + sender +
                " to " + recipient + ": " + content);
    }

    @Override
    public String toString() {
        return String.format(
                "%-5s | %-8s | %-10s | %-10s | %-10s | %-20s",
                commId, commType, sender, recipient, commDate, content
        );
    }
}