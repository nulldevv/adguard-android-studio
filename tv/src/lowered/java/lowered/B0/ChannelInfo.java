package lowered.B0;

/** ChannelInfo.kt (B0.a) */
public abstract class ChannelInfo {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [LB0/a; */
    public static Object[] $VALUES;
    /** LB0/a; */
    public static Object AppConflict;
    /** LB0/a; */
    public static Object ApplicationUpdate;
    /** LB0/a; */
    public static Object Firewall;
    /** LB0/a; */
    public static Object License;
    /** LB0/a; */
    public static Object Media;
    /** LB0/a; */
    public static Object Protection;
    /** LP3/d; */
    public Object group;

    /** getDescriptionId()I */
    public abstract int getDescriptionId();

    /** getId()Ljava/lang/String; */
    public abstract String getId();

    /** getImportance()I */
    public abstract int getImportance();

    /** getNameId()I */
    public abstract int getNameId();

    /** $values()[LB0/a; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = api.B0.ChannelInfo.Protection;
        o1 = api.B0.ChannelInfo.ApplicationUpdate;
        o2 = api.B0.ChannelInfo.Firewall;
        o3 = api.B0.ChannelInfo.AppConflict;
        o4 = api.B0.ChannelInfo.Media;
        o5 = api.B0.ChannelInfo.License;
        o0 = new api.B0.ChannelInfo[] {(api.B0.ChannelInfo) o0, (api.B0.ChannelInfo) o1, (api.B0.ChannelInfo) o2, (api.B0.ChannelInfo) o3, (api.B0.ChannelInfo) o4, (api.B0.ChannelInfo) o5};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.B0.ChannelInfo$f.$allocate();
        o1 = "Protection";
        i2 = 0;
        o2 = null;
        ((api.B0.ChannelInfo$f) o0).$init(o1, i2);
        api.B0.ChannelInfo.Protection = o0;
        o0 = api.B0.ChannelInfo$b.$allocate();
        o1 = "ApplicationUpdate";
        i2 = 1;
        ((api.B0.ChannelInfo$b) o0).$init(o1, i2);
        api.B0.ChannelInfo.ApplicationUpdate = o0;
        o0 = api.B0.ChannelInfo$c.$allocate();
        o1 = "Firewall";
        i2 = 2;
        ((api.B0.ChannelInfo$c) o0).$init(o1, i2);
        api.B0.ChannelInfo.Firewall = o0;
        o0 = api.B0.ChannelInfo$a.$allocate();
        o1 = "AppConflict";
        i2 = 3;
        ((api.B0.ChannelInfo$a) o0).$init(o1, i2);
        api.B0.ChannelInfo.AppConflict = o0;
        o0 = api.B0.ChannelInfo$e.$allocate();
        o1 = "Media";
        i2 = 4;
        ((api.B0.ChannelInfo$e) o0).$init(o1, i2);
        api.B0.ChannelInfo.Media = o0;
        o0 = api.B0.ChannelInfo$d.$allocate();
        o1 = "License";
        i2 = 5;
        ((api.B0.ChannelInfo$d) o0).$init(o1, i2);
        api.B0.ChannelInfo.License = o0;
        o0 = api.B0.ChannelInfo.$values();
        api.B0.ChannelInfo.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.B0.ChannelInfo.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILP3/d;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.B0.ChannelInfo) self).group = arg3;
        return;
    }

    /** <init>(Ljava/lang/String;ILP3/d;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 1;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg3 = null;
                case 2:
                    ((api.B0.ChannelInfo) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;ILP3/d;Lkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        ((api.B0.ChannelInfo) self).$init(arg1, arg2, arg3);
        return;
    }

    /** getEntries()Lu6/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.B0.ChannelInfo.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)LB0/a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.B0.ChannelInfo.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.B0.ChannelInfo.class);
        return arg1;
    }

    /** values()[LB0/a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.B0.ChannelInfo.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.B0.ChannelInfo[].class);
        return o0;
    }

    /** getGroup()LP3/d; */
    public static Object getGroup(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B0.ChannelInfo) self).group;
        return o0;
    }

    /** getShowBadge()Z */
    public static int getShowBadge(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.P3.ChannelInfo$a.a(self);
        return i0;
    }
}
