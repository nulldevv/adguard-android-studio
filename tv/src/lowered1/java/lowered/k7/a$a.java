package lowered.k7;

/** k7.a$a */
public final class a$a {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [Lk7/a$a; */
    public static Object[] $VALUES;
    /** Lk7/a$a; */
    public static Object CLASS;
    /** Lk7/a$a$a; */
    public static Object Companion;
    /** Lk7/a$a; */
    public static Object FILE_FACADE;
    /** Lk7/a$a; */
    public static Object MULTIFILE_CLASS;
    /** Lk7/a$a; */
    public static Object MULTIFILE_CLASS_PART;
    /** Lk7/a$a; */
    public static Object SYNTHETIC_CLASS;
    /** Lk7/a$a; */
    public static Object UNKNOWN;
    /** Ljava/util/Map; */
    public static Object entryById;
    public int id;

    /** $values()[Lk7/a$a; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = api.k7.a$a.UNKNOWN;
        o1 = api.k7.a$a.CLASS;
        o2 = api.k7.a$a.FILE_FACADE;
        o3 = api.k7.a$a.SYNTHETIC_CLASS;
        o4 = api.k7.a$a.MULTIFILE_CLASS;
        o5 = api.k7.a$a.MULTIFILE_CLASS_PART;
        o0 = new api.k7.a$a[] {(api.k7.a$a) o0, (api.k7.a$a) o1, (api.k7.a$a) o2, (api.k7.a$a) o3, (api.k7.a$a) o4, (api.k7.a$a) o5};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k7.a$a.$allocate();
                    o1 = "UNKNOWN";
                    i2 = 0;
                    o2 = null;
                    ((api.k7.a$a) o0).$init(o1, i2, i2);
                    api.k7.a$a.UNKNOWN = o0;
                    o0 = api.k7.a$a.$allocate();
                    o1 = "CLASS";
                    i3 = 1;
                    ((api.k7.a$a) o0).$init(o1, i3, i3);
                    api.k7.a$a.CLASS = o0;
                    o0 = api.k7.a$a.$allocate();
                    o1 = "FILE_FACADE";
                    i3 = 2;
                    ((api.k7.a$a) o0).$init(o1, i3, i3);
                    api.k7.a$a.FILE_FACADE = o0;
                    o0 = api.k7.a$a.$allocate();
                    o1 = "SYNTHETIC_CLASS";
                    i3 = 3;
                    ((api.k7.a$a) o0).$init(o1, i3, i3);
                    api.k7.a$a.SYNTHETIC_CLASS = o0;
                    o0 = api.k7.a$a.$allocate();
                    o1 = "MULTIFILE_CLASS";
                    i3 = 4;
                    ((api.k7.a$a) o0).$init(o1, i3, i3);
                    api.k7.a$a.MULTIFILE_CLASS = o0;
                    o0 = api.k7.a$a.$allocate();
                    o1 = "MULTIFILE_CLASS_PART";
                    i3 = 5;
                    ((api.k7.a$a) o0).$init(o1, i3, i3);
                    api.k7.a$a.MULTIFILE_CLASS_PART = o0;
                    o0 = api.k7.a$a.$values();
                    api.k7.a$a.$VALUES = o0;
                    o0 = api.u6.b.a(o0);
                    api.k7.a$a.$ENTRIES = o0;
                    o0 = api.k7.a$a$a.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.k7.a$a$a) o0).$init(o1);
                    api.k7.a$a.Companion = o0;
                    o0 = api.k7.a$a.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = api.n6.L.d(i1);
                    i3 = 16;
                    i1 = api.H6.l.c(i1, i3);
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o3).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i2];
                    i5 = ((api.k7.a$a) o4).id;
                    o5 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.Map) o3).put(o5, o4);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    api.k7.a$a.entryById = o3;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.k7.a$a) self).id = arg3;
        return;
    }

    /** access$getEntryById$cp()Ljava/util/Map; */
    public static Object access$getEntryById$cp() throws Throwable {
        Object o0 = null;
        o0 = api.k7.a$a.entryById;
        return o0;
    }

    /** getById(I)Lk7/a$a; */
    public static Object getById(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.k7.a$a.Companion;
        oA0 = ((api.k7.a$a$a) o0).a(arg1);
        return oA0;
    }

    /** valueOf(Ljava/lang/String;)Lk7/a$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.k7.a$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.k7.a$a.class);
        return arg1;
    }

    /** values()[Lk7/a$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.k7.a$a.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.k7.a$a[].class);
        return o0;
    }
}
