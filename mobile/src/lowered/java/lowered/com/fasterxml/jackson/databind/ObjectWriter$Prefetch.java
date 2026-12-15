package lowered.com.fasterxml.jackson.databind;

/** ObjectWriter.java (com.fasterxml.jackson.databind.ObjectWriter$Prefetch) */
public final class ObjectWriter$Prefetch {
    /** Lcom/fasterxml/jackson/databind/ObjectWriter$Prefetch; */
    public static Object empty;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object rootType;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public Object typeSerializer;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object valueSerializer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) o0).$init(o1, o1, o1);
        api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch.empty = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).rootType = arg1;
        ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).valueSerializer = arg2;
        ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).typeSerializer = arg3;
        return;
    }

    /** forRootType(Lcom/fasterxml/jackson/databind/ObjectWriter;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/ObjectWriter$Prefetch; */
    public static Object forRootType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 6; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).rootType;
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).valueSerializer;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch.$allocate();
                    ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) arg1).$init(o0, o0, o0);
                    return arg1;
                case 5:
                    return self;
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).rootType;
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).$equals(o1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return self;
                case 8:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isJavaLangObject();
                    if (i1 == 0) { block = 13; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) arg1)._serializerProvider();
                case 10:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findTypeSerializer(arg2);
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    arg2 = api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch.$allocate();
                    ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) arg2).$init(o0, o0, arg1);
                    return arg2;
                case 12:
                    arg1 = caughtError;
                    arg2 = api.com.fasterxml.jackson.databind.RuntimeJsonMappingException.$allocate();
                    ((api.com.fasterxml.jackson.databind.RuntimeJsonMappingException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 13:
                    o1 = api.com.fasterxml.jackson.databind.SerializationFeature.EAGER_SERIALIZER_FETCH;
                    i1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) arg1).isEnabled(o1);
                    if (i1 == 0) { block = 19; continue; }
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) arg1)._serializerProvider();
                    i1 = 1;
                case 15:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findTypedValueSerializer(arg2, i1, o0);
                        i1 = (arg1 instanceof api.com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer ? 1 : 0);
                        if (i1 == 0) { block = 17; continue; }
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 16:
                    try {
                        o1 = api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch.$allocate();
                        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer.class);
                        arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer) arg1).typeSerializer();
                        ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) o1).$init(arg2, o0, arg1);
                        return o1;
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 17:
                    try {
                        o1 = api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch.$allocate();
                        ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) o1).$init(arg2, arg1, o0);
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    return o1;
                case 19:
                    arg1 = api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).typeSerializer;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) arg1).$init(arg2, o0, o1);
                    return arg1;
            }
        }
    }

    /** getTypeSerializer()Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public static Object getTypeSerializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).typeSerializer;
        return o0;
    }

    /** getValueSerializer()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object getValueSerializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).valueSerializer;
        return o0;
    }

    /** hasSerializer()Z */
    public static int hasSerializer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).valueSerializer;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).typeSerializer;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/ser/DefaultSerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o5 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).typeSerializer;
                    if (o5 == null) { block = 2; continue; }
                case 1:
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).rootType;
                    o4 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).valueSerializer;
                    o0 = arg3;
                    o1 = arg1;
                    o2 = arg2;
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o0).serializePolymorphic(o1, o2, o3, o4, o5);
                    block = 7; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).valueSerializer;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).rootType;
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) arg3).serializeValue(arg1, arg2, o1, o0);
                    block = 7; continue;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) self).rootType;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) arg3).serializeValue(arg1, arg2, o0);
                    block = 7; continue;
                case 6:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) arg3).serializeValue(arg1, arg2);
                case 7:
                    return;
            }
        }
    }
}
