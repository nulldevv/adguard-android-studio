package lowered.com.fasterxml.jackson.databind.node;

/** com.fasterxml.jackson.databind.node.MissingNode */
public final class MissingNode {
    /** Lcom/fasterxml/jackson/databind/node/MissingNode; */
    public static Object instance;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.MissingNode.$allocate();
        ((api.com.fasterxml.jackson.databind.node.MissingNode) o0).$init();
        api.com.fasterxml.jackson.databind.node.MissingNode.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.ValueNode) self).$init();
        return;
    }

    /** getInstance()Lcom/fasterxml/jackson/databind/node/MissingNode; */
    public static Object getInstance() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.MissingNode.instance;
        return o0;
    }

    /** asText()Ljava/lang/String; */
    public static Object asText(Object self) throws Throwable {
        Object o0 = null;
        o0 = "";
        return o0;
    }

    /** asText(Ljava/lang/String;)Ljava/lang/String; */
    public static Object asText$2(Object self, Object arg1) throws Throwable {
        return arg1;
    }

    /** asToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object asToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
        return o0;
    }

    /** deepCopy()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object deepCopy(Object self) throws Throwable {
        return self;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** getNodeType()Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object getNodeType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.JsonNodeType.MISSING;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.databind.node.JsonNodeType.MISSING;
        i0 = ((api.java.lang.Enum) o0).ordinal();
        return i0;
    }

    /** isMissingNode()Z */
    public static int isMissingNode(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.MissingNode.instance;
        return o0;
    }

    /** require()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object require(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.Object[i0];
        o1 = "require() called on `MissingNode`";
        o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self)._reportRequiredViolation(o1, o0);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonNode.class);
        return o0;
    }

    /** requireNonNull()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object requireNonNull(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.Object[i0];
        o1 = "requireNonNull() called on `MissingNode`";
        o0 = ((api.com.fasterxml.jackson.databind.JsonNode) self)._reportRequiredViolation(o1, o0);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonNode.class);
        return o0;
    }

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNull();
        return;
    }

    /** serializeWithType(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNull();
        return;
    }

    /** toPrettyString()Ljava/lang/String; */
    public static Object toPrettyString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "";
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "";
        return o0;
    }
}
