package lowered.com.fasterxml.jackson.datatype.jdk8;

/** DoubleStreamSerializer.java (com.fasterxml.jackson.datatype.jdk8.DoubleStreamSerializer) */
public final class DoubleStreamSerializer {
    /** Lcom/fasterxml/jackson/datatype/jdk8/DoubleStreamSerializer; */
    public static Object INSTANCE;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jdk8.DoubleStreamSerializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jdk8.DoubleStreamSerializer) o0).$init();
        api.com.fasterxml.jackson.datatype.jdk8.DoubleStreamSerializer.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.stream.DoubleStream.class;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(o0);
        return;
    }

    /** a(Lcom/fasterxml/jackson/core/JsonGenerator;D)V */
    public static void a(Object arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        api.com.fasterxml.jackson.datatype.jdk8.DoubleStreamSerializer.lambda$serialize$0(arg1, Double.longBitsToDouble(bits1));
        return;
    }

    /** lambda$serialize$0(Lcom/fasterxml/jackson/core/JsonGenerator;D)V */
    public static void lambda$serialize$0(Object arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        Object oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNumber(Double.longBitsToDouble(bits1));
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    arg1 = caughtError;
                    oA1 = api.com.fasterxml.jackson.datatype.jdk8.WrappedIOException.$allocate();
                    ((api.com.fasterxml.jackson.datatype.jdk8.WrappedIOException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.stream.DoubleStream.class);
        ((api.com.fasterxml.jackson.datatype.jdk8.DoubleStreamSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Ljava/util/stream/DoubleStream;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartArray();
                        arg3 = api.com.fasterxml.jackson.datatype.jdk8.a.$allocate();
                        ((api.com.fasterxml.jackson.datatype.jdk8.a) arg3).$init(arg2);
                        ((api.java.util.stream.DoubleStream) arg1).forEachOrdered(arg3);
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
