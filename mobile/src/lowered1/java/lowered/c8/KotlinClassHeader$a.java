package lowered.c8;

/** KotlinClassHeader.kt (c8.a$a) */
public final class KotlinClassHeader$a {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Lc8/a$a; */
    public static Object[] $VALUES;
    /** Lc8/a$a; */
    public static Object CLASS;
    /** Lc8/a$a$a; */
    public static Object Companion;
    /** Lc8/a$a; */
    public static Object FILE_FACADE;
    /** Lc8/a$a; */
    public static Object MULTIFILE_CLASS;
    /** Lc8/a$a; */
    public static Object MULTIFILE_CLASS_PART;
    /** Lc8/a$a; */
    public static Object SYNTHETIC_CLASS;
    /** Lc8/a$a; */
    public static Object UNKNOWN;
    /** Ljava/util/Map; */
    public static Object entryById;
    public int id;

    /** $values()[Lc8/a$a; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = api.c8.KotlinClassHeader$a.UNKNOWN;
        o1 = api.c8.KotlinClassHeader$a.CLASS;
        o2 = api.c8.KotlinClassHeader$a.FILE_FACADE;
        o3 = api.c8.KotlinClassHeader$a.SYNTHETIC_CLASS;
        o4 = api.c8.KotlinClassHeader$a.MULTIFILE_CLASS;
        o5 = api.c8.KotlinClassHeader$a.MULTIFILE_CLASS_PART;
        o0 = new api.c8.KotlinClassHeader$a[] {(api.c8.KotlinClassHeader$a) o0, (api.c8.KotlinClassHeader$a) o1, (api.c8.KotlinClassHeader$a) o2, (api.c8.KotlinClassHeader$a) o3, (api.c8.KotlinClassHeader$a) o4, (api.c8.KotlinClassHeader$a) o5};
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
                    o0 = api.c8.KotlinClassHeader$a.$allocate();
                    o1 = "UNKNOWN";
                    i2 = 0;
                    o2 = null;
                    ((api.c8.KotlinClassHeader$a) o0).$init(o1, i2, i2);
                    api.c8.KotlinClassHeader$a.UNKNOWN = o0;
                    o0 = api.c8.KotlinClassHeader$a.$allocate();
                    o1 = "CLASS";
                    i3 = 1;
                    ((api.c8.KotlinClassHeader$a) o0).$init(o1, i3, i3);
                    api.c8.KotlinClassHeader$a.CLASS = o0;
                    o0 = api.c8.KotlinClassHeader$a.$allocate();
                    o1 = "FILE_FACADE";
                    i3 = 2;
                    ((api.c8.KotlinClassHeader$a) o0).$init(o1, i3, i3);
                    api.c8.KotlinClassHeader$a.FILE_FACADE = o0;
                    o0 = api.c8.KotlinClassHeader$a.$allocate();
                    o1 = "SYNTHETIC_CLASS";
                    i3 = 3;
                    ((api.c8.KotlinClassHeader$a) o0).$init(o1, i3, i3);
                    api.c8.KotlinClassHeader$a.SYNTHETIC_CLASS = o0;
                    o0 = api.c8.KotlinClassHeader$a.$allocate();
                    o1 = "MULTIFILE_CLASS";
                    i3 = 4;
                    ((api.c8.KotlinClassHeader$a) o0).$init(o1, i3, i3);
                    api.c8.KotlinClassHeader$a.MULTIFILE_CLASS = o0;
                    o0 = api.c8.KotlinClassHeader$a.$allocate();
                    o1 = "MULTIFILE_CLASS_PART";
                    i3 = 5;
                    ((api.c8.KotlinClassHeader$a) o0).$init(o1, i3, i3);
                    api.c8.KotlinClassHeader$a.MULTIFILE_CLASS_PART = o0;
                    o0 = api.c8.KotlinClassHeader$a.$values();
                    api.c8.KotlinClassHeader$a.$VALUES = o0;
                    o0 = api.m7.EnumEntries$b.a(o0);
                    api.c8.KotlinClassHeader$a.$ENTRIES = o0;
                    o0 = api.c8.KotlinClassHeader$a$a.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.c8.KotlinClassHeader$a$a) o0).$init(o1);
                    api.c8.KotlinClassHeader$a.Companion = o0;
                    o0 = api.c8.KotlinClassHeader$a.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = api.f7.L.d(i1);
                    i3 = 16;
                    i1 = api.z7.l.c(i1, i3);
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o3).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i2];
                    i5 = ((api.c8.KotlinClassHeader$a) o4).id;
                    o5 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.Map) o3).put(o5, o4);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    api.c8.KotlinClassHeader$a.entryById = o3;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.c8.KotlinClassHeader$a) self).id = arg3;
        return;
    }

    /** access$getEntryById$cp()Ljava/util/Map; */
    public static Object access$getEntryById$cp() throws Throwable {
        Object o0 = null;
        o0 = api.c8.KotlinClassHeader$a.entryById;
        return o0;
    }

    /** getById(I)Lc8/a$a; */
    public static Object getById(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.c8.KotlinClassHeader$a.Companion;
        oA0 = ((api.c8.KotlinClassHeader$a$a) o0).a(arg1);
        return oA0;
    }

    /** valueOf(Ljava/lang/String;)Lc8/a$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.c8.KotlinClassHeader$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.c8.KotlinClassHeader$a.class);
        return arg1;
    }

    /** values()[Lc8/a$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.c8.KotlinClassHeader$a.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.c8.KotlinClassHeader$a[].class);
        return o0;
    }
}
