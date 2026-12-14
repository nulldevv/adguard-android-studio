package lowered.com.fasterxml.jackson.annotation;

/** com.fasterxml.jackson.annotation.JsonTypeInfo */
public abstract class JsonTypeInfo {

    /** defaultImpl()Ljava/lang/Class; */
    public abstract Object defaultImpl();

    /** include()Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As; */
    public abstract Object include();

    /** property()Ljava/lang/String; */
    public abstract String property();

    /** use()Lcom/fasterxml/jackson/annotation/JsonTypeInfo$Id; */
    public abstract Object use();

    /** visible()Z */
    public abstract boolean visible();
}
