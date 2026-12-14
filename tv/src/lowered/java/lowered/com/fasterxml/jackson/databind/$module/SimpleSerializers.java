package lowered.com.fasterxml.jackson.databind.$module;

/** com.fasterxml.jackson.databind.module.SimpleSerializers */
public final class SimpleSerializers {
    public static final long serialVersionUID = 3L;
    /** Ljava/util/HashMap; */
    public Object _classMappings;
    public boolean _hasEnumSerializer;
    /** Ljava/util/HashMap; */
    public Object _interfaceMappings;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.fasterxml.jackson.databind.ser.Serializers$Base) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._classMappings = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._interfaceMappings = o0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._hasEnumSerializer = i0;
        return;
    }

    /** <init>(Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.fasterxml.jackson.databind.ser.Serializers$Base) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._classMappings = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._interfaceMappings = o0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._hasEnumSerializer = i0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self).addSerializers(arg1);
        return;
    }

    /** _addSerializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void _addSerializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.type.ClassKey.$allocate();
                    ((api.com.fasterxml.jackson.databind.type.ClassKey) o0).$init(arg1);
                    i1 = ((api.java.lang.Class) arg1).isInterface();
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._interfaceMappings;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) arg1).$init();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._interfaceMappings = arg1;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._interfaceMappings;
                    ((api.java.util.HashMap) arg1).put(o0, arg2);
                    block = 8; continue;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._classMappings;
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._classMappings = o1;
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._classMappings;
                    ((api.java.util.HashMap) o1).put(o0, arg2);
                    arg2 = api.java.lang.Enum.class;
                    if (arg1 != arg2) { block = 8; continue; }
                case 7:
                    iA1 = 1;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._hasEnumSerializer = iA1;
                case 8:
                    return;
            }
        }
    }

    /** _findInterfaceMapping(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/ClassKey;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findInterfaceMapping(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Class) arg1).getInterfaces();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 7; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    ((api.com.fasterxml.jackson.databind.type.ClassKey) arg2).reset(o2);
                    o3 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._interfaceMappings;
                    o3 = ((api.java.util.HashMap) o3).get(arg2);
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    return o3;
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._findInterfaceMapping(o2, arg2);
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    return o2;
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** addSerializer(Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void addSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).handledType();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = api.java.lang.Object.class;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._addSerializer(o0, arg1);
                    return;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "JsonSerializer of type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " does not define valid handledType() -- must either register with method that takes type argument  or make serializer extend \'com.fasterxml.jackson.databind.ser.std.StdSerializer\'";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** addSerializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void addSerializer$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._addSerializer(arg1, arg2);
        return;
    }

    /** addSerializers(Ljava/util/List;)V */
    public static void addSerializers(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self).addSerializer(o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** findArraySerializer(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/type/ArrayType;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findArraySerializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self).findSerializer(arg1, arg2, arg3);
        return arg1;
    }

    /** findCollectionLikeSerializer(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/type/CollectionLikeType;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findCollectionLikeSerializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self).findSerializer(arg1, arg2, arg3);
        return arg1;
    }

    /** findCollectionSerializer(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/type/CollectionType;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findCollectionSerializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self).findSerializer(arg1, arg2, arg3);
        return arg1;
    }

    /** findMapLikeSerializer(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/type/MapLikeType;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findMapLikeSerializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self).findSerializer(arg1, arg2, arg3);
        return arg1;
    }

    /** findMapSerializer(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/type/MapType;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findMapSerializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self).findSerializer(arg1, arg2, arg3);
        return arg1;
    }

    /** findSerializer(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findSerializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    arg3 = api.com.fasterxml.jackson.databind.type.ClassKey.$allocate();
                    ((api.com.fasterxml.jackson.databind.type.ClassKey) arg3).$init(arg1);
                    i0 = ((api.java.lang.Class) arg1).isInterface();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._interfaceMappings;
                    if (arg2 == null) { block = 16; continue; }
                case 2:
                    arg2 = ((api.java.util.HashMap) arg2).get(arg3);
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    if (arg2 == null) { block = 16; continue; }
                case 3:
                    return arg2;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._classMappings;
                    if (o0 == null) { block = 16; continue; }
                case 5:
                    o0 = ((api.java.util.HashMap) o0).get(arg3);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    return o0;
                case 7:
                    i0 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._hasEnumSerializer;
                    if (i0 == 0) { block = 11; continue; }
                case 8:
                    iA2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isEnumType();
                    if (iA2 == 0) { block = 11; continue; }
                case 9:
                    arg2 = api.java.lang.Enum.class;
                    ((api.com.fasterxml.jackson.databind.type.ClassKey) arg3).reset(arg2);
                    arg2 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._classMappings;
                    arg2 = ((api.java.util.HashMap) arg2).get(arg3);
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    if (arg2 == null) { block = 11; continue; }
                case 10:
                    return arg2;
                case 11:
                    arg2 = arg1;
                case 12:
                    if (arg2 == null) { block = 16; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.databind.type.ClassKey) arg3).reset(arg2);
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._classMappings;
                    o0 = ((api.java.util.HashMap) o0).get(arg3);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    return o0;
                case 15:
                    arg2 = ((api.java.lang.Class) arg2).getSuperclass();
                    block = 12; continue;
                case 16:
                    arg2 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._interfaceMappings;
                    if (arg2 == null) { block = 23; continue; }
                case 17:
                    arg2 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._findInterfaceMapping(arg1, arg3);
                    if (arg2 == null) { block = 19; continue; }
                case 18:
                    return arg2;
                case 19:
                    iA2 = ((api.java.lang.Class) arg1).isInterface();
                    if (iA2 != 0) { block = 23; continue; }
                case 20:
                    arg1 = ((api.java.lang.Class) arg1).getSuperclass();
                    if (arg1 == null) { block = 23; continue; }
                case 21:
                    arg2 = ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) self)._findInterfaceMapping(arg1, arg3);
                    if (arg2 == null) { block = 20; continue; }
                case 22:
                    return arg2;
                case 23:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
