package lowered.com.fasterxml.jackson.core.util;

/** com.fasterxml.jackson.core.util.MinimalPrettyPrinter */
public final class MinimalPrettyPrinter {
    public static final long serialVersionUID = 1L;
    public String _rootValueSeparator;
    /** Lcom/fasterxml/jackson/core/util/Separators; */
    public Object _separators;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.PrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) o0).$toString();
        ((api.com.fasterxml.jackson.core.util.MinimalPrettyPrinter) self).$init(o0);
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.core.util.MinimalPrettyPrinter) self)._rootValueSeparator = arg1;
        arg1 = api.com.fasterxml.jackson.core.PrettyPrinter.DEFAULT_SEPARATORS;
        ((api.com.fasterxml.jackson.core.util.MinimalPrettyPrinter) self)._separators = arg1;
        return;
    }

    /** beforeArrayValues(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void beforeArrayValues(Object self, Object arg1) throws Throwable {
        return;
    }

    /** beforeObjectEntries(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void beforeObjectEntries(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setRootValueSeparator(Ljava/lang/String;)V */
    public static void setRootValueSeparator(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.util.MinimalPrettyPrinter) self)._rootValueSeparator = arg1;
        return;
    }

    /** setSeparators(Lcom/fasterxml/jackson/core/util/Separators;)Lcom/fasterxml/jackson/core/util/MinimalPrettyPrinter; */
    public static Object setSeparators(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.util.MinimalPrettyPrinter) self)._separators = arg1;
        return self;
    }

    /** writeArrayValueSeparator(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void writeArrayValueSeparator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.MinimalPrettyPrinter) self)._separators;
        i0 = ((api.com.fasterxml.jackson.core.util.Separators) o0).getArrayValueSeparator();
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(i0);
        return;
    }

    /** writeEndArray(Lcom/fasterxml/jackson/core/JsonGenerator;I)V */
    public static void writeEndArray(Object self, Object arg1, int arg2) throws Throwable {
        arg2 = 93;
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(arg2);
        return;
    }

    /** writeEndObject(Lcom/fasterxml/jackson/core/JsonGenerator;I)V */
    public static void writeEndObject(Object self, Object arg1, int arg2) throws Throwable {
        arg2 = 125;
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(arg2);
        return;
    }

    /** writeObjectEntrySeparator(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void writeObjectEntrySeparator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.MinimalPrettyPrinter) self)._separators;
        i0 = ((api.com.fasterxml.jackson.core.util.Separators) o0).getObjectEntrySeparator();
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(i0);
        return;
    }

    /** writeObjectFieldValueSeparator(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void writeObjectFieldValueSeparator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.MinimalPrettyPrinter) self)._separators;
        i0 = ((api.com.fasterxml.jackson.core.util.Separators) o0).getObjectFieldValueSeparator();
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(i0);
        return;
    }

    /** writeRootValueSeparator(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void writeRootValueSeparator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.MinimalPrettyPrinter) self)._rootValueSeparator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(o0);
                case 2:
                    return;
            }
        }
    }

    /** writeStartArray(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void writeStartArray(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 91;
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(i0);
        return;
    }

    /** writeStartObject(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void writeStartObject(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 123;
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(i0);
        return;
    }
}
