package lowered.c4;

/** c4.a */
public final class a {
    /** Lc4/a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.c4.a.$allocate();
        ((api.c4.a) o0).$init();
        api.c4.a.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(Lc4/a;Landroid/content/Context;Landroid/view/View;Ljava/lang/CharSequence;IILjava/lang/Object;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, Object arg7) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg5 = api.l2.g.c;
                case 2:
                    ((api.c4.a) arg1).a(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** a(Landroid/content/Context;Landroid/view/View;Ljava/lang/CharSequence;I)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "clipboard";
                    arg1 = ((api.android.content.Context) arg1).getSystemService(o0);
                    i0 = (arg1 instanceof api.android.content.ClipboardManager ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.ClipboardManager.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg3 = api.android.content.ClipData.newPlainText(o1, arg3);
                    ((api.android.content.ClipboardManager) arg1).setPrimaryClip(arg3);
                    arg1 = api.X3.g.$allocate();
                    ((api.X3.g) arg1).$init(arg2);
                    arg1 = ((api.X3.b) arg1).q(arg4);
                    arg1 = bridge.Runtime.cast(arg1, api.X3.g.class);
                    ((api.X3.b) arg1).t();
                case 5:
                    return;
            }
        }
    }
}
