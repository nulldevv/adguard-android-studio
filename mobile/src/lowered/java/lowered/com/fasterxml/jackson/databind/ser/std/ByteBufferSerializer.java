package lowered.com.fasterxml.jackson.databind.ser.std;

/** ByteBufferSerializer.java (com.fasterxml.jackson.databind.ser.std.ByteBufferSerializer) */
public final class ByteBufferSerializer {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.nio.ByteBuffer.class;
        ((api.com.fasterxml.jackson.databind.ser.std.StdScalarSerializer) self).$init(o0);
        return;
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectArrayFormat(arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.INTEGER;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonArrayFormatVisitor) arg1).itemsFormat(arg2);
                case 2:
                    return;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.nio.ByteBuffer.class);
        ((api.com.fasterxml.jackson.databind.ser.std.ByteBufferSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Ljava/nio/ByteBuffer;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = ((api.java.nio.ByteBuffer) arg1).hasArray();
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    iA3 = ((api.java.nio.Buffer) arg1).position();
                    o0 = ((api.java.nio.ByteBuffer) arg1).array();
                    i1 = ((api.java.nio.ByteBuffer) arg1).arrayOffset();
                    i1 = i1 + iA3;
                    iA1 = ((api.java.nio.Buffer) arg1).limit();
                    iA1 = iA1 - iA3;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeBinary(o0, i1, iA1);
                    return;
                case 2:
                    arg1 = ((api.java.nio.ByteBuffer) arg1).asReadOnlyBuffer();
                    iA3 = ((api.java.nio.Buffer) arg1).position();
                    if (iA3 <= 0) { block = 4; continue; }
                case 3:
                    ((api.java.nio.ByteBuffer) arg1).rewind();
                case 4:
                    arg3 = api.com.fasterxml.jackson.databind.util.ByteBufferBackedInputStream.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.ByteBufferBackedInputStream) arg3).$init(arg1);
                    iA1 = ((api.java.nio.Buffer) arg1).remaining();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeBinary(arg3, iA1);
                    ((api.java.io.InputStream) arg3).close();
                    return;
            }
        }
    }
}
