package lowered.com.fasterxml.jackson.databind.deser.std;

/** com.fasterxml.jackson.databind.deser.std.NullifyingDeserializer */
public final class NullifyingDeserializer {
    /** Lcom/fasterxml/jackson/databind/deser/std/NullifyingDeserializer; */
    public static Object instance;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.std.NullifyingDeserializer.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.NullifyingDeserializer) o0).$init();
        api.com.fasterxml.jackson.databind.deser.std.NullifyingDeserializer.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.class;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init$2(o0);
        return;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    iA2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(arg2);
                    if (iA2 == 0) { block = 5; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (arg2 == null) { block = 6; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (arg2 != o0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    block = 1; continue;
                case 5:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 4; continue; }
                case 2:
                    i1 = 5;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromAny(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** supportsUpdate(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Ljava/lang/Boolean; */
    public static Object supportsUpdate(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.Boolean.FALSE;
        return arg1;
    }
}
