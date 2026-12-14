package lowered.com.fasterxml.jackson.databind.node;

/** com.fasterxml.jackson.databind.node.NodeCursor */
public abstract class NodeCursor {
    public String _currentName;
    /** Ljava/lang/Object; */
    public Object _currentValue;
    /** Lcom/fasterxml/jackson/databind/node/NodeCursor; */
    public Object _parent;

    /** currentNode()Lcom/fasterxml/jackson/databind/JsonNode; */
    public abstract Object currentNode();

    /** nextToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public abstract Object nextToken();

    /** startArray()Lcom/fasterxml/jackson/databind/node/NodeCursor; */
    public abstract Object startArray();

    /** startObject()Lcom/fasterxml/jackson/databind/node/NodeCursor; */
    public abstract Object startObject();

    /** <init>(ILcom/fasterxml/jackson/databind/node/NodeCursor;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self).$init();
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type = arg1;
        arg1 = -1;
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = arg1;
        ((api.com.fasterxml.jackson.databind.node.NodeCursor) self)._parent = arg2;
        return;
    }

    /** getCurrentName()Ljava/lang/String; */
    public static Object getCurrentName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) self)._currentName;
        return o0;
    }

    /** getCurrentValue()Ljava/lang/Object; */
    public static Object getCurrentValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) self)._currentValue;
        return o0;
    }

    /** getParent()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public static Object getParent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) self).getParent();
        return o0;
    }

    /** getParent()Lcom/fasterxml/jackson/databind/node/NodeCursor; */
    public static Object getParent$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) self)._parent;
        return o0;
    }

    /** iterateChildren()Lcom/fasterxml/jackson/databind/node/NodeCursor; */
    public static Object iterateChildren(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.node.NodeCursor) self).currentNode();
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.databind.JsonNode) o0).isArray();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor.$allocate();
                    ((api.com.fasterxml.jackson.databind.node.NodeCursor$ArrayCursor) o1).$init(o0, self);
                    return o1;
                case 3:
                    i1 = ((api.com.fasterxml.jackson.databind.JsonNode) o0).isObject();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor.$allocate();
                    ((api.com.fasterxml.jackson.databind.node.NodeCursor$ObjectCursor) o1).$init(o0, self);
                    return o1;
                case 5:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Current node of type ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    o0 = ((api.java.lang.Class) o0).getName();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
                case 6:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "No current node";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** overrideCurrentName(Ljava/lang/String;)V */
    public static void overrideCurrentName(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.NodeCursor) self)._currentName = arg1;
        return;
    }

    /** setCurrentValue(Ljava/lang/Object;)V */
    public static void setCurrentValue(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.node.NodeCursor) self)._currentValue = arg1;
        return;
    }
}
