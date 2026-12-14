package lowered.com.fasterxml.jackson.databind.annotation;

/** com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder */
public abstract class JsonPOJOBuilder {
    public static final String DEFAULT_BUILD_METHOD = "build";
    public static final String DEFAULT_WITH_PREFIX = "with";

    /** buildMethodName()Ljava/lang/String; */
    public abstract String buildMethodName();

    /** withPrefix()Ljava/lang/String; */
    public abstract String withPrefix();
}
