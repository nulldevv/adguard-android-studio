package lowered.b2;

/** b2.p */
public final class p {
    /** Lb2/p; */
    public static Object a;
    /** LC3/a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.b2.p.$allocate();
        ((api.b2.p) o0).$init();
        api.b2.p.a = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.b2.p.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.b2.p.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/content/Context;Ljava/util/Date;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "date";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                case 1:
                    try {
                        arg1 = api.android.text.format.DateFormat.getLongDateFormat(arg1);
                        arg1 = ((api.java.text.DateFormat) arg1).format(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = api.b2.p.b;
                    o0 = "Failed to get string with pretty date";
                    ((api.C3.a) arg2).warn(o0, arg1);
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** b(Landroidx/fragment/app/Fragment;ILjava/util/Date;)Ljava/lang/String; */
    public static Object b(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "date";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).getContext();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg3 = ((api.b2.p) self).a(o0, arg3);
                    if (arg3 == null) { block = 4; continue; }
                case 3:
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = arg1;
                    i3 = arg2;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.i.e(o2, i3, o4, o5, i6, o7);
                case 4:
                    return o1;
            }
        }
    }
}
