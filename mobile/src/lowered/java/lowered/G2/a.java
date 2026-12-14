package lowered.G2;

/** G2.a */
public final class a {

    /** a(Lg5/a;Landroid/content/Context;Landroid/view/View;Ljava/lang/CharSequence;I)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = "context";
                    api.kotlin.jvm.internal.p.g(arg2, arg1);
                    arg1 = "anchorView";
                    api.kotlin.jvm.internal.p.g(arg3, arg1);
                    arg1 = "clipboard";
                    arg1 = ((api.android.content.Context) arg2).getSystemService(arg1);
                    iA1 = (arg1 instanceof api.android.content.ClipboardManager ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.ClipboardManager.class);
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg2 = api.android.content.ClipData.newPlainText(o0, arg4);
                    ((api.android.content.ClipboardManager) arg1).setPrimaryClip(arg2);
                    arg1 = api.a5.h.$allocate();
                    ((api.a5.h) arg1).$init(arg3);
                    arg1 = ((api.a5.b) arg1).f(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    arg1 = ((api.a5.b) arg1).r(arg5);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    ((api.a5.b) arg1).y();
                case 5:
                    return;
            }
        }
    }
}
