package lowered.com.fasterxml.jackson.databind.node;

/** com.fasterxml.jackson.databind.node.ValueNode */
public abstract class ValueNode {
    public static final long serialVersionUID = 1L;

    /** asToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public abstract Object asToken();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.BaseJsonNode) self).$init();
        return;
    }

    /** _at(Lcom/fasterxml/jackson/core/JsonPointer;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object _at(Object self, Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.node.MissingNode.getInstance();
        return arg1;
    }

    /** deepCopy()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object deepCopy(Object self) throws Throwable {
        return self;
    }

    /** findParent(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object findParent(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ValueNode) self).findParent(arg1);
        return arg1;
    }

    /** findParent(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object findParent$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** findParents(Ljava/lang/String;Ljava/util/List;)Ljava/util/List; */
    public static Object findParents(Object self, Object arg1, Object arg2) throws Throwable {
        return arg2;
    }

    /** findValue(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object findValue(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** findValues(Ljava/lang/String;Ljava/util/List;)Ljava/util/List; */
    public static Object findValues(Object self, Object arg1, Object arg2) throws Throwable {
        return arg2;
    }

    /** findValuesAsText(Ljava/lang/String;Ljava/util/List;)Ljava/util/List; */
    public static Object findValuesAsText(Object self, Object arg1, Object arg2) throws Throwable {
        return arg2;
    }

    /** get(I)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ValueNode) self).get(arg1);
        return oA1;
    }

    /** get(Ljava/lang/String;)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object get$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ValueNode) self).get(arg1);
        return arg1;
    }

    /** get(I)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object get$3(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return oA1;
    }

    /** get(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object get$4(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** has(I)Z */
    public static int has(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** has(Ljava/lang/String;)Z */
    public static int has$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** hasNonNull(I)Z */
    public static int hasNonNull(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** hasNonNull(Ljava/lang/String;)Z */
    public static int hasNonNull$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** path(I)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object path(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ValueNode) self).path(arg1);
        return oA1;
    }

    /** path(Ljava/lang/String;)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object path$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ValueNode) self).path(arg1);
        return arg1;
    }

    /** path(I)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object path$3(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.com.fasterxml.jackson.databind.node.MissingNode.getInstance();
        return oA1;
    }

    /** path(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object path$4(Object self, Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.node.MissingNode.getInstance();
        return arg1;
    }

    /** serializeWithType(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ValueNode) self).asToken();
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg3).typeId(self, o0);
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg3).writeTypePrefix(arg1, o0);
        ((api.com.fasterxml.jackson.databind.node.BaseJsonNode) self).serialize(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg3).writeTypeSuffix(arg1, o0);
        return;
    }
}
