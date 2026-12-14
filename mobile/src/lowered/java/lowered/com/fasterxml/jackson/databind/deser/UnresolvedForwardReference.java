package lowered.com.fasterxml.jackson.databind.deser;

/** com.fasterxml.jackson.databind.deser.UnresolvedForwardReference */
public final class UnresolvedForwardReference {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/deser/impl/ReadableObjectId; */
    public Object _roid;
    /** Ljava/util/List; */
    public Object _unresolvedIds;

    /** <init>(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonMappingException) self).$init(arg1, arg2);
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) self)._unresolvedIds = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;Lcom/fasterxml/jackson/databind/deser/impl/ReadableObjectId;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonMappingException) self).$init$2(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) self)._roid = arg4;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonMappingException) self).$init(arg1);
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) self)._unresolvedIds = arg1;
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;Lcom/fasterxml/jackson/databind/deser/impl/ReadableObjectId;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonMappingException) self).$init$2(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) self)._roid = arg3;
        return;
    }

    /** addUnresolvedId(Ljava/lang/Object;Ljava/lang/Class;Lcom/fasterxml/jackson/core/JsonLocation;)V */
    public static void addUnresolvedId(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) self)._unresolvedIds;
        o1 = api.com.fasterxml.jackson.databind.deser.UnresolvedId.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.UnresolvedId) o1).$init(arg1, arg2, arg3);
        ((api.java.util.List) o0).add(o1);
        return;
    }

    /** getMessage()Ljava/lang/String; */
    public static Object getMessage(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonMappingException) self).$parent$getMessage();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) self)._unresolvedIds;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init$2(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) self)._unresolvedIds;
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.UnresolvedId.class);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.UnresolvedId) o2).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    block = 3; continue;
                case 6:
                    i0 = 46;
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }

    /** getRoid()Lcom/fasterxml/jackson/databind/deser/impl/ReadableObjectId; */
    public static Object getRoid(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) self)._roid;
        return o0;
    }

    /** getUnresolvedId()Ljava/lang/Object; */
    public static Object getUnresolvedId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) self)._roid;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) o0).getKey();
        o0 = ((api.com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey) o0).key;
        return o0;
    }

    /** getUnresolvedIds()Ljava/util/List; */
    public static Object getUnresolvedIds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) self)._unresolvedIds;
        return o0;
    }
}
