package lowered.com.fasterxml.jackson.annotation;

/** com.fasterxml.jackson.annotation.JsonInclude */
public abstract class JsonInclude {

    /** content()Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public abstract Object content();

    /** contentFilter()Ljava/lang/Class; */
    public abstract Object contentFilter();

    /** value()Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public abstract Object value();

    /** valueFilter()Ljava/lang/Class; */
    public abstract Object valueFilter();
}
