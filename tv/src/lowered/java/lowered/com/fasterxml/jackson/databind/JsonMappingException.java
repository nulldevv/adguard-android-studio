package lowered.com.fasterxml.jackson.databind;

/** JsonMappingException.java (com.fasterxml.jackson.databind.JsonMappingException) */
public final class JsonMappingException {
    public static final int MAX_REFS_TO_LIST = 1000;
    public static final long serialVersionUID = 1L;
    /** Ljava/util/LinkedList; */
    public Object _path;
    /** Ljava/io/Closeable; */
    public transient Object _processor;

    /** <init>(Ljava/io/Closeable;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.JsonProcessingException) self).$init(arg2);
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) self)._processor = arg1;
                    iA2 = (arg1 instanceof api.com.fasterxml.jackson.core.JsonParser ? 1 : 0);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.JsonParser.class);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTokenLocation();
                    ((api.com.fasterxml.jackson.core.JsonProcessingException) self)._location = arg1;
                case 2:
                    return;
            }
        }
    }

    /** <init>(Ljava/io/Closeable;Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonProcessingException) self).$init(arg2, arg3);
        ((api.com.fasterxml.jackson.databind.JsonMappingException) self)._processor = arg1;
        return;
    }

    /** <init>(Ljava/io/Closeable;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.JsonProcessingException) self).$init$2(arg2, arg3);
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) self)._processor = arg1;
                    iA2 = (arg3 instanceof api.com.fasterxml.jackson.core.JsonProcessingException ? 1 : 0);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.core.JsonProcessingException.class);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonProcessingException) arg3).getLocation();
                    ((api.com.fasterxml.jackson.core.JsonProcessingException) self)._location = arg1;
                    block = 4; continue;
                case 2:
                    iA2 = (arg1 instanceof api.com.fasterxml.jackson.core.JsonParser ? 1 : 0);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.JsonParser.class);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTokenLocation();
                    ((api.com.fasterxml.jackson.core.JsonProcessingException) self)._location = arg1;
                case 4:
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonProcessingException) self).$init(arg1);
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonProcessingException) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;Ljava/lang/Throwable;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonProcessingException) self).$init(arg1, arg2, arg3);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void initialize$7(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonProcessingException) self).$init$2(arg1, arg2);
        return;
    }

    /** from(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object from(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.databind.JsonMappingException) o0).$init(arg1, arg2, o1);
        return o0;
    }

    /** from(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/String;Ljava/lang/Throwable;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object from$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
        ((api.com.fasterxml.jackson.databind.JsonMappingException) o0).$init(arg1, arg2, arg3);
        return o0;
    }

    /** from(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object from$3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
        ((api.com.fasterxml.jackson.databind.JsonMappingException) o0).$init(arg1, arg2);
        return o0;
    }

    /** from(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;Ljava/lang/Throwable;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object from$4(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
        ((api.com.fasterxml.jackson.databind.JsonMappingException) o0).$init(arg1, arg2, arg3);
        return o0;
    }

    /** from(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object from$5(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getParser();
        ((api.com.fasterxml.jackson.databind.JsonMappingException) o0).$init(arg1, arg2);
        return o0;
    }

    /** from(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;Ljava/lang/Throwable;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object from$6(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getParser();
        ((api.com.fasterxml.jackson.databind.JsonMappingException) o0).$init(arg1, arg2, arg3);
        return o0;
    }

    /** from(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object from$7(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getGenerator();
        ((api.com.fasterxml.jackson.databind.JsonMappingException) o0).$init(arg1, arg2);
        return o0;
    }

    /** from(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/String;Ljava/lang/Throwable;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object from$8(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getGenerator();
        ((api.com.fasterxml.jackson.databind.JsonMappingException) o0).$init(arg1, arg2, arg3);
        return o0;
    }

    /** fromUnexpectedIOE(Ljava/io/IOException;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object fromUnexpectedIOE(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
        o1 = ((api.java.lang.Object) arg1).$getClass();
        o1 = ((api.java.lang.Class) o1).getName();
        arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(arg1);
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) arg1};
        o1 = "Unexpected IOException (of type %s): %s";
        arg1 = api.java.lang.String.format(o1, arg1);
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.databind.JsonMappingException) o0).$init(o1, arg1);
        return o0;
    }

    /** wrapWithPath(Ljava/lang/Throwable;Lcom/fasterxml/jackson/databind/JsonMappingException$Reference;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object wrapWithPath(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.JsonMappingException ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonMappingException.class);
                    block = 10; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = ((api.java.lang.String) o0).isEmpty();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "(was ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 5:
                    i1 = (arg1 instanceof api.com.fasterxml.jackson.core.JsonProcessingException ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.core.JsonProcessingException.class);
                    o1 = ((api.com.fasterxml.jackson.core.JsonProcessingException) o1).getProcessor();
                    i2 = (o1 instanceof api.java.io.Closeable ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.java.io.Closeable.class);
                    block = 9; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    o2 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) o2).$init(o1, o0, arg1);
                    arg1 = o2;
                case 10:
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) arg1).prependPath(arg2);
                    return arg1;
            }
        }
    }

    /** wrapWithPath(Ljava/lang/Throwable;Ljava/lang/Object;I)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object wrapWithPath$2(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.JsonMappingException$Reference.$allocate();
        ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) o0).$init(arg2, arg3);
        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, o0);
        return arg1;
    }

    /** wrapWithPath(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object wrapWithPath$3(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.JsonMappingException$Reference.$allocate();
        ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) o0).$init(arg2, arg3);
        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, o0);
        return arg1;
    }

    /** _appendPathDesc(Ljava/lang/StringBuilder;)V */
    public static void _appendPathDesc(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonMappingException) self)._path;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.java.util.AbstractCollection) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonMappingException$Reference.class);
                    o1 = ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 5:
                    o1 = "->";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    block = 3; continue;
                case 6:
                    return;
            }
        }
    }

    /** _buildMessage()Ljava/lang/String; */
    public static Object _buildMessage(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonProcessingException) self).$parent$getMessage();
                    o1 = ((api.com.fasterxml.jackson.databind.JsonMappingException) self)._path;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    block = 5; continue;
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init$2(o0);
                    o0 = o1;
                case 5:
                    o1 = " (through reference chain: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.com.fasterxml.jackson.databind.JsonMappingException) self).getPathReference(o0);
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** getLocalizedMessage()Ljava/lang/String; */
    public static Object getLocalizedMessage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JsonMappingException) self)._buildMessage();
        return o0;
    }

    /** getMessage()Ljava/lang/String; */
    public static Object getMessage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JsonMappingException) self)._buildMessage();
        return o0;
    }

    /** getPath()Ljava/util/List; */
    public static Object getPath(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonMappingException) self)._path;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Collections.emptyList();
                    return o0;
                case 2:
                    o0 = api.java.util.Collections.unmodifiableList(o0);
                    return o0;
            }
        }
    }

    /** getPathReference()Ljava/lang/String; */
    public static Object getPathReference(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o0 = ((api.com.fasterxml.jackson.databind.JsonMappingException) self).getPathReference(o0);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** getPathReference(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object getPathReference$2(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonMappingException) self)._appendPathDesc(arg1);
        return arg1;
    }

    /** getProcessor()Ljava/lang/Object; */
    public static Object getProcessor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JsonMappingException) self)._processor;
        return o0;
    }

    /** prependPath(Lcom/fasterxml/jackson/databind/JsonMappingException$Reference;)V */
    public static void prependPath(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonMappingException) self)._path;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o0).$init();
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) self)._path = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonMappingException) self)._path;
                    i0 = ((api.java.util.LinkedList) o0).size();
                    i1 = 1000;
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonMappingException) self)._path;
                    ((api.java.util.LinkedList) o0).addFirst(arg1);
                case 4:
                    return;
            }
        }
    }

    /** prependPath(Ljava/lang/Object;I)V */
    public static void prependPath$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.JsonMappingException$Reference.$allocate();
        ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) o0).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.JsonMappingException) self).prependPath(o0);
        return;
    }

    /** prependPath(Ljava/lang/Object;Ljava/lang/String;)V */
    public static void prependPath$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.JsonMappingException$Reference.$allocate();
        ((api.com.fasterxml.jackson.databind.JsonMappingException$Reference) o0).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.JsonMappingException) self).prependPath(o0);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ": ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.JsonMappingException) self).getMessage();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
