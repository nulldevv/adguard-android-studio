package lowered.O6;

/** UnsignedType.kt (O6.m) */
public final class UnsignedType$m {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [LO6/m; */
    public static Object[] $VALUES;
    /** LO6/m; */
    public static Object UBYTEARRAY;
    /** LO6/m; */
    public static Object UINTARRAY;
    /** LO6/m; */
    public static Object ULONGARRAY;
    /** LO6/m; */
    public static Object USHORTARRAY;
    /** Lq7/b; */
    public Object classId;
    /** Lq7/f; */
    public Object typeName;

    /** $values()[LO6/m; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.O6.UnsignedType$m.UBYTEARRAY;
        o1 = api.O6.UnsignedType$m.USHORTARRAY;
        o2 = api.O6.UnsignedType$m.UINTARRAY;
        o3 = api.O6.UnsignedType$m.ULONGARRAY;
        o0 = new api.O6.UnsignedType$m[] {(api.O6.UnsignedType$m) o0, (api.O6.UnsignedType$m) o1, (api.O6.UnsignedType$m) o2, (api.O6.UnsignedType$m) o3};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        o0 = api.O6.UnsignedType$m.$allocate();
        o1 = "kotlin/UByteArray";
        o1 = api.q7.ClassId.e(o1);
        o2 = "fromString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o3 = "UBYTEARRAY";
        i4 = 0;
        o4 = null;
        ((api.O6.UnsignedType$m) o0).$init(o3, i4, o1);
        api.O6.UnsignedType$m.UBYTEARRAY = o0;
        o0 = api.O6.UnsignedType$m.$allocate();
        o1 = "kotlin/UShortArray";
        o1 = api.q7.ClassId.e(o1);
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o3 = "USHORTARRAY";
        i4 = 1;
        ((api.O6.UnsignedType$m) o0).$init(o3, i4, o1);
        api.O6.UnsignedType$m.USHORTARRAY = o0;
        o0 = api.O6.UnsignedType$m.$allocate();
        o1 = "kotlin/UIntArray";
        o1 = api.q7.ClassId.e(o1);
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o3 = "UINTARRAY";
        i4 = 2;
        ((api.O6.UnsignedType$m) o0).$init(o3, i4, o1);
        api.O6.UnsignedType$m.UINTARRAY = o0;
        o0 = api.O6.UnsignedType$m.$allocate();
        o1 = "kotlin/ULongArray";
        o1 = api.q7.ClassId.e(o1);
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o2 = "ULONGARRAY";
        i3 = 3;
        ((api.O6.UnsignedType$m) o0).$init(o2, i3, o1);
        api.O6.UnsignedType$m.ULONGARRAY = o0;
        o0 = api.O6.UnsignedType$m.$values();
        api.O6.UnsignedType$m.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.O6.UnsignedType$m.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILq7/b;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.O6.UnsignedType$m) self).classId = arg3;
        arg1 = ((api.q7.ClassId) arg3).j();
        oA2 = "getShortClassName(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, oA2);
        ((api.O6.UnsignedType$m) self).typeName = arg1;
        return;
    }

    /** valueOf(Ljava/lang/String;)LO6/m; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.O6.UnsignedType$m.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.O6.UnsignedType$m.class);
        return arg1;
    }

    /** values()[LO6/m; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.O6.UnsignedType$m.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.O6.UnsignedType$m[].class);
        return o0;
    }

    /** getTypeName()Lq7/f; */
    public static Object getTypeName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O6.UnsignedType$m) self).typeName;
        return o0;
    }
}
