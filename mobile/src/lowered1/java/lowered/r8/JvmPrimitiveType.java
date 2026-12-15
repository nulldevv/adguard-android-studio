package lowered.r8;

/** JvmPrimitiveType.java (r8.e) */
public final class JvmPrimitiveType {
    /** [Lr8/e; */
    public static Object[] $VALUES;
    /** Lr8/e; */
    public static Object BOOLEAN;
    /** Lr8/e; */
    public static Object BYTE;
    /** Lr8/e; */
    public static Object CHAR;
    /** Lr8/e; */
    public static Object DOUBLE;
    /** Lr8/e; */
    public static Object FLOAT;
    /** Lr8/e; */
    public static Object INT;
    /** Lr8/e; */
    public static Object LONG;
    /** Lr8/e; */
    public static Object SHORT;
    /** Ljava/util/Map; */
    public static Object TYPE_BY_DESC;
    /** Ljava/util/Map; */
    public static Object TYPE_BY_NAME;
    /** Ljava/util/Map; */
    public static Object TYPE_BY_PRIMITIVE_TYPE;
    /** Ljava/util/Set; */
    public static Object WRAPPERS_CLASS_NAMES;
    public String desc;
    public String name;
    /** LG7/i; */
    public Object primitiveType;
    /** Li8/c; */
    public Object wrapperFqName;

