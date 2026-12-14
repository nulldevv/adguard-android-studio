package lowered.com.fasterxml.jackson.databind.ser.impl;

/** com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap */
public final class ReadOnlyClassToSerializerMap {
    /** [Lcom/fasterxml/jackson/databind/ser/impl/ReadOnlyClassToSerializerMap$Bucket; */
    public Object[] _buckets;
    public int _mask;
    public int _size;

    /** <init>(Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = ((api.java.util.Map) arg1).size();
                    i0 = api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap.findSize(i0);
                    ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) self)._size = i0;
                    i1 = i0 + -1;
                    ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) self)._mask = i1;
                    o0 = new api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket[i0];
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.util.TypeKey.class);
                    i3 = ((api.com.fasterxml.jackson.databind.util.TypeKey) o2).$hashCode();
                    i4 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) self)._mask;
                    i3 = i3 & i4;
                    o4 = api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket.$allocate();
                    o5 = ((Object[]) o0)[i3];
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o4).$init(o5, o2, o1);
                    ((Object[]) o0)[i3] = o4;
                    block = 1; continue;
                case 3:
                    ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) self)._buckets = o0;
                    return;
            }
        }
    }

    /** findSize(I)I */
    public static int findSize(int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 64;
                    if (arg1 > i0) { block = 2; continue; }
                case 1:
                    arg1 = arg1 + arg1;
                    block = 3; continue;
                case 2:
                    i0 = arg1 >> 2;
                    arg1 = arg1 + i0;
                case 3:
                    i0 = 8;
                case 4:
                    if (i0 >= arg1) { block = 6; continue; }
                case 5:
                    i0 = i0 + i0;
                    block = 4; continue;
                case 6:
                    return i0;
            }
        }
    }

    /** from(Ljava/util/HashMap;)Lcom/fasterxml/jackson/databind/ser/impl/ReadOnlyClassToSerializerMap; */
    public static Object from(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) o0).$init(arg1);
        return o0;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) self)._size;
        return i0;
    }

    /** typedValueSerializer(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object typedValueSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) self)._buckets;
                    i1 = api.com.fasterxml.jackson.databind.util.TypeKey.typedHash(arg1);
                    i2 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) self)._mask;
                    i1 = i1 & i2;
                    o0 = ((Object[]) o0)[i1];
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).matchesTyped(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).value;
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).next;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    i2 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).matchesTyped(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).value;
                    return arg1;
                case 7:
                    return o1;
            }
        }
    }

    /** typedValueSerializer(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object typedValueSerializer$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) self)._buckets;
                    i1 = api.com.fasterxml.jackson.databind.util.TypeKey.typedHash$2(arg1);
                    i2 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) self)._mask;
                    i1 = i1 & i2;
                    o0 = ((Object[]) o0)[i1];
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).matchesTyped$2(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).value;
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).next;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    i2 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).matchesTyped$2(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).value;
                    return arg1;
                case 7:
                    return o1;
            }
        }
    }

    /** untypedValueSerializer(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object untypedValueSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) self)._buckets;
                    i1 = api.com.fasterxml.jackson.databind.util.TypeKey.untypedHash(arg1);
                    i2 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) self)._mask;
                    i1 = i1 & i2;
                    o0 = ((Object[]) o0)[i1];
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).matchesUntyped(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).value;
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).next;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    i2 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).matchesUntyped(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).value;
                    return arg1;
                case 7:
                    return o1;
            }
        }
    }

    /** untypedValueSerializer(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object untypedValueSerializer$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) self)._buckets;
                    i1 = api.com.fasterxml.jackson.databind.util.TypeKey.untypedHash$2(arg1);
                    i2 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) self)._mask;
                    i1 = i1 & i2;
                    o0 = ((Object[]) o0)[i1];
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).matchesUntyped$2(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).value;
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).next;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    i2 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).matchesUntyped$2(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap$Bucket) o0).value;
                    return arg1;
                case 7:
                    return o1;
            }
        }
    }
}
