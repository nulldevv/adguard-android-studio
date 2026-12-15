package lowered.com.fasterxml.jackson.databind.ser;

/** SerializerCache.java (com.fasterxml.jackson.databind.ser.SerializerCache) */
public final class SerializerCache {
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object _readOnlyMap;
    /** Ljava/util/HashMap; */
    public Object _sharedMap;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        i1 = 64;
        ((api.java.util.HashMap) o0).$init(i1);
        ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._sharedMap = o0;
        o0 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        ((api.java.util.concurrent.atomic.AtomicReference) o0).$init();
        ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._readOnlyMap = o0;
        return;
    }

    /** _makeReadOnlyLookupMap()Lcom/fasterxml/jackson/databind/ser/impl/ReadOnlyClassToSerializerMap; */
    public static Object _makeReadOnlyLookupMap(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._readOnlyMap;
                        o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._sharedMap;
                        o0 = api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap.from(o0);
                        o1 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._readOnlyMap;
                        ((api.java.util.concurrent.atomic.AtomicReference) o1).set(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** addAndResolveNonTypedSerializer(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void addAndResolveNonTypedSerializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._sharedMap;
                        o1 = api.com.fasterxml.jackson.databind.util.TypeKey.$allocate();
                        i2 = 0;
                        o2 = null;
                        ((api.com.fasterxml.jackson.databind.util.TypeKey) o1).$init(arg1, i2);
                        arg1 = ((api.java.util.HashMap) o0).put(o1, arg2);
                        if (arg1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._readOnlyMap;
                        i0 = 0;
                        o0 = null;
                        ((api.java.util.concurrent.atomic.AtomicReference) arg1).set(o0);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        iA1 = (arg2 instanceof api.com.fasterxml.jackson.databind.ser.ResolvableSerializer ? 1 : 0);
                        if (iA1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.ser.ResolvableSerializer.class);
                        ((api.com.fasterxml.jackson.databind.ser.ResolvableSerializer) arg2).resolve(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** addAndResolveNonTypedSerializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void addAndResolveNonTypedSerializer$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._sharedMap;
                        o1 = api.com.fasterxml.jackson.databind.util.TypeKey.$allocate();
                        i2 = 0;
                        o2 = null;
                        ((api.com.fasterxml.jackson.databind.util.TypeKey) o1).$init$2(arg1, i2);
                        arg1 = ((api.java.util.HashMap) o0).put(o1, arg3);
                        o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._sharedMap;
                        o1 = api.com.fasterxml.jackson.databind.util.TypeKey.$allocate();
                        ((api.com.fasterxml.jackson.databind.util.TypeKey) o1).$init(arg2, i2);
                        arg2 = ((api.java.util.HashMap) o0).put(o1, arg3);
                        if (arg1 == null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._readOnlyMap;
                        iA2 = 0;
                        arg2 = null;
                        ((api.java.util.concurrent.atomic.AtomicReference) arg1).set(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        iA1 = (arg3 instanceof api.com.fasterxml.jackson.databind.ser.ResolvableSerializer ? 1 : 0);
                        if (iA1 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.ser.ResolvableSerializer.class);
                        ((api.com.fasterxml.jackson.databind.ser.ResolvableSerializer) arg3).resolve(arg4);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    throw (Throwable) arg1;
            }
        }
    }

    /** addAndResolveNonTypedSerializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void addAndResolveNonTypedSerializer$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._sharedMap;
                        o1 = api.com.fasterxml.jackson.databind.util.TypeKey.$allocate();
                        i2 = 0;
                        o2 = null;
                        ((api.com.fasterxml.jackson.databind.util.TypeKey) o1).$init$2(arg1, i2);
                        arg1 = ((api.java.util.HashMap) o0).put(o1, arg2);
                        if (arg1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._readOnlyMap;
                        i0 = 0;
                        o0 = null;
                        ((api.java.util.concurrent.atomic.AtomicReference) arg1).set(o0);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        iA1 = (arg2 instanceof api.com.fasterxml.jackson.databind.ser.ResolvableSerializer ? 1 : 0);
                        if (iA1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.ser.ResolvableSerializer.class);
                        ((api.com.fasterxml.jackson.databind.ser.ResolvableSerializer) arg2).resolve(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** addTypedSerializer(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void addTypedSerializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._sharedMap;
                        o1 = api.com.fasterxml.jackson.databind.util.TypeKey.$allocate();
                        i2 = 1;
                        ((api.com.fasterxml.jackson.databind.util.TypeKey) o1).$init(arg1, i2);
                        arg1 = ((api.java.util.HashMap) o0).put(o1, arg2);
                        if (arg1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._readOnlyMap;
                        iA2 = 0;
                        arg2 = null;
                        ((api.java.util.concurrent.atomic.AtomicReference) arg1).set(arg2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** addTypedSerializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void addTypedSerializer$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._sharedMap;
                        o1 = api.com.fasterxml.jackson.databind.util.TypeKey.$allocate();
                        i2 = 1;
                        ((api.com.fasterxml.jackson.databind.util.TypeKey) o1).$init$2(arg1, i2);
                        arg1 = ((api.java.util.HashMap) o0).put(o1, arg2);
                        if (arg1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._readOnlyMap;
                        iA2 = 0;
                        arg2 = null;
                        ((api.java.util.concurrent.atomic.AtomicReference) arg1).set(arg2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._sharedMap;
                        ((api.java.util.HashMap) o0).clear();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getReadOnlyLookupMap()Lcom/fasterxml/jackson/databind/ser/impl/ReadOnlyClassToSerializerMap; */
    public static Object getReadOnlyLookupMap(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._readOnlyMap;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._makeReadOnlyLookupMap();
                    return o0;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._sharedMap;
                        i0 = ((api.java.util.HashMap) o0).size();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** typedValueSerializer(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object typedValueSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._sharedMap;
                        o1 = api.com.fasterxml.jackson.databind.util.TypeKey.$allocate();
                        i2 = 1;
                        ((api.com.fasterxml.jackson.databind.util.TypeKey) o1).$init(arg1, i2);
                        arg1 = ((api.java.util.HashMap) o0).get(o1);
                        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                        bridge.Runtime.unlock(self);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** typedValueSerializer(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object typedValueSerializer$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._sharedMap;
                        o1 = api.com.fasterxml.jackson.databind.util.TypeKey.$allocate();
                        i2 = 1;
                        ((api.com.fasterxml.jackson.databind.util.TypeKey) o1).$init$2(arg1, i2);
                        arg1 = ((api.java.util.HashMap) o0).get(o1);
                        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                        bridge.Runtime.unlock(self);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** untypedValueSerializer(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object untypedValueSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._sharedMap;
                        o1 = api.com.fasterxml.jackson.databind.util.TypeKey.$allocate();
                        i2 = 0;
                        o2 = null;
                        ((api.com.fasterxml.jackson.databind.util.TypeKey) o1).$init(arg1, i2);
                        arg1 = ((api.java.util.HashMap) o0).get(o1);
                        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                        bridge.Runtime.unlock(self);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** untypedValueSerializer(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object untypedValueSerializer$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) self)._sharedMap;
                        o1 = api.com.fasterxml.jackson.databind.util.TypeKey.$allocate();
                        i2 = 0;
                        o2 = null;
                        ((api.com.fasterxml.jackson.databind.util.TypeKey) o1).$init$2(arg1, i2);
                        arg1 = ((api.java.util.HashMap) o0).get(o1);
                        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                        bridge.Runtime.unlock(self);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }
}
