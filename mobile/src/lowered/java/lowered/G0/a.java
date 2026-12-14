package lowered.G0;

/** G0.a */
public abstract class a {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [LG0/a; */
    public static Object[] $VALUES;
    /** LG0/a; */
    public static Object AppConflict;
    /** LG0/a; */
    public static Object ApplicationUpdate;
    /** LG0/a; */
    public static Object Firewall;
    /** LG0/a; */
    public static Object License;
    /** LG0/a; */
    public static Object Media;
    /** LG0/a; */
    public static Object Protection;
    /** LS4/d; */
    public Object group;

    /** getDescriptionId()I */
    public abstract int getDescriptionId();

    /** getId()Ljava/lang/String; */
    public abstract String getId();

    /** getImportance()I */
    public abstract int getImportance();

    /** getNameId()I */
    public abstract int getNameId();

    /** $values()[LG0/a; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = api.G0.a.Protection;
        o1 = api.G0.a.ApplicationUpdate;
        o2 = api.G0.a.Firewall;
        o3 = api.G0.a.AppConflict;
        o4 = api.G0.a.Media;
        o5 = api.G0.a.License;
        o0 = new api.G0.a[] {(api.G0.a) o0, (api.G0.a) o1, (api.G0.a) o2, (api.G0.a) o3, (api.G0.a) o4, (api.G0.a) o5};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.G0.a$f.$allocate();
        o1 = "Protection";
        i2 = 0;
        o2 = null;
        ((api.G0.a$f) o0).$init(o1, i2);
        api.G0.a.Protection = o0;
        o0 = api.G0.a$b.$allocate();
        o1 = "ApplicationUpdate";
        i2 = 1;
        ((api.G0.a$b) o0).$init(o1, i2);
        api.G0.a.ApplicationUpdate = o0;
        o0 = api.G0.a$c.$allocate();
        o1 = "Firewall";
        i2 = 2;
        ((api.G0.a$c) o0).$init(o1, i2);
        api.G0.a.Firewall = o0;
        o0 = api.G0.a$a.$allocate();
        o1 = "AppConflict";
        i2 = 3;
        ((api.G0.a$a) o0).$init(o1, i2);
        api.G0.a.AppConflict = o0;
        o0 = api.G0.a$e.$allocate();
        o1 = "Media";
        i2 = 4;
        ((api.G0.a$e) o0).$init(o1, i2);
        api.G0.a.Media = o0;
        o0 = api.G0.a$d.$allocate();
        o1 = "License";
        i2 = 5;
        ((api.G0.a$d) o0).$init(o1, i2);
        api.G0.a.License = o0;
        o0 = api.G0.a.$values();
        api.G0.a.$VALUES = o0;
        o0 = api.m7.b.a(o0);
        api.G0.a.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILS4/d;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.G0.a) self).group = arg3;
        return;
    }

    /** <init>(Ljava/lang/String;ILS4/d;ILkotlin/jvm/internal/h;)V */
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
                    ((api.G0.a) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;ILS4/d;Lkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        ((api.G0.a) self).$init(arg1, arg2, arg3);
        return;
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.G0.a.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)LG0/a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.G0.a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.G0.a.class);
        return arg1;
    }

    /** values()[LG0/a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.G0.a.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.G0.a[].class);
        return o0;
    }

    /** getGroup()LS4/d; */
    public static Object getGroup(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G0.a) self).group;
        return o0;
    }

    /** getShowBadge()Z */
    public static int getShowBadge(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.S4.c$a.a(self);
        return i0;
    }
}
