package lowered.b4;

/** b4.b */
public final class b {
    /** Lb4/b$a; */
    public static Object c;
    public long a;
    public boolean b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.b4.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.b4.b$a) o0).$init(o1);
        api.b4.b.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L;
        i4 = 3;
        i5 = 0;
        o5 = null;
        l1 = 0L;
        i3 = 0;
        o3 = null;
        o0 = self;
        ((api.b4.b) o0).$init(l1, i3, i4, o5);
        return;
    }

    /** <init>(JZ)V */
    public static void initialize$2(Object self, long arg1, int arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.b4.b) self).a = arg1;
        ((api.b4.b) self).b = arg2;
        return;
    }

    /** <init>(JZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, long arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA3 = null;
        int iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg3 & 1;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 15000L;
                case 2:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 6; continue; }
                case 3:
                    arg2 = api.android.os.Build$VERSION.SDK_INT;
                    arg3 = 35;
                    if (arg2 >= arg3) { block = 5; continue; }
                case 4:
                    arg2 = 1;
                    block = 6; continue;
                case 5:
                    arg2 = 0;
                    oA3 = null;
                case 6:
                    ((api.b4.b) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a()J */
    public static long a(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.b4.b) self).a;
        return l0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.b4.b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.b4.b.class);
                    l3 = ((api.b4.b) self).a;
                    l5 = ((api.b4.b) arg1).a;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.b4.b) self).b;
                    iA1 = ((api.b4.b) arg1).b;
                    if (i1 == iA1) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        l0 = ((api.b4.b) self).a;
        i0 = api.java.lang.Long.$hashCode(l0);
        i0 = i0 * 31;
        i1 = ((api.b4.b) self).b;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i2 = 0;
        long l0 = 0L;
        l0 = ((api.b4.b) self).a;
        i2 = ((api.b4.b) self).b;
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "StoryViewerConfig(pageDurationMs=";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(l0);
        o0 = ", hostDecorFitsSystemWindows=";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append$3(i2);
        o0 = ")";
        ((api.java.lang.StringBuilder) o3).append(o0);
        o0 = ((api.java.lang.StringBuilder) o3).$toString();
        return o0;
    }
}
