import java.util.*;

public class Mail {

      private String sender;
      private String receiver;
      private String subject;
      private String content;
      private List<String> tags;
      private boolean spam;

    public Mail(String sender, String receiver, String subject, String content) {
        this.sender = sender;
        this.receiver = receiver;
        this.subject = subject;
        this.content = content;
        this.tags = new ArrayList<>();
        this.spam = false;
    }

    public void addTag(String tag){
        if(!tags.contains(tag)){
            tags.add(tag);
        }
    }

    public String getSender() {
        return sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public String getSubject() {
        return subject;
    }

    public String getContent() {
        return content;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isSpam() {
        return spam;
    }

    public void setSpam(boolean spam) {
        this.spam = spam;
    }

    @Override
    public String toString() {
        return "Mail{" +
                "sender='" + sender + '\'' +
                ", receiver='" + receiver + '\'' +
                ", subject='" + subject + '\'' +
                ", content='" + content + '\'' +
                ", tags=" + tags +
                ", spam=" + spam +
                '}';
    }
}