package lowered.com.fasterxml.jackson.annotation;

/** com.fasterxml.jackson.annotation.JsonIgnoreProperties */
public abstract class JsonIgnoreProperties {

    /** allowGetters()Z */
    public abstract boolean allowGetters();

    /** allowSetters()Z */
    public abstract boolean allowSetters();

    /** ignoreUnknown()Z */
    public abstract boolean ignoreUnknown();

    /** value()[Ljava/lang/String; */
    public abstract String[] value();
}
