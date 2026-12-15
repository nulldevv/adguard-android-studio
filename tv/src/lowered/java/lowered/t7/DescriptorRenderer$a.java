package lowered.t7;

/** DescriptorRenderer.kt (t7.a) */
public final class DescriptorRenderer$a {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [Lt7/a; */
    public static Object[] $VALUES;
    /** Lt7/a; */
    public static Object ALWAYS_PARENTHESIZED;
    /** Lt7/a; */
    public static Object NO_ARGUMENTS;
    /** Lt7/a; */
    public static Object UNLESS_EMPTY;
    public boolean includeAnnotationArguments;
    public boolean includeEmptyAnnotationArguments;

    /** $values()[Lt7/a; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.t7.DescriptorRenderer$a.NO_ARGUMENTS;
        o1 = api.t7.DescriptorRenderer$a.UNLESS_EMPTY;
        o2 = api.t7.DescriptorRenderer$a.ALWAYS_PARENTHESIZED;
        o0 = new api.t7.DescriptorRenderer$a[] {(api.t7.DescriptorRenderer$a) o0, (api.t7.DescriptorRenderer$a) o1, (api.t7.DescriptorRenderer$a) o2};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null, o14 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        o7 = api.t7.DescriptorRenderer$a.$allocate();
        i5 = 3;
        i6 = 0;
        o6 = null;
        o1 = "NO_ARGUMENTS";
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = o7;
        ((api.t7.DescriptorRenderer$a) o0).$init(o1, i2, i3, i4, i5, o6);
        api.t7.DescriptorRenderer$a.NO_ARGUMENTS = o7;
        o0 = api.t7.DescriptorRenderer$a.$allocate();
        i13 = 2;
        i14 = 0;
        o14 = null;
        o9 = "UNLESS_EMPTY";
        i10 = 1;
        i11 = 1;
        i12 = 0;
        o12 = null;
        o8 = o0;
        ((api.t7.DescriptorRenderer$a) o8).$init(o9, i10, i11, i12, i13, o14);
        api.t7.DescriptorRenderer$a.UNLESS_EMPTY = o0;
        o0 = api.t7.DescriptorRenderer$a.$allocate();
        i1 = 2;
        i2 = 1;
        o3 = "ALWAYS_PARENTHESIZED";
        ((api.t7.DescriptorRenderer$a) o0).$init(o3, i1, i2, i2);
        api.t7.DescriptorRenderer$a.ALWAYS_PARENTHESIZED = o0;
        o0 = api.t7.DescriptorRenderer$a.$values();
        api.t7.DescriptorRenderer$a.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.t7.DescriptorRenderer$a.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;IZZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.t7.DescriptorRenderer$a) self).includeAnnotationArguments = arg3;
        ((api.t7.DescriptorRenderer$a) self).includeEmptyAnnotationArguments = arg4;
        return;
    }

    /** <init>(Ljava/lang/String;IZZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg3 = i0;
                case 2:
                    arg5 = arg5 & 2;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = i0;
                case 4:
                    ((api.t7.DescriptorRenderer$a) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lt7/a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.t7.DescriptorRenderer$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.t7.DescriptorRenderer$a.class);
        return arg1;
    }

    /** values()[Lt7/a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.t7.DescriptorRenderer$a.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.t7.DescriptorRenderer$a[].class);
        return o0;
    }

    /** getIncludeAnnotationArguments()Z */
    public static int getIncludeAnnotationArguments(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.t7.DescriptorRenderer$a) self).includeAnnotationArguments;
        return i0;
    }

    /** getIncludeEmptyAnnotationArguments()Z */
    public static int getIncludeEmptyAnnotationArguments(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.t7.DescriptorRenderer$a) self).includeEmptyAnnotationArguments;
        return i0;
    }
}
