package lowered.com.fasterxml.jackson.core;

/** com.fasterxml.jackson.core.PrettyPrinter */
public abstract class PrettyPrinter {
    /** Lcom/fasterxml/jackson/core/io/SerializedString; */
    public static Object DEFAULT_ROOT_VALUE_SEPARATOR;
    /** Lcom/fasterxml/jackson/core/util/Separators; */
    public static Object DEFAULT_SEPARATORS;

    /** beforeArrayValues(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public abstract void beforeArrayValues(Object arg1);

    /** beforeObjectEntries(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public abstract void beforeObjectEntries(Object arg1);

    /** writeArrayValueSeparator(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public abstract void writeArrayValueSeparator(Object arg1);

    /** writeEndArray(Lcom/fasterxml/jackson/core/JsonGenerator;I)V */
    public abstract void writeEndArray(Object arg1, int arg2);

    /** writeEndObject(Lcom/fasterxml/jackson/core/JsonGenerator;I)V */
    public abstract void writeEndObject(Object arg1, int arg2);

    /** writeObjectEntrySeparator(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public abstract void writeObjectEntrySeparator(Object arg1);

    /** writeObjectFieldValueSeparator(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public abstract void writeObjectFieldValueSeparator(Object arg1);

    /** writeRootValueSeparator(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public abstract void writeRootValueSeparator(Object arg1);

    /** writeStartArray(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public abstract void writeStartArray(Object arg1);

    /** writeStartObject(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public abstract void writeStartObject(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.core.util.Separators.createDefaultInstance();
        api.com.fasterxml.jackson.core.PrettyPrinter.DEFAULT_SEPARATORS = o0;
        o0 = api.com.fasterxml.jackson.core.io.SerializedString.$allocate();
        o1 = " ";
        ((api.com.fasterxml.jackson.core.io.SerializedString) o0).$init(o1);
        api.com.fasterxml.jackson.core.PrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR = o0;
        return;
    }
}
