package lowered.com.fasterxml.jackson.annotation;

/** com.fasterxml.jackson.annotation.JsonFormat */
public abstract class JsonFormat {
    public static final String DEFAULT_LOCALE = "##default";
    public static final String DEFAULT_TIMEZONE = "##default";

    /** lenient()Lcom/fasterxml/jackson/annotation/OptBoolean; */
    public abstract Object lenient();

    /** locale()Ljava/lang/String; */
    public abstract String locale();

    /** pattern()Ljava/lang/String; */
    public abstract String pattern();

    /** shape()Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public abstract Object shape();

    /** timezone()Ljava/lang/String; */
    public abstract String timezone();

    /** with()[Lcom/fasterxml/jackson/annotation/JsonFormat$Feature; */
    public abstract Object[] with();

    /** without()[Lcom/fasterxml/jackson/annotation/JsonFormat$Feature; */
    public abstract Object[] without();
}
