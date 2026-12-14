package lowered.com.fasterxml.jackson.databind.node;

/** com.fasterxml.jackson.databind.node.NullNode */
public final class NullNode {
    /** Lcom/fasterxml/jackson/databind/node/NullNode; */
    public static Object instance;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.NullNode.$allocate();
        ((api.com.fasterxml.jackson.databind.node.NullNode) o0).$init();
        api.com.fasterxml.jackson.databind.node.NullNode.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.ValueNode) self).$init();
        return;
    }

    /** getInstance()Lcom/fasterxml/jackson/databind/node/NullNode; */
    public static Object getInstance() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.NullNode.instance;
        return o0;
    }

    /** asText()Ljava/lang/String; */
    public static Object asText(Object self) throws Throwable {
        Object o0 = null;
        o0 = "null";
        return o0;
    }

    /** asText(Ljava/lang/String;)Ljava/lang/String; */
    public static Object asText$2(Object self, Object arg1) throws Throwable {
        return arg1;
    }

    /** asToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object asToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == self) { block = 4; continue; }
                case 1:
                    iA1 = (arg1 instanceof api.com.fasterxml.jackson.databind.node.NullNode ? 1 : 0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** getNodeType()Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object getNodeType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.JsonNodeType.NULL;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.databind.node.JsonNodeType.NULL;
        i0 = ((api.java.lang.Enum) o0).ordinal();
        return i0;
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.NullNode.instance;
        return o0;
    }

    /** requireNonNull()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object requireNonNull(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.Object[i0];
        o1 = "requireNonNull() called on `NullNode`";
        o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self)._reportRequiredViolation(o1, o0);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonNode.class);
        return o0;
    }

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).defaultSerializeNull(arg1);
        return;
    }
}
