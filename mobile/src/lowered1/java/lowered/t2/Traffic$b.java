package lowered.t2;

/** Traffic.kt (t2.c$b) */
public final class Traffic$b {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Lt2/c$b; */
    public static Object[] $VALUES;
    /** Lt2/c$b; */
    public static Object GB;
    /** Lt2/c$b; */
    public static Object KB;
    /** Lt2/c$b; */
    public static Object MB;
    public int placeholderId;

    /** $values()[Lt2/c$b; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.t2.Traffic$b.KB;
        o1 = api.t2.Traffic$b.MB;
        o2 = api.t2.Traffic$b.GB;
        o0 = new api.t2.Traffic$b[] {(api.t2.Traffic$b) o0, (api.t2.Traffic$b) o1, (api.t2.Traffic$b) o2};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.t2.Traffic$b.$allocate();
        i1 = 0;
        o1 = null;
        i2 = api.e.l.oD;
        o3 = "KB";
        ((api.t2.Traffic$b) o0).$init(o3, i1, i2);
        api.t2.Traffic$b.KB = o0;
        o0 = api.t2.Traffic$b.$allocate();
        i1 = 1;
        i2 = api.e.l.pD;
        o3 = "MB";
        ((api.t2.Traffic$b) o0).$init(o3, i1, i2);
        api.t2.Traffic$b.MB = o0;
        o0 = api.t2.Traffic$b.$allocate();
        i1 = 2;
        i2 = api.e.l.nD;
        o3 = "GB";
        ((api.t2.Traffic$b) o0).$init(o3, i1, i2);
        api.t2.Traffic$b.GB = o0;
        o0 = api.t2.Traffic$b.$values();
        api.t2.Traffic$b.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.t2.Traffic$b.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.t2.Traffic$b) self).placeholderId = arg3;
        return;
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.t2.Traffic$b.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lt2/c$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.t2.Traffic$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.t2.Traffic$b.class);
        return arg1;
    }

    /** values()[Lt2/c$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.t2.Traffic$b.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.t2.Traffic$b[].class);
        return o0;
    }

    /** getPlaceholderId()I */
    public static int getPlaceholderId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.t2.Traffic$b) self).placeholderId;
        return i0;
    }
}
