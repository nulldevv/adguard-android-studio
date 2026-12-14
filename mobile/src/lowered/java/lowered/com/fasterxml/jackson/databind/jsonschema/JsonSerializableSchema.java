package lowered.com.fasterxml.jackson.databind.jsonschema;

/** com.fasterxml.jackson.databind.jsonschema.JsonSerializableSchema */
public abstract class JsonSerializableSchema {
    public static final String NO_VALUE = "##irrelevant";

    /** id()Ljava/lang/String; */
    public abstract String id();

    /** schemaItemDefinition()Ljava/lang/String; */
    public abstract String schemaItemDefinition();

    /** schemaObjectPropertiesDefinition()Ljava/lang/String; */
    public abstract String schemaObjectPropertiesDefinition();

    /** schemaType()Ljava/lang/String; */
    public abstract String schemaType();
}
