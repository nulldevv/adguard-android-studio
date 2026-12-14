package lowered.u5;

/** u5.m */
public final class m {
    /** Lu5/m$a; */
    public static Object z;
    public int y;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.u5.m$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.u5.m$a) o0).$init(o1);
        api.u5.m.z = o0;
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;ILt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        ((api.u5.g) self).$init(arg1, arg2, arg3, arg5);
        ((api.u5.m) self).y = arg4;
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Lkotlin/jvm/functions/Function1;ILt7/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg4 = api.i3.j.h3;
                    arg6 = 1;
                    arg4 = ((api.android.content.res.TypedArray) arg1).getInt(arg4, arg6);
                case 2:
                    i4 = arg4;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o5 = arg5;
                    ((api.u5.m) o0).$init(o1, o2, o3, i4, o5);
                    return;
            }
        }
    }

    /** V()I */
    public static int V(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.u5.m) self).y;
        return i0;
    }
}
