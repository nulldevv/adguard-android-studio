package lowered.com.fasterxml.jackson.databind.node;

/** ObjectNode.java (com.fasterxml.jackson.databind.node.ObjectNode) */
public final class ObjectNode {
    public static final long serialVersionUID = 1L;
    /** Ljava/util/Map; */
    public Object _children;

    /** <init>(Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).$init(arg1);
        arg1 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) arg1).$init();
        ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;Ljava/util/Map;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children = arg2;
        return;
    }

    /** _at(Lcom/fasterxml/jackson/core/JsonPointer;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object _at(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonPointer) arg1).getMatchingProperty();
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self).get(arg1);
        return arg1;
    }

    /** _childrenEqual(Lcom/fasterxml/jackson/databind/node/ObjectNode;)Z */
    public static int _childrenEqual(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg1)._children;
        iA1 = ((api.java.util.Map) o0).$equals(arg1);
        return iA1;
    }

    /** _put(Ljava/lang/String;Lcom/fasterxml/jackson/databind/JsonNode;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object _put(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        ((api.java.util.Map) o0).put(arg1, arg2);
        return self;
    }

    /** asToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object asToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
        return o0;
    }

    /** deepCopy()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object deepCopy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self).deepCopy();
        return o0;
    }

    /** deepCopy()Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object deepCopy$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.node.ObjectNode.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self)._nodeFactory;
                    ((api.com.fasterxml.jackson.databind.node.ObjectNode) o0).$init(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) o0)._children;
                    o4 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.JsonNode.class);
                    o2 = ((api.com.fasterxml.jackson.databind.JsonNode) o2).deepCopy();
                    ((api.java.util.Map) o3).put(o4, o2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** elements()Ljava/util/Iterator; */
    public static Object elements(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        o0 = ((api.java.util.Map) o0).values();
        o0 = ((api.java.util.Collection) o0).iterator();
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i1 = (arg1 instanceof api.com.fasterxml.jackson.databind.node.ObjectNode ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.ObjectNode.class);
                    iA1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._childrenEqual(arg1);
                    return iA1;
                case 6:
                    return i0;
            }
        }
    }

    /** equals(Ljava/util/Comparator;Lcom/fasterxml/jackson/databind/JsonNode;)Z */
    public static int $equals$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.com.fasterxml.jackson.databind.node.ObjectNode ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.node.ObjectNode.class);
                    o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg2)._children;
                    i2 = ((api.java.util.Map) o0).size();
                    i3 = ((api.java.util.Map) arg2).size();
                    if (i3 == i2) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = ((api.java.util.Map) arg2).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.JsonNode.class);
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.JsonNode.class);
                    i2 = ((api.com.fasterxml.jackson.databind.JsonNode) o2).$equals(arg1, o3);
                    if (i2 != 0) { block = 5; continue; }
                case 8:
                    return i1;
                case 9:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** fieldNames()Ljava/util/Iterator; */
    public static Object fieldNames(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        o0 = ((api.java.util.Map) o0).keySet();
        o0 = ((api.java.util.Set) o0).iterator();
        return o0;
    }

    /** fields()Ljava/util/Iterator; */
    public static Object fields(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        o0 = ((api.java.util.Map) o0).entrySet();
        o0 = ((api.java.util.Set) o0).iterator();
        return o0;
    }

    /** findParent(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object findParent(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self).findParent(arg1);
        return arg1;
    }

    /** findParent(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object findParent$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    i2 = ((api.java.lang.String) arg1).$equals(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    o1 = ((api.com.fasterxml.jackson.databind.JsonNode) o1).findParent(arg1);
                    if (o1 == null) { block = 1; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.node.ObjectNode.class);
                    return o1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findParents(Ljava/lang/String;Ljava/util/List;)Ljava/util/List; */
    public static Object findParents(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    i2 = ((api.java.lang.String) arg1).$equals(o2);
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                case 5:
                    ((api.java.util.List) arg2).add(self);
                    block = 1; continue;
                case 6:
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonNode) o1).findParents(arg1, arg2);
                    block = 1; continue;
                case 7:
                    return arg2;
            }
        }
    }

    /** findValue(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object findValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    i2 = ((api.java.lang.String) arg1).$equals(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.util.Map$Entry) o1).getValue();
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    return arg1;
                case 4:
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    o1 = ((api.com.fasterxml.jackson.databind.JsonNode) o1).findValue(arg1);
                    if (o1 == null) { block = 1; continue; }
                case 5:
                    return o1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findValues(Ljava/lang/String;Ljava/util/List;)Ljava/util/List; */
    public static Object findValues(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    i2 = ((api.java.lang.String) arg1).$equals(o2);
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                case 5:
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.java.util.List) arg2).add(o1);
                    block = 1; continue;
                case 6:
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonNode) o1).findValues(arg1, arg2);
                    block = 1; continue;
                case 7:
                    return arg2;
            }
        }
    }

    /** findValuesAsText(Ljava/lang/String;Ljava/util/List;)Ljava/util/List; */
    public static Object findValuesAsText(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    i2 = ((api.java.lang.String) arg1).$equals(o2);
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                case 5:
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    o1 = ((api.com.fasterxml.jackson.databind.JsonNode) o1).asText();
                    ((api.java.util.List) arg2).add(o1);
                    block = 1; continue;
                case 6:
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonNode) o1).findValuesAsText(arg1, arg2);
                    block = 1; continue;
                case 7:
                    return arg2;
            }
        }
    }

    /** get(I)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self).get(arg1);
        return oA1;
    }

    /** get(Ljava/lang/String;)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object get$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self).get(arg1);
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
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
        return arg1;
    }

    /** getNodeType()Lcom/fasterxml/jackson/databind/node/JsonNodeType; */
    public static Object getNodeType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.JsonNodeType.OBJECT;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        i0 = ((api.java.util.Map) o0).$hashCode();
        return i0;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        i0 = ((api.java.util.Map) o0).isEmpty();
        return i0;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;)Z */
    public static int isEmpty$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        iA1 = ((api.java.util.Map) arg1).isEmpty();
        return iA1;
    }

    /** isObject()Z */
    public static int isObject(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** path(I)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object path(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self).path(arg1);
        return oA1;
    }

    /** path(Ljava/lang/String;)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object path$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self).path(arg1);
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
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.node.MissingNode.getInstance();
                    return arg1;
            }
        }
    }

    /** put(Ljava/lang/String;Lcom/fasterxml/jackson/databind/JsonNode;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object put(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    arg1 = ((api.java.util.Map) o0).put(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    return arg1;
            }
        }
    }

    /** put(Ljava/lang/String;D)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object put$2(Object self, Object arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object oA2 = null;
        oA2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(Double.longBitsToDouble(bits2));
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, oA2);
        return arg1;
    }

    /** put(Ljava/lang/String;F)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object put$3(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA2 = null;
        oA2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(Float.intBitsToFloat(bits2));
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, oA2);
        return arg1;
    }

    /** put(Ljava/lang/String;I)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object put$4(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        oA2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, oA2);
        return arg1;
    }

    /** put(Ljava/lang/String;J)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object put$5(Object self, Object arg1, long arg2) throws Throwable {
        Object oA2 = null;
        oA2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, oA2);
        return arg1;
    }

    /** put(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object put$6(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                    block = 3; continue;
                case 2:
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).booleanNode(iA2);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** put(Ljava/lang/String;Ljava/lang/Double;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object put$7(Object self, Object arg1, Object arg2) throws Throwable {
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                    block = 3; continue;
                case 2:
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg2).doubleValue());
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(Double.longBitsToDouble(l0));
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** put(Ljava/lang/String;Ljava/lang/Float;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object put$8(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                    block = 3; continue;
                case 2:
                    iA2 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(Float.intBitsToFloat(iA2));
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** put(Ljava/lang/String;Ljava/lang/Integer;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object put$9(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                    block = 3; continue;
                case 2:
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(iA2);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** put(Ljava/lang/String;Ljava/lang/Long;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object put$10(Object self, Object arg1, Object arg2) throws Throwable {
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                    block = 3; continue;
                case 2:
                    l0 = ((api.java.lang.Long) arg2).longValue();
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(l0);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** put(Ljava/lang/String;Ljava/lang/Short;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object put$11(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                    block = 3; continue;
                case 2:
                    iA2 = ((api.java.lang.Short) arg2).shortValue();
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode$3(iA2);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** put(Ljava/lang/String;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object put$12(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).textNode(arg2);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** put(Ljava/lang/String;Ljava/math/BigDecimal;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object put$13(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode(arg2);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** put(Ljava/lang/String;Ljava/math/BigInteger;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object put$14(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode$2(arg2);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** put(Ljava/lang/String;S)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object put$15(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        oA2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).numberNode$3(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, oA2);
        return arg1;
    }

    /** put(Ljava/lang/String;Z)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object put$16(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        oA2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).booleanNode(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, oA2);
        return arg1;
    }

    /** put(Ljava/lang/String;[B)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object put$17(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).binaryNode(arg2);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** putAll(Lcom/fasterxml/jackson/databind/node/ObjectNode;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object putAll(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self).setAll(arg1);
        return arg1;
    }

    /** putAll(Ljava/util/Map;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object putAll$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self).setAll$2(arg1);
        return arg1;
    }

    /** putArray(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object putArray(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).arrayNode();
        ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, o0);
        return o0;
    }

    /** putNull(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object putNull(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        o1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
        ((api.java.util.Map) o0).put(arg1, o1);
        return self;
    }

    /** putObject(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object putObject(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).objectNode();
        ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, o0);
        return o0;
    }

    /** putPOJO(Ljava/lang/String;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object putPOJO(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).pojoNode(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, arg2);
        return arg1;
    }

    /** putRawValue(Ljava/lang/String;Lcom/fasterxml/jackson/databind/util/RawValue;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object putRawValue(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).rawValueNode(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._put(arg1, arg2);
        return arg1;
    }

    /** remove(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object remove(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        arg1 = ((api.java.util.Map) o0).remove(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
        return arg1;
    }

    /** remove(Ljava/util/Collection;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object remove$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        o0 = ((api.java.util.Map) o0).keySet();
        ((api.java.util.Set) o0).removeAll(arg1);
        return self;
    }

    /** removeAll()Lcom/fasterxml/jackson/databind/node/ContainerNode; */
    public static Object removeAll(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self).removeAll();
        return o0;
    }

    /** removeAll()Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object removeAll$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        ((api.java.util.Map) o0).clear();
        return self;
    }

    /** replace(Ljava/lang/String;Lcom/fasterxml/jackson/databind/JsonNode;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object replace(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    arg1 = ((api.java.util.Map) o0).put(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    return arg1;
            }
        }
    }

    /** required(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object required(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonNode.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "No value for property \'%s\' of `ObjectNode`";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) self)._reportRequiredViolation(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    return arg1;
            }
        }
    }

    /** retain(Ljava/util/Collection;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object retain(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        o0 = ((api.java.util.Map) o0).keySet();
        ((api.java.util.Set) o0).retainAll(arg1);
        return self;
    }

    /** retain([Ljava/lang/String;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object retain$2(Object self, Object arg1) throws Throwable {
        arg1 = api.java.util.Arrays.asList(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self).retain(arg1);
        return arg1;
    }

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_EMPTY_JSON_ARRAYS;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).isEnabled(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeStartObject(self);
                    o1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getValue();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.node.BaseJsonNode.class);
                    if (i0 == 0) { block = 10; continue; }
                case 7:
                    i4 = ((api.com.fasterxml.jackson.databind.JsonNode) o3).isArray();
                    if (i4 == 0) { block = 10; continue; }
                case 8:
                    i4 = ((api.com.fasterxml.jackson.databind.JsonSerializable$Base) o3).isEmpty(arg2);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    block = 5; continue;
                case 10:
                    o2 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeFieldName(o2);
                    ((api.com.fasterxml.jackson.databind.node.BaseJsonNode) o3).serialize(arg1, arg2);
                    block = 5; continue;
                case 11:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeEndObject();
                    return;
            }
        }
    }

    /** serializeWithType(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_EMPTY_JSON_ARRAYS;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).isEnabled(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg3).typeId(self, o1);
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg3).writeTypePrefix(arg1, o1);
                    o2 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getValue();
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.node.BaseJsonNode.class);
                    if (i0 == 0) { block = 10; continue; }
                case 7:
                    i5 = ((api.com.fasterxml.jackson.databind.JsonNode) o4).isArray();
                    if (i5 == 0) { block = 10; continue; }
                case 8:
                    i5 = ((api.com.fasterxml.jackson.databind.JsonSerializable$Base) o4).isEmpty(arg2);
                    if (i5 == 0) { block = 10; continue; }
                case 9:
                    block = 5; continue;
                case 10:
                    o3 = ((api.java.util.Map$Entry) o3).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeFieldName(o3);
                    ((api.com.fasterxml.jackson.databind.node.BaseJsonNode) o4).serialize(arg1, arg2);
                    block = 5; continue;
                case 11:
                    ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg3).writeTypeSuffix(arg1, o1);
                    return;
            }
        }
    }

    /** set(Ljava/lang/String;Lcom/fasterxml/jackson/databind/JsonNode;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object set(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    return self;
            }
        }
    }

    /** setAll(Lcom/fasterxml/jackson/databind/node/ObjectNode;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object setAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg1)._children;
        ((api.java.util.Map) o0).putAll(arg1);
        return self;
    }

    /** setAll(Ljava/util/Map;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object setAll$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getValue();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).nullNode();
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    o0 = ((api.java.util.Map$Entry) o0).getKey();
                    ((api.java.util.Map) o2).put(o0, o1);
                    block = 1; continue;
                case 5:
                    return self;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        i0 = ((api.java.util.Map) o0).size();
        return i0;
    }

    /** with(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object with(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self).with(arg1);
        return arg1;
    }

    /** with(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object with$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonNode.class);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.node.ObjectNode ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.node.ObjectNode.class);
                    return o0;
                case 3:
                    o1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Property \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "\' has value that is not of type ObjectNode (but ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.Object) o0).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ")";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.UnsupportedOperationException) o1).$init(arg1);
                    throw (Throwable) o1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).objectNode();
                    o1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    ((api.java.util.Map) o1).put(arg1, o0);
                    return o0;
            }
        }
    }

    /** withArray(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object withArray(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self).withArray(arg1);
        return arg1;
    }

    /** withArray(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object withArray$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonNode.class);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.node.ArrayNode ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.node.ArrayNode.class);
                    return o0;
                case 3:
                    o1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Property \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "\' has value that is not of type ArrayNode (but ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.Object) o0).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ")";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.UnsupportedOperationException) o1).$init(arg1);
                    throw (Throwable) o1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.node.ContainerNode) self).arrayNode();
                    o1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
                    ((api.java.util.Map) o1).put(arg1, o0);
                    return o0;
            }
        }
    }

    /** without(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object without(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        ((api.java.util.Map) o0).remove(arg1);
        return self;
    }

    /** without(Ljava/util/Collection;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object without$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) self)._children;
        o0 = ((api.java.util.Map) o0).keySet();
        ((api.java.util.Set) o0).removeAll(arg1);
        return self;
    }
}