    /** $$$reportNull$$$0(I)V */
    public static void $$$reportNull$$$0(int arg1) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA0 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i1 = 2;
                    if (arg1 == i1) { block = 4; continue; }
                case 1:
                    if (arg1 == i0) { block = 4; continue; }
                case 2:
                    switch (arg1) {
                        case 10: block = 4; continue;
                        case 11: block = 4; continue;
                        case 12: block = 4; continue;
                        case 13: block = 4; continue;
                    }
                case 3:
                    o2 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 5; continue;
                case 4:
                    o2 = "@NotNull method %s.%s must not return null";
                case 5:
                    if (arg1 == i1) { block = 9; continue; }
                case 6:
                    if (arg1 == i0) { block = 9; continue; }
                case 7:
                    switch (arg1) {
                        case 10: block = 9; continue;
                        case 11: block = 9; continue;
                        case 12: block = 9; continue;
                        case 13: block = 9; continue;
                    }
                case 8:
                    i3 = 3;
                    block = 10; continue;
                case 9:
                    i3 = i1;
                case 10:
                    o3 = new api.java.lang.Object[i3];
                    o4 = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                    i5 = 0;
                    o5 = null;
                    switch (arg1) {
                        case 1: block = 17; continue;
                        case 2: block = 16; continue;
                        case 3: block = 15; continue;
                        case 4: block = 16; continue;
                        case 5: block = 14; continue;
                        case 6: block = 13; continue;
                        case 7: block = 17; continue;
                        case 8: block = 14; continue;
                        case 9: block = 12; continue;
                        case 10: block = 16; continue;
                        case 11: block = 16; continue;
                        case 12: block = 16; continue;
                        case 13: block = 16; continue;
                    }
                case 11:
                    o6 = "className";
                    ((Object[]) o3)[i5] = o6;
                    block = 18; continue;
                case 12:
                    o6 = "wrapperClassName";
                    ((Object[]) o3)[i5] = o6;
                    block = 18; continue;
                case 13:
                    o6 = "primitiveType";
                    ((Object[]) o3)[i5] = o6;
                    block = 18; continue;
                case 14:
                    o6 = "desc";
                    ((Object[]) o3)[i5] = o6;
                    block = 18; continue;
                case 15:
                    o6 = "type";
                    ((Object[]) o3)[i5] = o6;
                    block = 18; continue;
                case 16:
                    ((Object[]) o3)[i5] = o4;
                    block = 18; continue;
                case 17:
                    o6 = "name";
                    ((Object[]) o3)[i5] = o6;
                case 18:
                    o5 = "get";
                    i6 = 1;
                    if (arg1 == i1) { block = 26; continue; }
                case 19:
                    if (arg1 == i0) { block = 26; continue; }
                case 20:
                    switch (arg1) {
                        case 10: block = 25; continue;
                        case 11: block = 24; continue;
                        case 12: block = 23; continue;
                        case 13: block = 22; continue;
                    }
                case 21:
                    ((Object[]) o3)[i6] = o4;
                    block = 27; continue;
                case 22:
                    o4 = "getWrapperFqName";
                    ((Object[]) o3)[i6] = o4;
                    block = 27; continue;
                case 23:
                    o4 = "getDesc";
                    ((Object[]) o3)[i6] = o4;
                    block = 27; continue;
                case 24:
                    o4 = "getJavaKeywordName";
                    ((Object[]) o3)[i6] = o4;
                    block = 27; continue;
                case 25:
                    o4 = "getPrimitiveType";
                    ((Object[]) o3)[i6] = o4;
                    block = 27; continue;
                case 26:
                    ((Object[]) o3)[i6] = o5;
                case 27:
                    switch (arg1) {
                        case 1: block = 31; continue;
                        case 2: block = 32; continue;
                        case 3: block = 31; continue;
                        case 4: block = 32; continue;
                        case 5: block = 30; continue;
                        case 6: block = 29; continue;
                        case 7: block = 29; continue;
                        case 8: block = 29; continue;
                        case 9: block = 29; continue;
                        case 10: block = 32; continue;
                        case 11: block = 32; continue;
                        case 12: block = 32; continue;
                        case 13: block = 32; continue;
                    }
                case 28:
                    o4 = "isWrapperClassName";
                    ((Object[]) o3)[i1] = o4;
                    block = 32; continue;
                case 29:
                    o4 = "<init>";
                    ((Object[]) o3)[i1] = o4;
                    block = 32; continue;
                case 30:
                    o4 = "getByDesc";
                    ((Object[]) o3)[i1] = o4;
                    block = 32; continue;
                case 31:
                    ((Object[]) o3)[i1] = o5;
                case 32:
                    o2 = api.java.lang.String.format(o2, o3);
                    if (arg1 == i1) { block = 36; continue; }
                case 33:
                    if (arg1 == i0) { block = 36; continue; }
                case 34:
                    switch (arg1) {
                        case 10: block = 36; continue;
                        case 11: block = 36; continue;
                        case 12: block = 36; continue;
                        case 13: block = 36; continue;
                    }
                case 35:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o2);
                    block = 37; continue;
                case 36:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o2);
                case 37:
                    throw (Throwable) oA0;
            }
        }
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null, o19 = null, o20 = null, o21 = null;
        int i1 = 0, i2 = 0, i10 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = api.r8.JvmPrimitiveType.$allocate();
                    o3 = api.G7.PrimitiveType.BOOLEAN;
                    o5 = "Z";
                    o6 = "java.lang.Boolean";
                    o1 = "BOOLEAN";
                    i2 = 0;
                    o2 = null;
                    o4 = "boolean";
                    o0 = o7;
                    ((api.r8.JvmPrimitiveType) o0).$init(o1, i2, o3, o4, o5, o6);
                    api.r8.JvmPrimitiveType.BOOLEAN = o7;
                    o1 = api.r8.JvmPrimitiveType.$allocate();
                    o11 = api.G7.PrimitiveType.CHAR;
                    o13 = "C";
                    o14 = "java.lang.Character";
                    o9 = "CHAR";
                    i10 = 1;
                    o12 = "char";
                    o8 = o1;
                    ((api.r8.JvmPrimitiveType) o8).$init(o9, i10, o11, o12, o13, o14);
                    api.r8.JvmPrimitiveType.CHAR = o1;
                    o2 = api.r8.JvmPrimitiveType.$allocate();
                    o18 = api.G7.PrimitiveType.BYTE;
                    o20 = "B";
                    o21 = "java.lang.Byte";
                    o16 = "BYTE";
                    i17 = 2;
                    o19 = "byte";
                    o15 = o2;
                    ((api.r8.JvmPrimitiveType) o15).$init(o16, i17, o18, o19, o20, o21);
                    api.r8.JvmPrimitiveType.BYTE = o2;
                    o3 = api.r8.JvmPrimitiveType.$allocate();
                    o11 = api.G7.PrimitiveType.SHORT;
                    o13 = "S";
                    o14 = "java.lang.Short";
                    o9 = "SHORT";
                    i10 = 3;
                    o12 = "short";
                    o8 = o3;
                    ((api.r8.JvmPrimitiveType) o8).$init(o9, i10, o11, o12, o13, o14);
                    api.r8.JvmPrimitiveType.SHORT = o3;
                    o4 = api.r8.JvmPrimitiveType.$allocate();
                    o18 = api.G7.PrimitiveType.INT;
                    o20 = "I";
                    o21 = "java.lang.Integer";
                    o16 = "INT";
                    i17 = 4;
                    o19 = "int";
                    o15 = o4;
                    ((api.r8.JvmPrimitiveType) o15).$init(o16, i17, o18, o19, o20, o21);
                    api.r8.JvmPrimitiveType.INT = o4;
                    o5 = api.r8.JvmPrimitiveType.$allocate();
                    o11 = api.G7.PrimitiveType.FLOAT;
                    o13 = "F";
                    o14 = "java.lang.Float";
                    o9 = "FLOAT";
                    i10 = 5;
                    o12 = "float";
                    o8 = o5;
                    ((api.r8.JvmPrimitiveType) o8).$init(o9, i10, o11, o12, o13, o14);
                    api.r8.JvmPrimitiveType.FLOAT = o5;
                    o6 = api.r8.JvmPrimitiveType.$allocate();
                    o18 = api.G7.PrimitiveType.LONG;
                    o20 = "J";
                    o21 = "java.lang.Long";
                    o16 = "LONG";
                    i17 = 6;
                    o19 = "long";
                    o15 = o6;
                    ((api.r8.JvmPrimitiveType) o15).$init(o16, i17, o18, o19, o20, o21);
                    api.r8.JvmPrimitiveType.LONG = o6;
                    o15 = api.r8.JvmPrimitiveType.$allocate();
                    o11 = api.G7.PrimitiveType.DOUBLE;
                    o13 = "D";
                    o14 = "java.lang.Double";
                    o9 = "DOUBLE";
                    i10 = 7;
                    o12 = "double";
                    o8 = o15;
                    ((api.r8.JvmPrimitiveType) o8).$init(o9, i10, o11, o12, o13, o14);
                    api.r8.JvmPrimitiveType.DOUBLE = o15;
                    o7 = o15;
                    o0 = new api.r8.JvmPrimitiveType[] {(api.r8.JvmPrimitiveType) o0, (api.r8.JvmPrimitiveType) o1, (api.r8.JvmPrimitiveType) o2, (api.r8.JvmPrimitiveType) o3, (api.r8.JvmPrimitiveType) o4, (api.r8.JvmPrimitiveType) o5, (api.r8.JvmPrimitiveType) o6, (api.r8.JvmPrimitiveType) o7};
                    api.r8.JvmPrimitiveType.$VALUES = o0;
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    api.r8.JvmPrimitiveType.WRAPPERS_CLASS_NAMES = o0;
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    api.r8.JvmPrimitiveType.TYPE_BY_NAME = o0;
                    o0 = api.java.util.EnumMap.$allocate();
                    o1 = api.G7.PrimitiveType.class;
                    ((api.java.util.EnumMap) o0).$init(o1);
                    api.r8.JvmPrimitiveType.TYPE_BY_PRIMITIVE_TYPE = o0;
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    api.r8.JvmPrimitiveType.TYPE_BY_DESC = o0;
                    o0 = api.r8.JvmPrimitiveType.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    o4 = api.r8.JvmPrimitiveType.WRAPPERS_CLASS_NAMES;
                    o5 = ((api.r8.JvmPrimitiveType) o3).getWrapperFqName();
                    ((api.java.util.Set) o4).add(o5);
                    o4 = api.r8.JvmPrimitiveType.TYPE_BY_NAME;
                    o5 = ((api.r8.JvmPrimitiveType) o3).getJavaKeywordName();
                    ((api.java.util.Map) o4).put(o5, o3);
                    o4 = api.r8.JvmPrimitiveType.TYPE_BY_PRIMITIVE_TYPE;
                    o5 = ((api.r8.JvmPrimitiveType) o3).getPrimitiveType();
                    ((api.java.util.Map) o4).put(o5, o3);
                    o4 = api.r8.JvmPrimitiveType.TYPE_BY_DESC;
                    o5 = ((api.r8.JvmPrimitiveType) o3).getDesc();
                    ((api.java.util.Map) o4).put(o5, o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;ILG7/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    i0 = 6;
                    api.r8.JvmPrimitiveType.$$$reportNull$$$0(i0);
                case 2:
                    if (arg4 != null) { block = 4; continue; }
                case 3:
                    i0 = 7;
                    api.r8.JvmPrimitiveType.$$$reportNull$$$0(i0);
                case 4:
                    if (arg5 != null) { block = 6; continue; }
                case 5:
                    i0 = 8;
                    api.r8.JvmPrimitiveType.$$$reportNull$$$0(i0);
                case 6:
                    if (arg6 != null) { block = 8; continue; }
                case 7:
                    i0 = 9;
                    api.r8.JvmPrimitiveType.$$$reportNull$$$0(i0);
                case 8:
                    ((api.java.lang.Enum) self).$init(arg1, arg2);
                    ((api.r8.JvmPrimitiveType) self).primitiveType = arg3;
                    ((api.r8.JvmPrimitiveType) self).name = arg4;
                    ((api.r8.JvmPrimitiveType) self).desc = arg5;
                    arg1 = api.i8.FqName.$allocate();
                    ((api.i8.FqName) arg1).$init(arg6);
                    ((api.r8.JvmPrimitiveType) self).wrapperFqName = arg1;
                    return;
            }
        }
    }

    /** get(LG7/i;)Lr8/e; */
    public static Object get(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    api.r8.JvmPrimitiveType.$$$reportNull$$$0(i0);
                case 2:
                    o0 = api.r8.JvmPrimitiveType.TYPE_BY_PRIMITIVE_TYPE;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.r8.JvmPrimitiveType.class);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 4;
                    api.r8.JvmPrimitiveType.$$$reportNull$$$0(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** get(Ljava/lang/String;)Lr8/e; */
    public static Object get$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    api.r8.JvmPrimitiveType.$$$reportNull$$$0(i0);
                case 2:
                    o0 = api.r8.JvmPrimitiveType.TYPE_BY_NAME;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.r8.JvmPrimitiveType.class);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Non-primitive type name passed: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.AssertionError) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lr8/e; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.r8.JvmPrimitiveType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.r8.JvmPrimitiveType.class);
        return arg1;
    }

    /** values()[Lr8/e; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.r8.JvmPrimitiveType.$VALUES;
        o0 = ((api.arrays.api_r8_e$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.r8.JvmPrimitiveType[].class);
        return o0;
    }

    /** getDesc()Ljava/lang/String; */
    public static Object getDesc(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r8.JvmPrimitiveType) self).desc;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 12;
                    api.r8.JvmPrimitiveType.$$$reportNull$$$0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** getJavaKeywordName()Ljava/lang/String; */
    public static Object getJavaKeywordName(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r8.JvmPrimitiveType) self).name;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 11;
                    api.r8.JvmPrimitiveType.$$$reportNull$$$0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** getPrimitiveType()LG7/i; */
    public static Object getPrimitiveType(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r8.JvmPrimitiveType) self).primitiveType;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 10;
                    api.r8.JvmPrimitiveType.$$$reportNull$$$0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** getWrapperFqName()Li8/c; */
    public static Object getWrapperFqName(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r8.JvmPrimitiveType) self).wrapperFqName;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 13;
                    api.r8.JvmPrimitiveType.$$$reportNull$$$0(i1);
                case 2:
                    return o0;
            }
        }
    }
}
