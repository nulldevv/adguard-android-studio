package lowered.com.fasterxml.jackson.databind.node;

/** NodeCursor.java (com.fasterxml.jackson.databind.node.NodeCursor$RootCursor) */
public final class NodeCursor$RootCursor {
    public boolean _done;
    /** Lcom/fasterxml/jackson/databind/JsonNode; */
    public Object _node;

    /** <init>(Lcom/fasterxml/jackson/databind/JsonNode;Lcom/fasterxml/jackson/databind/node/NodeCursor;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.node.NodeCursor) self).$init(i0, arg2);
        ((api.com.fasterxml.jackson.databind.node.NodeCursor$RootCursor) self)._done = i0;
        ((api.com.fasterxml.jackson.databind.node.NodeCursor$RootCursor) self)._node = arg1;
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
                    i0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$RootCursor) self)._done;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$RootCursor) self)._node;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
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
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$RootCursor) self)._done;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index;
                    i1 = 1;
                    i0 = i0 + i1;
                    ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = i0;
                    ((api.com.fasterxml.jackson.databind.node.NodeCursor$RootCursor) self)._done = i1;
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$RootCursor) self)._node;
                    o0 = ((api.com.fasterxml.jackson.core.TreeNode) o0).asToken();
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.node.NodeCursor$RootCursor) self)._node = o0;
                    return o0;
            }
        }
    }

    /** overrideCurrentName(Ljava/lang/String;)V */
    public static void overrideCurrentName(Object self, Object arg1) throws Throwable {
        return;
    }

    /** startArray()Lcom/fasterxml/jackson/databind/node/NodeCursor; */
    public static Object startArray(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$RootCursor) self)._node;
        ((api.com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor) o0).$init(o1, self);
        return o0;
    }

    /** startObject()Lcom/fasterxml/jackson/databind/node/NodeCursor; */
    public static Object startObject(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.node.NodeCursor$RootCursor) self)._node;
        ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) o0).$init(o1, self);
        return o0;
    }
}
