package lowered.com.fasterxml.jackson.datatype.jdk8;

/** StreamSerializer.java (com.fasterxml.jackson.datatype.jdk8.StreamSerializer) */
public final class StreamSerializer {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public transient Object elemSerializer;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object elemType;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.datatype.jdk8.StreamSerializer) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init$2(arg1);
        ((api.com.fasterxml.jackson.datatype.jdk8.StreamSerializer) self).elemType = arg2;
        ((api.com.fasterxml.jackson.datatype.jdk8.StreamSerializer) self).elemSerializer = arg3;
        return;
    }

    /** a(Lcom/fasterxml/jackson/datatype/jdk8/StreamSerializer;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jdk8.StreamSerializer) arg1).lambda$serialize$0(arg2, arg3, arg4);
        return;
    }

    /** lambda$serialize$0(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;)V */
    public static void lambda$serialize$0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.datatype.jdk8.StreamSerializer) self).elemSerializer;
                        if (o0 != null) { block = 3; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).defaultSerializeValue(arg3, arg2);
                        block = 4; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serialize(arg3, arg2, arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    return;
                case 5:
                    arg2 = api.com.fasterxml.jackson.datatype.jdk8.WrappedIOException.$allocate();
                    ((api.com.fasterxml.jackson.datatype.jdk8.WrappedIOException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.datatype.jdk8.StreamSerializer) self).elemType;
                    o1 = api.java.lang.Object.class;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).hasRawClass(o1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.USE_STATIC_TYPING;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).isEnabled$2(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.datatype.jdk8.StreamSerializer) self).elemType;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).isFinal();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.datatype.jdk8.StreamSerializer.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getTypeFactory();
                    o2 = ((api.com.fasterxml.jackson.datatype.jdk8.StreamSerializer) self).elemType;
                    o2 = new api.com.fasterxml.jackson.databind.JavaType[] {(api.com.fasterxml.jackson.databind.JavaType) o2};
                    o3 = api.java.util.stream.Stream.class;
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o1).constructParametricType$2(o3, o2);
                    o2 = ((api.com.fasterxml.jackson.datatype.jdk8.StreamSerializer) self).elemType;
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findPrimaryPropertySerializer(o2, arg2);
                    ((api.com.fasterxml.jackson.datatype.jdk8.StreamSerializer) o0).$init(o1, o2, arg1);
                    return o0;
                case 4:
                    return self;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.stream.Stream.class);
        ((api.com.fasterxml.jackson.datatype.jdk8.StreamSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Ljava/util/stream/Stream;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartArray();
                        o0 = api.com.fasterxml.jackson.datatype.jdk8.d.$allocate();
                        ((api.com.fasterxml.jackson.datatype.jdk8.d) o0).$init(self, arg3, arg2);
                        ((api.java.util.stream.Stream) arg1).forEachOrdered(o0);
                        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndArray();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        ((api.java.util.stream.BaseStream) arg1).close();
                    } catch (caught.api.com.fasterxml.jackson.datatype.jdk8.WrappedIOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    arg1 = caughtError;
                    block = 12; continue;
                case 4:
                    arg2 = caughtError;
                case 5:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    arg3 = caughtError;
                    if (arg1 == null) { block = 11; continue; }
                case 7:
                    try {
                        ((api.java.util.stream.BaseStream) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    arg1 = caughtError;
                case 10:
                    try {
                        ((api.java.lang.Throwable) arg2).addSuppressed(arg1);
                    } catch (caught.api.com.fasterxml.jackson.datatype.jdk8.WrappedIOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        throw (Throwable) arg3;
                    } catch (caught.api.com.fasterxml.jackson.datatype.jdk8.WrappedIOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jdk8.WrappedIOException) arg1).getCause();
                    throw (Throwable) arg1;
            }
        }
    }
}
