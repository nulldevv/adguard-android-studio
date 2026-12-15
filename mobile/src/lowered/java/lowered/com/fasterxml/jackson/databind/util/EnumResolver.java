package lowered.com.fasterxml.jackson.databind.util;

/** EnumResolver.java (com.fasterxml.jackson.databind.util.EnumResolver) */
public final class EnumResolver {
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/Enum; */
    public Object _defaultValue;
    /** Ljava/lang/Class; */
    public Object _enumClass;
    /** [Ljava/lang/Enum; */
    public Object[] _enums;
    /** Ljava/util/HashMap; */
    public Object _enumsById;
    public boolean _isIgnoreCase;

    /** <init>(Ljava/lang/Class;[Ljava/lang/Enum;Ljava/util/HashMap;Ljava/lang/Enum;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        ((api.com.fasterxml.jackson.databind.util.EnumResolver) o0).$init(o1, o2, o3, o4, i5);
        return;
    }

    /** <init>(Ljava/lang/Class;[Ljava/lang/Enum;Ljava/util/HashMap;Ljava/lang/Enum;Z)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._enumClass = arg1;
        ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._enums = arg2;
        ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._enumsById = arg3;
        ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._defaultValue = arg4;
        ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._isIgnoreCase = arg5;
        return;
    }

    /** _constructFor(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Z)Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public static Object _constructFor(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o11 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i12 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = api.com.fasterxml.jackson.databind.util.EnumResolver._enumClass(arg1);
                    o2 = api.com.fasterxml.jackson.databind.util.EnumResolver._enumConstants(arg1);
                    iA0 = java.lang.reflect.Array.getLength(o2);
                    arg1 = new api.java.lang.String[iA0];
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg2).findEnumValues(o1, o2, arg1);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new api.java.lang.String[i0][];
                    ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg2).findEnumAliases(o1, o2, o0);
                    o3 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o3).$init();
                    i4 = java.lang.reflect.Array.getLength(o2);
                    i5 = 0;
                    o5 = null;
                    i6 = i5;
                case 1:
                    if (i6 >= i4) { block = 11; continue; }
                case 2:
                    o7 = ((Object[]) o2)[i6];
                    o8 = ((Object[]) arg1)[i6];
                    if (o8 != null) { block = 4; continue; }
                case 3:
                    o8 = ((api.java.lang.Enum) o7).name();
                case 4:
                    ((api.java.util.HashMap) o3).put(o8, o7);
                    o8 = ((Object[]) o0)[i6];
                    if (o8 == null) { block = 10; continue; }
                case 5:
                    i9 = java.lang.reflect.Array.getLength(o8);
                    i10 = i5;
                case 6:
                    if (i10 >= i9) { block = 10; continue; }
                case 7:
                    o11 = ((Object[]) o8)[i10];
                    i12 = ((api.java.util.HashMap) o3).containsKey(o11);
                    if (i12 != 0) { block = 9; continue; }
                case 8:
                    ((api.java.util.HashMap) o3).put(o11, o7);
                case 9:
                    i10 = i10 + 1;
                    block = 6; continue;
                case 10:
                    i6 = i6 + 1;
                    block = 1; continue;
                case 11:
                    arg1 = api.com.fasterxml.jackson.databind.util.EnumResolver.$allocate();
                    o4 = api.com.fasterxml.jackson.databind.util.EnumResolver._enumDefault(arg2, o1);
                    o0 = arg1;
                    i5 = arg3;
                    ((api.com.fasterxml.jackson.databind.util.EnumResolver) o0).$init(o1, o2, o3, o4, i5);
                    return arg1;
            }
        }
    }

    /** _constructUsingMethod(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Z)Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public static Object _constructUsingMethod(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA3 = null;
        int i5 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = api.com.fasterxml.jackson.databind.util.EnumResolver._enumClass(arg1);
                    o2 = api.com.fasterxml.jackson.databind.util.EnumResolver._enumConstants(arg1);
                    o3 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o3).$init();
                    iA0 = java.lang.reflect.Array.getLength(o2);
                case 1:
                    iA0 = iA0 + -1;
                    if (iA0 < 0) { block = 7; continue; }
                case 2:
                    o0 = ((Object[]) o2)[iA0];
                case 3:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) arg2).getValue(o0);
                        if (o4 == null) { block = 1; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o4 = ((api.java.lang.Object) o4).$toString();
                        ((api.java.util.HashMap) o3).put(o4, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 1; continue;
                case 6:
                    arg1 = caughtError;
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    oA3 = "Failed to access @JsonValue of Enum value ";
                    ((api.java.lang.StringBuilder) arg3).append(oA3);
                    ((api.java.lang.StringBuilder) arg3).append$2(o0);
                    oA3 = ": ";
                    ((api.java.lang.StringBuilder) arg3).append(oA3);
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 7:
                    arg1 = api.com.fasterxml.jackson.databind.util.EnumResolver.$allocate();
                    o4 = api.com.fasterxml.jackson.databind.util.EnumResolver._enumDefault(arg3, o1);
                    o0 = arg1;
                    i5 = arg4;
                    ((api.com.fasterxml.jackson.databind.util.EnumResolver) o0).$init(o1, o2, o3, o4, i5);
                    return arg1;
            }
        }
    }

    /** _constructUsingToString(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Z)Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public static Object _constructUsingToString(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = api.com.fasterxml.jackson.databind.util.EnumResolver._enumClass(arg1);
                    o2 = api.com.fasterxml.jackson.databind.util.EnumResolver._enumConstants(arg1);
                    o3 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o3).$init();
                    iA0 = java.lang.reflect.Array.getLength(o2);
                    arg1 = new api.java.lang.String[iA0][];
                    ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg2).findEnumAliases(o1, o2, arg1);
                    i0 = java.lang.reflect.Array.getLength(o2);
                case 1:
                    i0 = i0 + -1;
                    if (i0 < 0) { block = 8; continue; }
                case 2:
                    o4 = ((Object[]) o2)[i0];
                    o5 = ((api.java.lang.Enum) o4).$toString();
                    ((api.java.util.HashMap) o3).put(o5, o4);
                    o5 = ((Object[]) arg1)[i0];
                    if (o5 == null) { block = 1; continue; }
                case 3:
                    i6 = java.lang.reflect.Array.getLength(o5);
                    i7 = 0;
                    o7 = null;
                case 4:
                    if (i7 >= i6) { block = 1; continue; }
                case 5:
                    o8 = ((Object[]) o5)[i7];
                    i9 = ((api.java.util.HashMap) o3).containsKey(o8);
                    if (i9 != 0) { block = 7; continue; }
                case 6:
                    ((api.java.util.HashMap) o3).put(o8, o4);
                case 7:
                    i7 = i7 + 1;
                    block = 4; continue;
                case 8:
                    arg1 = api.com.fasterxml.jackson.databind.util.EnumResolver.$allocate();
                    o4 = api.com.fasterxml.jackson.databind.util.EnumResolver._enumDefault(arg2, o1);
                    o0 = arg1;
                    i5 = arg3;
                    ((api.com.fasterxml.jackson.databind.util.EnumResolver) o0).$init(o1, o2, o3, o4, i5);
                    return arg1;
            }
        }
    }

    /** _enumClass(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object _enumClass(Object arg1) throws Throwable {
        return arg1;
    }

    /** _enumConstants(Ljava/lang/Class;)[Ljava/lang/Enum; */
    public static Object _enumConstants(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.util.EnumResolver._enumClass(arg1);
                    o0 = ((api.java.lang.Class) o0).getEnumConstants();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Enum[].class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No enum constants for class ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** _enumDefault(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Ljava/lang/Class;)Ljava/lang/Enum; */
    public static Object _enumDefault(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.util.EnumResolver._enumClass(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg1).findDefaultEnumValue(arg2);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** constructFor(Lcom/fasterxml/jackson/databind/DeserializationConfig;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public static Object constructFor(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
        o1 = api.com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS;
        iA0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(o1);
        arg1 = api.com.fasterxml.jackson.databind.util.EnumResolver._constructFor(arg2, o0, iA0);
        return arg1;
    }

    /** constructFor(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public static Object constructFor$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.fasterxml.jackson.databind.util.EnumResolver._constructFor(arg1, arg2, i0);
        return arg1;
    }

    /** constructUnsafe(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public static Object constructUnsafe(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.fasterxml.jackson.databind.util.EnumResolver._constructFor(arg1, arg2, i0);
        return arg1;
    }

    /** constructUnsafeUsingMethod(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public static Object constructUnsafeUsingMethod(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.fasterxml.jackson.databind.util.EnumResolver._constructUsingMethod(arg1, arg2, arg3, i0);
        return arg1;
    }

    /** constructUnsafeUsingToString(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public static Object constructUnsafeUsingToString(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.fasterxml.jackson.databind.util.EnumResolver._constructUsingToString(arg1, arg2, i0);
        return arg1;
    }

    /** constructUsingMethod(Lcom/fasterxml/jackson/databind/DeserializationConfig;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public static Object constructUsingMethod(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
        o1 = api.com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS;
        iA0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(o1);
        arg1 = api.com.fasterxml.jackson.databind.util.EnumResolver._constructUsingMethod(arg2, arg3, o0, iA0);
        return arg1;
    }

    /** constructUsingMethod(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public static Object constructUsingMethod$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.fasterxml.jackson.databind.util.EnumResolver._constructUsingMethod(arg1, arg2, arg3, i0);
        return arg1;
    }

    /** constructUsingToString(Lcom/fasterxml/jackson/databind/DeserializationConfig;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public static Object constructUsingToString(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
        o1 = api.com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS;
        iA0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(o1);
        arg1 = api.com.fasterxml.jackson.databind.util.EnumResolver._constructUsingToString(arg2, o0, iA0);
        return arg1;
    }

    /** constructUsingToString(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public static Object constructUsingToString$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        arg1 = api.com.fasterxml.jackson.databind.util.EnumResolver._constructUsingToString(arg1, o0, i1);
        return arg1;
    }

    /** constructUsingToString(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public static Object constructUsingToString$3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.fasterxml.jackson.databind.util.EnumResolver._constructUsingToString(arg1, arg2, i0);
        return arg1;
    }

    /** _findEnumCaseInsensitive(Ljava/lang/String;)Ljava/lang/Enum; */
    public static Object _findEnumCaseInsensitive(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._enumsById;
                    o0 = ((api.java.util.HashMap) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i2 = ((api.java.lang.String) arg1).equalsIgnoreCase(o2);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    arg1 = ((api.java.util.Map$Entry) o1).getValue();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Enum.class);
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** constructLookup()Lcom/fasterxml/jackson/databind/util/CompactStringObjectMap; */
    public static Object constructLookup(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._enumsById;
        o0 = api.com.fasterxml.jackson.databind.util.CompactStringObjectMap.construct(o0);
        return o0;
    }

    /** findEnum(Ljava/lang/String;)Ljava/lang/Enum; */
    public static Object findEnum(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._enumsById;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Enum.class);
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._isIgnoreCase;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._findEnumCaseInsensitive(arg1);
                    return arg1;
                case 3:
                    return o0;
            }
        }
    }

    /** getDefaultValue()Ljava/lang/Enum; */
    public static Object getDefaultValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._defaultValue;
        return o0;
    }

    /** getEnum(I)Ljava/lang/Enum; */
    public static Object getEnum(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._enums;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = ((Object[]) o0)[arg1];
                    return oA1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getEnumClass()Ljava/lang/Class; */
    public static Object getEnumClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._enumClass;
        return o0;
    }

    /** getEnumIds()Ljava/util/Collection; */
    public static Object getEnumIds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._enumsById;
        o0 = ((api.java.util.HashMap) o0).keySet();
        return o0;
    }

    /** getEnums()Ljava/util/List; */
    public static Object getEnums(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._enums;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._enums;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o1)[i3];
                    ((api.java.util.ArrayList) o0).add(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** getRawEnums()[Ljava/lang/Enum; */
    public static Object getRawEnums(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._enums;
        return o0;
    }

    /** lastValidIndex()I */
    public static int lastValidIndex(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) self)._enums;
        i0 = java.lang.reflect.Array.getLength(o0);
        i0 = i0 + -1;
        return i0;
    }
}
