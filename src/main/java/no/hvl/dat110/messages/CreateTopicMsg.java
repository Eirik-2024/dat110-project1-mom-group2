package no.hvl.dat110.messages;

public class CreateTopicMsg extends Message {
	
	// message sent from client to create topic on the broker
    private String topic;

    public CreateTopicMsg(String user, String topic) {
        super(MessageType.CREATETOPIC, user);
        this.topic = topic;
    }
	// TODO: 
	// Implement object variables - a topic is required

	// Complete the constructor, get/set-methods, and toString method
    public String getTopic(){
        return this.topic;
    }
    public void setTopic(String nyTopic){
        this.topic = nyTopic;
    }

    @Override
    public String toString() {
        return  "CreateTopicMsg [type=" + getType() +
                ", user=" + getUser() +
                ", topic=" + topic + "]";
    }
// as described in the project text
}
