package lowered.com.fasterxml.jackson.annotation;

/** com.fasterxml.jackson.annotation.JsonProperty */
public abstract class JsonProperty {
    public static final int INDEX_UNKNOWN = -1;
    public static final String USE_DEFAULT_NAME = "";

    /** access()Lcom/fasterxml/jackson/annotation/JsonProperty$Access; */
    public abstract Object access();

    /** defaultValue()Ljava/lang/String; */
    public abstract String defaultValue();

    /** index()I */
    public abstract int index();

    /** namespace()Ljava/lang/String; */
    public abstract String namespace();

    /** required()Z */
    public abstract boolean required();

    /** value()Ljava/lang/String; */
    public abstract String value();
}
