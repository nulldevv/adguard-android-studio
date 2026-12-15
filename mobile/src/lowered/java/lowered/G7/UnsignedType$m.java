package lowered.G7;

/** UnsignedType.kt (G7.m) */
public final class UnsignedType$m {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [LG7/m; */
    public static Object[] $VALUES;
    /** LG7/m; */
    public static Object UBYTEARRAY;
    /** LG7/m; */
    public static Object UINTARRAY;
    /** LG7/m; */
    public static Object ULONGARRAY;
    /** LG7/m; */
    public static Object USHORTARRAY;
    /** Li8/b; */
    public Object classId;
    /** Li8/f; */
    public Object typeName;

    /** $values()[LG7/m; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.G7.UnsignedType$m.UBYTEARRAY;
        o1 = api.G7.UnsignedType$m.USHORTARRAY;
        o2 = api.G7.UnsignedType$m.UINTARRAY;
        o3 = api.G7.UnsignedType$m.ULONGARRAY;
        o0 = new api.G7.UnsignedType$m[] {(api.G7.UnsignedType$m) o0, (api.G7.UnsignedType$m) o1, (api.G7.UnsignedType$m) o2, (api.G7.UnsignedType$m) o3};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        o0 = api.G7.UnsignedType$m.$allocate();
        o1 = "kotlin/UByteArray";
        o1 = api.i8.ClassId.e(o1);
        o2 = "fromString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o3 = "UBYTEARRAY";
        i4 = 0;
        o4 = null;
        ((api.G7.UnsignedType$m) o0).$init(o3, i4, o1);
        api.G7.UnsignedType$m.UBYTEARRAY = o0;
        o0 = api.G7.UnsignedType$m.$allocate();
        o1 = "kotlin/UShortArray";
        o1 = api.i8.ClassId.e(o1);
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o3 = "USHORTARRAY";
        i4 = 1;
        ((api.G7.UnsignedType$m) o0).$init(o3, i4, o1);
        api.G7.UnsignedType$m.USHORTARRAY = o0;
        o0 = api.G7.UnsignedType$m.$allocate();
        o1 = "kotlin/UIntArray";
        o1 = api.i8.ClassId.e(o1);
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o3 = "UINTARRAY";
        i4 = 2;
        ((api.G7.UnsignedType$m) o0).$init(o3, i4, o1);
        api.G7.UnsignedType$m.UINTARRAY = o0;
        o0 = api.G7.UnsignedType$m.$allocate();
        o1 = "kotlin/ULongArray";
        o1 = api.i8.ClassId.e(o1);
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = "ULONGARRAY";
        i3 = 3;
        ((api.G7.UnsignedType$m) o0).$init(o2, i3, o1);
        api.G7.UnsignedType$m.ULONGARRAY = o0;
        o0 = api.G7.UnsignedType$m.$values();
        api.G7.UnsignedType$m.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.G7.UnsignedType$m.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILi8/b;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.G7.UnsignedType$m) self).classId = arg3;
        arg1 = ((api.i8.ClassId) arg3).j();
        oA2 = "getShortClassName(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, oA2);
        ((api.G7.UnsignedType$m) self).typeName = arg1;
        return;
    }

    /** valueOf(Ljava/lang/String;)LG7/m; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.G7.UnsignedType$m.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.G7.UnsignedType$m.class);
        return arg1;
    }

    /** values()[LG7/m; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.G7.UnsignedType$m.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.G7.UnsignedType$m[].class);
        return o0;
    }

    /** getTypeName()Li8/f; */
    public static Object getTypeName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.UnsignedType$m) self).typeName;
        return o0;
    }
}
