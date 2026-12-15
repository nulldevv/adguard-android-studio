package lowered.com.fasterxml.jackson.databind.node;

/** NodeCursor.java (com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor) */
public final class NodeCursor$ArrayCursor {
    /** Ljava/util/Iterator; */
    public Object _contents;
    /** Lcom/fasterxml/jackson/databind/JsonNode; */
    public Object _currentElement;

    /** <init>(Lcom/fasterxml/jackson/databind/JsonNode;Lcom/fasterxml/jackson/databind/node/NodeCursor;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.fasterxml.jackson.databind.node.NodeCursor) self).$init(i0, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.JsonNode) arg1).elements();
        ((api.com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor) self)._contents = arg1;
        return;
    }

    /** currentNode()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object currentNode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor) self)._currentElement;
        return o0;
    }

    /** getParent()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public static Object getParent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) self).$parent$getParent();
        return o0;
    }

    /** nextToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object nextToken(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor) self)._contents;
                    i0 = ((api.java.util.Iterator) o0).hasNext();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor) self)._currentElement = o0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    return o0;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = i0;
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor) self)._contents;
                    o0 = ((api.java.util.Iterator) o0).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonNode.class);
                    ((api.com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor) self)._currentElement = o0;
                    o0 = ((api.com.fasterxml.jackson.core.TreeNode) o0).asToken();
                    return o0;
            }
        }
    }

    /** startArray()Lcom/fasterxml/jackson/databind/node/NodeCursor; */
    public static Object startArray(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor) self)._currentElement;
        ((api.com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor) o0).$init(o1, self);
        return o0;
    }

    /** startObject()Lcom/fasterxml/jackson/databind/node/NodeCursor; */
    public static Object startObject(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor) self)._currentElement;
        ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) o0).$init(o1, self);
        return o0;
    }
}
