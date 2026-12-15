package lowered.com.fasterxml.jackson.databind.annotation;

/** JsonSerialize.java (com.fasterxml.jackson.databind.annotation.JsonSerialize) */
public abstract class JsonSerialize {

    /** as()Ljava/lang/Class; */
    public abstract Object as();

    /** contentAs()Ljava/lang/Class; */
    public abstract Object contentAs();

    /** contentConverter()Ljava/lang/Class; */
    public abstract Object contentConverter();

    /** contentUsing()Ljava/lang/Class; */
    public abstract Object contentUsing();

    /** converter()Ljava/lang/Class; */
    public abstract Object converter();

    /** include()Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Inclusion; */
    public abstract Object include();

    /** keyAs()Ljava/lang/Class; */
    public abstract Object keyAs();

    /** keyUsing()Ljava/lang/Class; */
    public abstract Object keyUsing();

    /** nullsUsing()Ljava/lang/Class; */
    public abstract Object nullsUsing();

    /** typing()Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Typing; */
    public abstract Object typing();

    /** using()Ljava/lang/Class; */
    public abstract Object using();
}
