package lowered.com.fasterxml.jackson.databind.util;

/** EnumValues.java (com.fasterxml.jackson.databind.util.EnumValues) */
public final class EnumValues {
    public static final long serialVersionUID = 1L;
    /** Ljava/util/EnumMap; */
    public transient Object _asMap;
    /** Ljava/lang/Class; */
    public Object _enumClass;
    /** [Lcom/fasterxml/jackson/core/SerializableString; */
    public Object[] _textual;
    /** [Ljava/lang/Enum; */
    public Object[] _values;

    /** <init>(Ljava/lang/Class;[Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.util.EnumValues) self)._enumClass = arg1;
        arg1 = ((api.java.lang.Class) arg1).getEnumConstants();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Enum[].class);
        ((api.com.fasterxml.jackson.databind.util.EnumValues) self)._values = arg1;
        ((api.com.fasterxml.jackson.databind.util.EnumValues) self)._textual = arg2;
        return;
    }

    /** construct(Lcom/fasterxml/jackson/databind/SerializationConfig;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/util/EnumValues; */
    public static Object construct(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_ENUMS_USING_TO_STRING;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1).isEnabled(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.util.EnumValues.constructFromToString(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.util.EnumValues.constructFromName(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** construct(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/Class;Ljava/util/List;)Lcom/fasterxml/jackson/databind/util/EnumValues; */
    public static Object construct$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg3).size();
                    o1 = new api.com.fasterxml.jackson.core.SerializableString[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.List) arg3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).compileString(o3);
                    ((Object[]) o1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.util.EnumValues.construct(arg2, o1);
                    return arg1;
            }
        }
    }

    /** construct(Ljava/lang/Class;[Lcom/fasterxml/jackson/core/SerializableString;)Lcom/fasterxml/jackson/databind/util/EnumValues; */
    public static Object construct$3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.EnumValues.$allocate();
        ((api.com.fasterxml.jackson.databind.util.EnumValues) o0).$init(arg1, arg2);
        return o0;
    }

    /** constructFromName(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/util/EnumValues; */
    public static Object constructFromName(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.findEnumType$4(arg2);
                    o1 = ((api.java.lang.Class) o0).getEnumConstants();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Enum[].class);
                    if (o1 == null) { block = 7; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    i3 = java.lang.reflect.Array.getLength(o1);
                    o3 = new api.java.lang.String[i3];
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findEnumValues(o0, o1, o3);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    o2 = new api.com.fasterxml.jackson.core.SerializableString[i2];
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = 0;
                    o4 = null;
                case 2:
                    if (i4 >= i3) { block = 6; continue; }
                case 3:
                    o5 = ((Object[]) o1)[i4];
                    o6 = ((Object[]) o0)[i4];
                    if (o6 != null) { block = 5; continue; }
                case 4:
                    o6 = ((api.java.lang.Enum) o5).name();
                case 5:
                    i5 = ((api.java.lang.Enum) o5).ordinal();
                    o6 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).compileString(o6);
                    ((Object[]) o2)[i5] = o6;
                    i4 = i4 + 1;
                    block = 2; continue;
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.util.EnumValues.construct(arg2, o2);
                    return arg1;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot determine enum constants for Class ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** constructFromToString(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/util/EnumValues; */
    public static Object constructFromToString(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.findEnumType$4(arg2);
                    o0 = ((api.java.lang.Class) o0).getEnumConstants();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Enum[].class);
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 2:
                    if (i3 >= i2) { block = 4; continue; }
                case 3:
                    o4 = ((Object[]) o0)[i3];
                    o4 = ((api.java.lang.Enum) o4).$toString();
                    ((api.java.util.ArrayList) o1).add(o4);
                    i3 = i3 + 1;
                    block = 2; continue;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.util.EnumValues.construct(arg1, arg2, o1);
                    return arg1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot determine enum constants for Class ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** enums()Ljava/util/List; */
    public static Object enums(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.EnumValues) self)._values;
        o0 = api.java.util.Arrays.asList(o0);
        return o0;
    }

    /** getEnumClass()Ljava/lang/Class; */
    public static Object getEnumClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.EnumValues) self)._enumClass;
        return o0;
    }

    /** internalMap()Ljava/util/EnumMap; */
    public static Object internalMap(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.EnumValues) self)._asMap;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o1 = ((api.com.fasterxml.jackson.databind.util.EnumValues) self)._values;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 2:
                    if (i3 >= i2) { block = 4; continue; }
                case 3:
                    o4 = ((Object[]) o1)[i3];
                    o5 = ((api.com.fasterxml.jackson.databind.util.EnumValues) self)._textual;
                    i6 = ((api.java.lang.Enum) o4).ordinal();
                    o5 = ((Object[]) o5)[i6];
                    ((api.java.util.Map) o0).put(o4, o5);
                    i3 = i3 + 1;
                    block = 2; continue;
                case 4:
                    o1 = api.java.util.EnumMap.$allocate();
                    ((api.java.util.EnumMap) o1).$init$3(o0);
                    o0 = o1;
                case 5:
                    return o0;
            }
        }
    }

    /** serializedValueFor(Ljava/lang/Enum;)Lcom/fasterxml/jackson/core/SerializableString; */
    public static Object serializedValueFor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.util.EnumValues) self)._textual;
        iA1 = ((api.java.lang.Enum) arg1).ordinal();
        arg1 = ((Object[]) o0)[iA1];
        return arg1;
    }

    /** values()Ljava/util/Collection; */
    public static Object values(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.EnumValues) self)._textual;
        o0 = api.java.util.Arrays.asList(o0);
        return o0;
    }
}
