package lowered.com.fasterxml.jackson.databind.annotation;

/** JsonDeserialize.java (com.fasterxml.jackson.databind.annotation.JsonDeserialize) */
public abstract class JsonDeserialize {

    /** as()Ljava/lang/Class; */
    public abstract Object as();

    /** builder()Ljava/lang/Class; */
    public abstract Object builder();

    /** contentAs()Ljava/lang/Class; */
    public abstract Object contentAs();

    /** contentConverter()Ljava/lang/Class; */
    public abstract Object contentConverter();

    /** contentUsing()Ljava/lang/Class; */
    public abstract Object contentUsing();

    /** converter()Ljava/lang/Class; */
    public abstract Object converter();

    /** keyAs()Ljava/lang/Class; */
    public abstract Object keyAs();

    /** keyUsing()Ljava/lang/Class; */
    public abstract Object keyUsing();

    /** using()Ljava/lang/Class; */
    public abstract Object using();
}
