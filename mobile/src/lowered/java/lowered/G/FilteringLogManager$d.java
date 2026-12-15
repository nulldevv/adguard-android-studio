package lowered.G;

/** FilteringLogManager.kt (G.n$d) */
public final class FilteringLogManager$d {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [LG/n$d; */
    public static Object[] $VALUES;
    /** LG/n$d; */
    public static Object Fail;
    /** LG/n$d; */
    public static Object Final;
    /** LG/n$d; */
    public static Object Success;
    public String fileName;
    /** Landroid/net/Uri; */
    public Object uri;

    /** $values()[LG/n$d; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.G.FilteringLogManager$d.Success;
        o1 = api.G.FilteringLogManager$d.Fail;
        o2 = api.G.FilteringLogManager$d.Final;
        o0 = new api.G.FilteringLogManager$d[] {(api.G.FilteringLogManager$d) o0, (api.G.FilteringLogManager$d) o1, (api.G.FilteringLogManager$d) o2};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o14 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        o7 = api.G.FilteringLogManager$d.$allocate();
        i5 = 3;
        i6 = 0;
        o6 = null;
        o1 = "Success";
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = o7;
        ((api.G.FilteringLogManager$d) o0).$init(o1, i2, o3, o4, i5, o6);
        api.G.FilteringLogManager$d.Success = o7;
        o0 = api.G.FilteringLogManager$d.$allocate();
        i13 = 3;
        i14 = 0;
        o14 = null;
        o9 = "Fail";
        i10 = 1;
        i11 = 0;
        o11 = null;
        i12 = 0;
        o12 = null;
        o8 = o0;
        ((api.G.FilteringLogManager$d) o8).$init(o9, i10, o11, o12, i13, o14);
        api.G.FilteringLogManager$d.Fail = o0;
        o0 = api.G.FilteringLogManager$d.$allocate();
        i6 = 3;
        i7 = 0;
        o7 = null;
        o2 = "Final";
        i3 = 2;
        i5 = 0;
        o5 = null;
        o1 = o0;
        ((api.G.FilteringLogManager$d) o1).$init(o2, i3, o4, o5, i6, o7);
        api.G.FilteringLogManager$d.Final = o0;
        o0 = api.G.FilteringLogManager$d.$values();
        api.G.FilteringLogManager$d.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.G.FilteringLogManager$d.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.G.FilteringLogManager$d) self).fileName = arg3;
        ((api.G.FilteringLogManager$d) self).uri = arg4;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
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
                    arg3 = o0;
                case 2:
                    arg5 = arg5 & 2;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = o0;
                case 4:
                    ((api.G.FilteringLogManager$d) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.G.FilteringLogManager$d.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)LG/n$d; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.G.FilteringLogManager$d.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.G.FilteringLogManager$d.class);
        return arg1;
    }

    /** values()[LG/n$d; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.G.FilteringLogManager$d.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.G.FilteringLogManager$d[].class);
        return o0;
    }

    /** getFileName()Ljava/lang/String; */
    public static Object getFileName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogManager$d) self).fileName;
        return o0;
    }

    /** getUri()Landroid/net/Uri; */
    public static Object getUri(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogManager$d) self).uri;
        return o0;
    }

    /** setFileName(Ljava/lang/String;)V */
    public static void setFileName(Object self, Object arg1) throws Throwable {
        ((api.G.FilteringLogManager$d) self).fileName = arg1;
        return;
    }

    /** setUri(Landroid/net/Uri;)V */
    public static void setUri(Object self, Object arg1) throws Throwable {
        ((api.G.FilteringLogManager$d) self).uri = arg1;
        return;
    }

    /** with(Ljava/lang/String;Landroid/net/Uri;)LG/n$d; */
    public static Object with(Object self, Object fileName, Object uri) throws Throwable {
        ((api.G.FilteringLogManager$d) self).fileName = fileName;
        ((api.G.FilteringLogManager$d) self).uri = uri;
        return self;
    }
}
