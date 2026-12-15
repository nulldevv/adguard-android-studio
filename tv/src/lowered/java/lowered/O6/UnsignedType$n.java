package lowered.O6;

/** UnsignedType.kt (O6.n) */
public final class UnsignedType$n {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [LO6/n; */
    public static Object[] $VALUES;
    /** LO6/n; */
    public static Object UBYTE;
    /** LO6/n; */
    public static Object UINT;
    /** LO6/n; */
    public static Object ULONG;
    /** LO6/n; */
    public static Object USHORT;
    /** Lq7/b; */
    public Object arrayClassId;
    /** Lq7/b; */
    public Object classId;
    /** Lq7/f; */
    public Object typeName;

    /** $values()[LO6/n; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.O6.UnsignedType$n.UBYTE;
        o1 = api.O6.UnsignedType$n.USHORT;
        o2 = api.O6.UnsignedType$n.UINT;
        o3 = api.O6.UnsignedType$n.ULONG;
        o0 = new api.O6.UnsignedType$n[] {(api.O6.UnsignedType$n) o0, (api.O6.UnsignedType$n) o1, (api.O6.UnsignedType$n) o2, (api.O6.UnsignedType$n) o3};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        o0 = api.O6.UnsignedType$n.$allocate();
        o1 = "kotlin/UByte";
        o1 = api.q7.ClassId.e(o1);
        o2 = "fromString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o3 = "UBYTE";
        i4 = 0;
        o4 = null;
        ((api.O6.UnsignedType$n) o0).$init(o3, i4, o1);
        api.O6.UnsignedType$n.UBYTE = o0;
        o0 = api.O6.UnsignedType$n.$allocate();
        o1 = "kotlin/UShort";
        o1 = api.q7.ClassId.e(o1);
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o3 = "USHORT";
        i4 = 1;
        ((api.O6.UnsignedType$n) o0).$init(o3, i4, o1);
        api.O6.UnsignedType$n.USHORT = o0;
        o0 = api.O6.UnsignedType$n.$allocate();
        o1 = "kotlin/UInt";
        o1 = api.q7.ClassId.e(o1);
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o3 = "UINT";
        i4 = 2;
        ((api.O6.UnsignedType$n) o0).$init(o3, i4, o1);
        api.O6.UnsignedType$n.UINT = o0;
        o0 = api.O6.UnsignedType$n.$allocate();
        o1 = "kotlin/ULong";
        o1 = api.q7.ClassId.e(o1);
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o2 = "ULONG";
        i3 = 3;
        ((api.O6.UnsignedType$n) o0).$init(o2, i3, o1);
        api.O6.UnsignedType$n.ULONG = o0;
        o0 = api.O6.UnsignedType$n.$values();
        api.O6.UnsignedType$n.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.O6.UnsignedType$n.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILq7/b;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.O6.UnsignedType$n) self).classId = arg3;
        arg1 = ((api.q7.ClassId) arg3).j();
        oA2 = "getShortClassName(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, oA2);
        ((api.O6.UnsignedType$n) self).typeName = arg1;
        oA2 = api.q7.ClassId.$allocate();
        arg3 = ((api.q7.ClassId) arg3).h();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        arg1 = ((api.q7.Name) arg1).e();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = "Array";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        arg1 = api.q7.Name.j(arg1);
        ((api.q7.ClassId) oA2).$init(arg3, arg1);
        ((api.O6.UnsignedType$n) self).arrayClassId = oA2;
        return;
    }

    /** valueOf(Ljava/lang/String;)LO6/n; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.O6.UnsignedType$n.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.O6.UnsignedType$n.class);
        return arg1;
    }

    /** values()[LO6/n; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.O6.UnsignedType$n.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.O6.UnsignedType$n[].class);
        return o0;
    }

    /** getArrayClassId()Lq7/b; */
    public static Object getArrayClassId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O6.UnsignedType$n) self).arrayClassId;
        return o0;
    }

    /** getClassId()Lq7/b; */
    public static Object getClassId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O6.UnsignedType$n) self).classId;
        return o0;
    }

    /** getTypeName()Lq7/f; */
    public static Object getTypeName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O6.UnsignedType$n) self).typeName;
        return o0;
    }
}
