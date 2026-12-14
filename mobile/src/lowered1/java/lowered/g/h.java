package lowered.g;

/** g.h */
public final class h {

    /** a(Landroid/app/Activity;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Lt7/a;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "chooserTitle";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "onError";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = api.g.h$c.$allocate();
        ((api.g.h$c) o0).$init(arg1);
        api.g.h.c(o0, arg2, arg3, arg4, arg5);
        return;
    }

    /** b(Landroidx/fragment/app/Fragment;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Landroid/view/View;I)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "chooserTitle";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "rootView";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = api.g.h$a.$allocate();
        ((api.g.h$a) o0).$init(arg1);
        arg1 = api.g.h$b.$allocate();
        ((api.g.h$b) arg1).$init(arg5, arg6);
        api.g.h.c(o0, arg2, arg3, arg4, arg1);
        return;
    }

    /** c(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Lt7/a;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init();
                    o1 = "android.intent.action.SEND";
                    o0 = ((api.android.content.Intent) o0).setAction(o1);
                    o1 = "android.intent.extra.STREAM";
                    arg3 = ((api.android.content.Intent) o0).putExtra$6(o1, arg3);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = "android.intent.extra.TEXT";
                    ((api.android.content.Intent) arg3).putExtra$2(o0, arg2);
                case 2:
                    arg2 = api.B5.b.Application_Zip;
                    arg2 = ((api.B5.b) arg2).getMime();
                    arg2 = ((api.android.content.Intent) arg3).setType(arg2);
                    arg3 = "setType(...)";
                    api.kotlin.jvm.internal.p.f(arg2, arg3);
                case 3:
                    try {
                        arg2 = api.android.content.Intent.createChooser(arg2, arg4);
                        arg3 = "createChooser(...)";
                        api.kotlin.jvm.internal.p.f(arg2, arg3);
                        ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    ((api.t7.a) arg5).invoke();
                case 6:
                    return;
            }
        }
    }
}
