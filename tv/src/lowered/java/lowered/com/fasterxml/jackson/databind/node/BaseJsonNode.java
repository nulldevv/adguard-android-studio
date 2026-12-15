package lowered.com.fasterxml.jackson.databind.node;

/** BaseJsonNode.java (com.fasterxml.jackson.databind.node.BaseJsonNode) */
public abstract class BaseJsonNode {
    public static final long serialVersionUID = 1L;

    /** asToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public abstract Object asToken();

    /** hashCode()I */
    public abstract int $hashCode();

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public abstract void serialize(Object arg1, Object arg2);

    /** serializeWithType(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public abstract void serializeWithType(Object arg1, Object arg2, Object arg3);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonNode) self).$init();
        return;
    }

    /** findPath(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object findPath(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) self).findValue(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.node.MissingNode.getInstance();
                case 2:
                    return arg1;
            }
        }
    }

    /** numberType()Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object numberType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** required(I)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object required(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = ((api.java.lang.Object) self).$getClass();
        oA1 = ((api.java.lang.Class) oA1).getSimpleName();
        oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
        o0 = "Node of type `%s` has no indexed values";
        oA1 = ((api.com.fasterxml.jackson.databind.JsonNode) self)._reportRequiredViolation(o0, oA1);
        oA1 = bridge.Runtime.cast(oA1, api.com.fasterxml.jackson.databind.JsonNode.class);
        return oA1;
    }

    /** required(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object required$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.java.lang.Object) self).$getClass();
        arg1 = ((api.java.lang.Class) arg1).getSimpleName();
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        o0 = "Node of type `%s` has no fields";
        arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) self)._reportRequiredViolation(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
        return arg1;
    }

    /** toPrettyString()Ljava/lang/String; */
    public static Object toPrettyString(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.InternalNodeMapper.nodeToPrettyString(self);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.InternalNodeMapper.nodeToString(self);
        return o0;
    }

    /** traverse()Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object traverse(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.TreeTraversingParser.$allocate();
        ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) o0).$init(self);
        return o0;
    }

    /** traverse(Lcom/fasterxml/jackson/core/ObjectCodec;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object traverse$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.TreeTraversingParser.$allocate();
        ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) o0).$init(self, arg1);
        return o0;
    }

    /** writeReplace()Ljava/lang/Object; */
    public static Object writeReplace(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.NodeSerialization.from(self);
        return o0;
    }
}
