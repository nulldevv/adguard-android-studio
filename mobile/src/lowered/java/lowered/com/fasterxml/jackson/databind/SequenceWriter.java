package lowered.com.fasterxml.jackson.databind;

/** SequenceWriter.java (com.fasterxml.jackson.databind.SequenceWriter) */
public final class SequenceWriter {
    public boolean _cfgCloseCloseable;
    public boolean _cfgFlush;
    public boolean _closeGenerator;
    public boolean _closed;
    /** Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public Object _config;
    /** Lcom/fasterxml/jackson/databind/ser/impl/PropertySerializerMap; */
    public Object _dynamicSerializers;
    /** Lcom/fasterxml/jackson/core/JsonGenerator; */
    public Object _generator;
    public boolean _openArray;
    /** Lcom/fasterxml/jackson/databind/ser/DefaultSerializerProvider; */
    public Object _provider;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _rootSerializer;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public Object _typeSerializer;

    /** <init>(Lcom/fasterxml/jackson/databind/ser/DefaultSerializerProvider;Lcom/fasterxml/jackson/core/JsonGenerator;ZLcom/fasterxml/jackson/databind/ObjectWriter$Prefetch;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._provider = arg1;
        ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._generator = arg2;
        ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._closeGenerator = arg3;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) arg4).getValueSerializer();
        ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._rootSerializer = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) arg4).getTypeSerializer();
        ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._typeSerializer = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
        ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._config = arg1;
        arg2 = api.com.fasterxml.jackson.databind.SerializationFeature.FLUSH_AFTER_WRITE_VALUE;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1).isEnabled(arg2);
        ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._cfgFlush = iA2;
        arg2 = api.com.fasterxml.jackson.databind.SerializationFeature.CLOSE_CLOSEABLE;
        iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1).isEnabled(arg2);
        ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._cfgCloseCloseable = iA1;
        arg1 = api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForRootValues();
        ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._dynamicSerializers = arg1;
        return;
    }

    /** _findAndAddDynamic(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findAndAddDynamic(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._typeSerializer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._dynamicSerializers;
                    o1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._provider;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o0).findAndAddRootValueSerializer(arg1, o1);
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._dynamicSerializers;
                    o2 = api.com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer.$allocate();
                    o3 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._provider;
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o3).findValueSerializer(arg1, o4);
                    ((api.com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer) o2).$init(o0, o3);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o1).addSerializer(arg1, o2);
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg1).map;
                    ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._dynamicSerializers = o0;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg1).serializer;
                    return arg1;
            }
        }
    }

    /** _findAndAddDynamic(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findAndAddDynamic$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._typeSerializer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._dynamicSerializers;
                    o1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._provider;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o0).findAndAddRootValueSerializer$2(arg1, o1);
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._dynamicSerializers;
                    o2 = api.com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer.$allocate();
                    o3 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._provider;
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o3).findValueSerializer$2(arg1, o4);
                    ((api.com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer) o2).$init(o0, o3);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o1).addSerializer$2(arg1, o2);
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg1).map;
                    ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._dynamicSerializers = o0;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg1).serializer;
                    return arg1;
            }
        }
    }

    /** _writeCloseableValue(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object _writeCloseableValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.io.Closeable.class);
                case 1:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._rootSerializer;
                        if (o1 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.java.lang.Object) arg1).$getClass();
                        o2 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._dynamicSerializers;
                        o2 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o2).serializerFor(o1);
                        if (o2 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._findAndAddDynamic(o1);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._provider;
                        o3 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._generator;
                        i4 = 0;
                        o4 = null;
                        ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o2).serializeValue(o3, arg1, o4, o1);
                        iA1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._cfgFlush;
                        if (iA1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._generator;
                        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).flush();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        ((api.java.io.Closeable) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    return self;
                case 10:
                    arg1 = caughtError;
                    o0 = o4;
                case 11:
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    try {
                        ((api.java.io.Closeable) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    throw (Throwable) arg1;
            }
        }
    }

    /** _writeCloseableValue(Ljava/lang/Object;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object _writeCloseableValue$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.io.Closeable.class);
                case 1:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._dynamicSerializers;
                        o2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                        o1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o1).serializerFor(o2);
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._findAndAddDynamic$2(arg2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._provider;
                        o3 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._generator;
                        ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o2).serializeValue(o3, arg1, arg2, o1);
                        iA1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._cfgFlush;
                        if (iA1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._generator;
                        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).flush();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        ((api.java.io.Closeable) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    return self;
                case 8:
                    arg1 = caughtError;
                    i0 = 0;
                    o0 = null;
                case 9:
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    try {
                        ((api.java.io.Closeable) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    throw (Throwable) arg1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._closed;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = 1;
                    ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._closed = i0;
                    i0 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._openArray;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._openArray = i0;
                    o0 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._generator;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeEndArray();
                case 3:
                    i0 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._closeGenerator;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._generator;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).close();
                case 5:
                    return;
            }
        }
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._closed;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._generator;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).flush();
                case 2:
                    return;
            }
        }
    }

    /** init(Z)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object init(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._generator;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) oA1).writeStartArray();
                    arg1 = 1;
                    ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._openArray = arg1;
                case 2:
                    return self;
            }
        }
    }

    /** version()Lcom/fasterxml/jackson/core/Version; */
    public static Object version(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.cfg.PackageVersion.VERSION;
        return o0;
    }

    /** write(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object write(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._provider;
                    o1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._generator;
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) arg1).serializeValue(o1, o0);
                    return self;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._cfgCloseCloseable;
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    i1 = (arg1 instanceof api.java.io.Closeable ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._writeCloseableValue(arg1);
                    return arg1;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._rootSerializer;
                    if (o1 != null) { block = 9; continue; }
                case 6:
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    o2 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._dynamicSerializers;
                    o2 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o2).serializerFor(o1);
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._findAndAddDynamic(o1);
                    block = 9; continue;
                case 8:
                    o1 = o2;
                case 9:
                    o2 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._provider;
                    o3 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._generator;
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o2).serializeValue(o3, arg1, o0, o1);
                    iA1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._cfgFlush;
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._generator;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).flush();
                case 11:
                    return self;
            }
        }
    }

    /** write(Ljava/lang/Object;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object write$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._provider;
                    arg2 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._generator;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) arg1).serializeValue(arg2, o0);
                    return self;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._cfgCloseCloseable;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = (arg1 instanceof api.java.io.Closeable ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._writeCloseableValue(arg1, arg2);
                    return arg1;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._dynamicSerializers;
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o0).serializerFor(o1);
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._findAndAddDynamic$2(arg2);
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._provider;
                    o2 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._generator;
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o1).serializeValue(o2, arg1, arg2, o0);
                    iA1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._cfgFlush;
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) self)._generator;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).flush();
                case 9:
                    return self;
            }
        }
    }

    /** writeAll(Ljava/lang/Iterable;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object writeAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    ((api.com.fasterxml.jackson.databind.SequenceWriter) self).write(o0);
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** writeAll(Ljava/util/Collection;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object writeAll$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    ((api.com.fasterxml.jackson.databind.SequenceWriter) self).write(o0);
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** writeAll([Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object writeAll$3(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    ((api.com.fasterxml.jackson.databind.SequenceWriter) self).write(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }
}
