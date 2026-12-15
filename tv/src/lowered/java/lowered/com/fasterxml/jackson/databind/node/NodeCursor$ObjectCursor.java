package lowered.com.fasterxml.jackson.databind.node;

/** NodeCursor.java (com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) */
public final class NodeCursor$ObjectCursor {
    /** Ljava/util/Iterator; */
    public Object _contents;
    /** Ljava/util/Map$Entry; */
    public Object _current;
    public boolean _needEntry;

    /** <init>(Lcom/fasterxml/jackson/databind/JsonNode;Lcom/fasterxml/jackson/databind/node/NodeCursor;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = 2;
        ((api.com.fasterxml.jackson.databind.node.NodeCursor) self).$init(i0, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.ObjectNode.class);
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg1).fields();
        ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) self)._contents = arg1;
        iA1 = 1;
        ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) self)._needEntry = iA1;
        return;
    }

    /** currentNode()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object currentNode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) self)._current;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonNode.class);
                case 3:
                    return o0;
            }
        }
    }

    /** getParent()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public static Object getParent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) self).$parent$getParent();
        return o0;
    }

    /** nextToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object nextToken(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) self)._needEntry;
                    i1 = 1;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) self)._contents;
                    i0 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.node.NodeCursor) self)._currentName = o2;
                    ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) self)._current = o2;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    return o0;
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index;
                    i0 = i0 + i1;
                    ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) self)._needEntry = i0;
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) self)._contents;
                    o0 = ((api.java.util.Iterator) o0).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) self)._current = o0;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = ((api.java.util.Map$Entry) o0).getKey();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                case 6:
                    ((api.com.fasterxml.jackson.databind.node.NodeCursor) self)._currentName = o2;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    return o0;
                case 7:
                    ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) self)._needEntry = i1;
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) self)._current;
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonNode.class);
                    o0 = ((api.com.fasterxml.jackson.core.TreeNode) o0).asToken();
                    return o0;
            }
        }
    }

    /** startArray()Lcom/fasterxml/jackson/databind/node/NodeCursor; */
    public static Object startArray(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) self).currentNode();
        ((api.com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor) o0).$init(o1, self);
        return o0;
    }

    /** startObject()Lcom/fasterxml/jackson/databind/node/NodeCursor; */
    public static Object startObject(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) self).currentNode();
        ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) o0).$init(o1, self);
        return o0;
    }
}
