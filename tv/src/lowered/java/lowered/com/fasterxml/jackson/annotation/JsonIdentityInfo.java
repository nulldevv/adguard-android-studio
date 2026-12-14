package lowered.com.fasterxml.jackson.annotation;

/** com.fasterxml.jackson.annotation.JsonIdentityInfo */
public abstract class JsonIdentityInfo {

    /** generator()Ljava/lang/Class; */
    public abstract Object generator();

    /** property()Ljava/lang/String; */
    public abstract String property();

    /** resolver()Ljava/lang/Class; */
    public abstract Object resolver();

    /** scope()Ljava/lang/Class; */
    public abstract Object scope();
}
