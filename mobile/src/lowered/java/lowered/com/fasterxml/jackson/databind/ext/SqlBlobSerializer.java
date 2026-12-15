package lowered.com.fasterxml.jackson.databind.ext;

/** SqlBlobSerializer.java (com.fasterxml.jackson.databind.ext.SqlBlobSerializer) */
public final class SqlBlobSerializer {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.sql.Blob.class;
        ((api.com.fasterxml.jackson.databind.ser.std.StdScalarSerializer) self).$init(o0);
        return;
    }

    /** _writeValue(Ljava/sql/Blob;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void _writeValue(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.sql.Blob) arg1).getBinaryStream();
                    } catch (caught.api.java.sql.SQLException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.Object[i0];
                    o1 = "Failed to access `java.sql.Blob` value to write as binary value";
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).reportMappingProblem(arg1, o1, o0);
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    arg3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).getConfig();
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg3).getBase64Variant();
                    i0 = -1;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeBinary(arg3, arg1, i0);
                    return;
            }
        }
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

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)Z */
    public static int isEmpty(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.java.sql.Blob.class);
        iA1 = ((api.com.fasterxml.jackson.databind.ext.SqlBlobSerializer) self).isEmpty(arg1, arg2);
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/sql/Blob;)Z */
    public static int isEmpty$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.sql.Blob.class);
        ((api.com.fasterxml.jackson.databind.ext.SqlBlobSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Ljava/sql/Blob;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ext.SqlBlobSerializer) self)._writeValue(arg1, arg2, arg3);
        return;
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.sql.Blob.class);
        ((api.com.fasterxml.jackson.databind.ext.SqlBlobSerializer) self).serializeWithType(arg1, arg2, arg3, arg4);
        return;
    }

    /** serializeWithType(Ljava/sql/Blob;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).typeId(arg1, o0);
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypePrefix(arg2, o0);
        ((api.com.fasterxml.jackson.databind.ext.SqlBlobSerializer) self)._writeValue(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypeSuffix(arg2, o0);
        return;
    }
}
