package lowered.O6;

/** O6.i */
public final class i {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [LO6/i; */
    public static Object[] $VALUES;
    /** LO6/i; */
    public static Object BOOLEAN;
    /** LO6/i; */
    public static Object BYTE;
    /** LO6/i; */
    public static Object CHAR;
    /** LO6/i$a; */
    public static Object Companion;
    /** LO6/i; */
    public static Object DOUBLE;
    /** LO6/i; */
    public static Object FLOAT;
    /** LO6/i; */
    public static Object INT;
    /** LO6/i; */
    public static Object LONG;
    /** Ljava/util/Set; */
    public static Object NUMBER_TYPES;
    /** LO6/i; */
    public static Object SHORT;
    /** Lm6/g; */
    public Object arrayTypeFqName$delegate;
    /** Lq7/f; */
    public Object arrayTypeName;
    /** Lm6/g; */
    public Object typeFqName$delegate;
    /** Lq7/f; */
    public Object typeName;

    /** $values()[LO6/i; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = api.O6.i.BOOLEAN;
        o1 = api.O6.i.CHAR;
        o2 = api.O6.i.BYTE;
        o3 = api.O6.i.SHORT;
        o4 = api.O6.i.INT;
        o5 = api.O6.i.FLOAT;
        o6 = api.O6.i.LONG;
        o7 = api.O6.i.DOUBLE;
        o0 = new api.O6.i[] {(api.O6.i) o0, (api.O6.i) o1, (api.O6.i) o2, (api.O6.i) o3, (api.O6.i) o4, (api.O6.i) o5, (api.O6.i) o6, (api.O6.i) o7};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0;
        o0 = api.O6.i.$allocate();
        i1 = 0;
        o1 = null;
        o2 = "Boolean";
        o3 = "BOOLEAN";
        ((api.O6.i) o0).$init(o3, i1, o2);
        api.O6.i.BOOLEAN = o0;
        o4 = api.O6.i.$allocate();
        i0 = 1;
        o1 = "Char";
        o2 = "CHAR";
        ((api.O6.i) o4).$init(o2, i0, o1);
        api.O6.i.CHAR = o4;
        o5 = api.O6.i.$allocate();
        i0 = 2;
        o1 = "Byte";
        o2 = "BYTE";
        ((api.O6.i) o5).$init(o2, i0, o1);
        api.O6.i.BYTE = o5;
        o6 = api.O6.i.$allocate();
        i0 = 3;
        o1 = "Short";
        o2 = "SHORT";
        ((api.O6.i) o6).$init(o2, i0, o1);
        api.O6.i.SHORT = o6;
        o7 = api.O6.i.$allocate();
        i0 = 4;
        o1 = "Int";
        o2 = "INT";
        ((api.O6.i) o7).$init(o2, i0, o1);
        api.O6.i.INT = o7;
        o8 = api.O6.i.$allocate();
        i0 = 5;
        o1 = "Float";
        o2 = "FLOAT";
        ((api.O6.i) o8).$init(o2, i0, o1);
        api.O6.i.FLOAT = o8;
        o9 = api.O6.i.$allocate();
        i0 = 6;
        o1 = "Long";
        o2 = "LONG";
        ((api.O6.i) o9).$init(o2, i0, o1);
        api.O6.i.LONG = o9;
        o10 = api.O6.i.$allocate();
        i0 = 7;
        o1 = "Double";
        o2 = "DOUBLE";
        ((api.O6.i) o10).$init(o2, i0, o1);
        api.O6.i.DOUBLE = o10;
        o0 = api.O6.i.$values();
        api.O6.i.$VALUES = o0;
        o0 = api.u6.b.a(o0);
        api.O6.i.$ENTRIES = o0;
        o0 = api.O6.i$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.O6.i$a) o0).$init(o1);
        api.O6.i.Companion = o0;
        o0 = new api.O6.i[] {(api.O6.i) o4, (api.O6.i) o5, (api.O6.i) o6, (api.O6.i) o7, (api.O6.i) o8, (api.O6.i) o9, (api.O6.i) o10};
        o0 = api.n6.V.i(o0);
        api.O6.i.NUMBER_TYPES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        arg1 = api.q7.f.j(arg3);
        oA2 = "identifier(...)";
        api.kotlin.jvm.internal.p.e(arg1, oA2);
        ((api.O6.i) self).typeName = arg1;
        arg1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) arg1).$init();
        ((api.java.lang.StringBuilder) arg1).append(arg3);
        arg3 = "Array";
        ((api.java.lang.StringBuilder) arg1).append(arg3);
        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
        arg1 = api.q7.f.j(arg1);
        api.kotlin.jvm.internal.p.e(arg1, oA2);
        ((api.O6.i) self).arrayTypeName = arg1;
        arg1 = api.m6.k.PUBLICATION;
        oA2 = api.O6.i$c.$allocate();
        ((api.O6.i$c) oA2).$init(self);
        oA2 = api.m6.h.b(arg1, oA2);
        ((api.O6.i) self).typeFqName$delegate = oA2;
        oA2 = api.O6.i$b.$allocate();
        ((api.O6.i$b) oA2).$init(self);
        arg1 = api.m6.h.b(arg1, oA2);
        ((api.O6.i) self).arrayTypeFqName$delegate = arg1;
        return;
    }

    /** valueOf(Ljava/lang/String;)LO6/i; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.O6.i.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.O6.i.class);
        return arg1;
    }

    /** values()[LO6/i; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.O6.i.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.O6.i[].class);
        return o0;
    }

    /** getArrayTypeFqName()Lq7/c; */
    public static Object getArrayTypeFqName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O6.i) self).arrayTypeFqName$delegate;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.q7.c.class);
        return o0;
    }

    /** getArrayTypeName()Lq7/f; */
    public static Object getArrayTypeName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O6.i) self).arrayTypeName;
        return o0;
    }

    /** getTypeFqName()Lq7/c; */
    public static Object getTypeFqName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O6.i) self).typeFqName$delegate;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.q7.c.class);
        return o0;
    }

    /** getTypeName()Lq7/f; */
    public static Object getTypeName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O6.i) self).typeName;
        return o0;
    }
}
