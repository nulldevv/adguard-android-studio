package lowered.g2;

/** g2.b */
public final class b {

    /** a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = api.g2.b.b(arg1, arg2);
        return arg1;
    }

    /** b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = arg2;
                case 2:
                    try {
                        arg2 = api.java.net.URI.$allocate();
                        ((api.java.net.URI) arg2).$init(arg1);
                        arg2 = ((api.java.net.URI) arg2).getHost();
                        api.kotlin.jvm.internal.p.d(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    arg1 = arg2;
                case 4:
                    return arg1;
            }
        }
    }

    /** c(Lg2/a;Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Lv2/p;)Z */
    public static int c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i8 = 0, i9 = 0, i10 = 0, iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "dialogType";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    i0 = (arg4 instanceof api.v2.p$f ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg4 = bridge.Runtime.cast(arg4, api.v2.p$f.class);
                    arg1 = ((api.v2.p$f) arg4).c();
                    o0 = ((api.v2.p$f) arg4).a();
                    arg4 = ((api.v2.p$f) arg4).b();
                    api.g2.b.j(arg2, arg3, arg1, o0, arg4);
                    block = 22; continue;
                case 4:
                    i0 = (arg4 instanceof api.v2.p$b ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg4 = bridge.Runtime.cast(arg4, api.v2.p$b.class);
                    o4 = ((api.v2.p$b) arg4).d();
                    o5 = ((api.v2.p$b) arg4).c();
                    o6 = ((api.v2.p$b) arg4).a();
                    o7 = ((api.v2.p$b) arg4).b();
                    o2 = arg2;
                    o3 = arg3;
                    api.g2.b.e(o2, o3, o4, o5, o6, o7);
                    block = 22; continue;
                case 6:
                    i0 = (arg4 instanceof api.v2.p$a ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg4 = bridge.Runtime.cast(arg4, api.v2.p$a.class);
                    arg1 = ((api.v2.p$a) arg4).c();
                    arg3 = ((api.v2.p$a) arg4).a();
                    arg4 = ((api.v2.p$a) arg4).b();
                    i1 = api.g2.b.d(arg2, arg1, arg3, arg4);
                    block = 22; continue;
                case 8:
                    i0 = (arg4 instanceof api.v2.p$c ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 9:
                    arg4 = bridge.Runtime.cast(arg4, api.v2.p$c.class);
                    o4 = ((api.v2.p$c) arg4).c();
                    arg3 = ((api.v2.p$c) arg4).d();
                    if (arg3 == null) { block = 14; continue; }
                case 10:
                    arg3 = ((api.android.webkit.WebView) arg3).copyBackForwardList();
                    if (arg3 == null) { block = 14; continue; }
                case 11:
                    arg3 = ((api.android.webkit.WebBackForwardList) arg3).getCurrentItem();
                    if (arg3 == null) { block = 14; continue; }
                case 12:
                    arg3 = ((api.android.webkit.WebHistoryItem) arg3).getUrl();
                case 13:
                    o5 = arg3;
                    block = 15; continue;
                case 14:
                    iA2 = 0;
                    arg3 = null;
                    block = 13; continue;
                case 15:
                    o6 = ((api.v2.p$c) arg4).a();
                    o7 = ((api.v2.p$c) arg4).b();
                    i9 = 32;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o2 = arg1;
                    o3 = arg2;
                    api.g2.b.g(o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    block = 22; continue;
                case 16:
                    i0 = (arg4 instanceof api.v2.p$d ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg4 = bridge.Runtime.cast(arg4, api.v2.p$d.class);
                    o4 = ((api.v2.p$d) arg4).d();
                    o5 = ((api.v2.p$d) arg4).c();
                    o6 = ((api.v2.p$d) arg4).a();
                    o7 = ((api.v2.p$d) arg4).b();
                    o2 = arg2;
                    o3 = arg3;
                    api.g2.b.h(o2, o3, o4, o5, o6, o7);
                    block = 22; continue;
                case 18:
                    i0 = (arg4 instanceof api.v2.p$e ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    arg4 = bridge.Runtime.cast(arg4, api.v2.p$e.class);
                    o4 = ((api.v2.p$e) arg4).e();
                    o5 = ((api.v2.p$e) arg4).d();
                    o6 = ((api.v2.p$e) arg4).b();
                    o7 = ((api.v2.p$e) arg4).a();
                    o8 = ((api.v2.p$e) arg4).c();
                    o2 = arg2;
                    o3 = arg3;
                    api.g2.b.i(o2, o3, o4, o5, o6, o7, o8);
                    block = 22; continue;
                case 20:
                    iA2 = (arg4 instanceof api.v2.p$h ? 1 : 0);
                    if (iA2 == 0) { block = 23; continue; }
                case 21:
                    arg4 = bridge.Runtime.cast(arg4, api.v2.p$h.class);
                    arg3 = ((api.v2.p$h) arg4).a();
                    api.g2.b.k(arg1, arg2, arg3);
                case 22:
                    return i1;
                case 23:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z */
    public static int d(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.E2.a.a;
                    arg3 = ((api.E2.a) o0).a(arg2, arg3, arg4);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    arg4 = api.y4.f.FollowParent;
                    o0 = api.g2.b$a.$allocate();
                    ((api.g2.b$a) o0).$init(arg3, arg2, arg1);
                    arg2 = "Download file dialog";
                    iA2 = 0;
                    arg3 = null;
                    api.C4.c.a(arg1, arg2, arg4, arg3, o0);
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** e(Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)V */
    public static void e(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int iA2 = 0;
        o0 = api.y4.f.FollowParent;
        o7 = api.g2.b$b.$allocate();
        o1 = o7;
        o2 = arg2;
        o3 = arg4;
        o4 = arg3;
        o5 = arg5;
        o6 = arg6;
        ((api.g2.b$b) o1).$init(o2, o3, o4, o5, o6);
        arg2 = "Alert Dialog";
        iA2 = 0;
        arg3 = null;
        api.C4.c.a(arg1, arg2, o0, arg3, o7);
        return;
    }

    /** f(Lg2/a;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;Lt7/a;)V */
    public static void f(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int iA3 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "activity";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = "customAction";
        api.kotlin.jvm.internal.p.g(arg7, arg1);
        arg1 = api.y4.f.FollowParent;
        o6 = api.g2.b$d.$allocate();
        o0 = o6;
        o1 = arg3;
        o2 = arg4;
        o3 = arg5;
        o4 = arg6;
        o5 = arg7;
        ((api.g2.b$d) o0).$init(o1, o2, o3, o4, o5);
        arg3 = "Before unload dialog";
        iA3 = 0;
        arg4 = null;
        api.C4.c.a(arg2, arg3, arg1, arg4, o6);
        return;
    }

    /** g(Lg2/a;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;Lt7/a;ILjava/lang/Object;)V */
    public static void g(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg8 = arg8 & 32;
                    if (arg8 == 0) { block = 2; continue; }
                case 1:
                    arg7 = api.g2.b$c.e;
                case 2:
                    o6 = arg7;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    o4 = arg5;
                    o5 = arg6;
                    api.g2.b.f(o0, o1, o2, o3, o4, o5, o6);
                    return;
            }
        }
    }

    /** h(Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)V */
    public static void h(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int iA2 = 0;
        o0 = api.y4.f.FollowParent;
        o7 = api.g2.b$e.$allocate();
        o1 = o7;
        o2 = arg2;
        o3 = arg4;
        o4 = arg3;
        o5 = arg5;
        o6 = arg6;
        ((api.g2.b$e) o1).$init(o2, o3, o4, o5, o6);
        arg2 = "Confirm dialog";
        iA2 = 0;
        arg3 = null;
        api.C4.c.a(arg1, arg2, o0, arg3, o7);
        return;
    }

    /** i(Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsPromptResult;)V */
    public static void i(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int iA2 = 0;
        o0 = api.y4.f.FollowParent;
        o8 = api.g2.b$f.$allocate();
        o1 = o8;
        o2 = arg2;
        o3 = arg4;
        o4 = arg3;
        o5 = arg5;
        o6 = arg6;
        o7 = arg7;
        ((api.g2.b$f) o1).$init(o2, o3, o4, o5, o6, o7);
        arg2 = "Prompt Dialog";
        iA2 = 0;
        arg3 = null;
        api.C4.c.a(arg1, arg2, o0, arg3, o8);
        return;
    }

    /** j(Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V */
    public static void j(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        o0 = api.y4.f.FollowParent;
        o1 = api.g2.b$g.$allocate();
        ((api.g2.b$g) o1).$init(arg2, arg3, arg5, arg4);
        arg2 = "Log in dialog";
        iA2 = 0;
        arg3 = null;
        api.C4.c.a(arg1, arg2, o0, arg3, o1);
        return;
    }

    /** k(Lg2/a;Landroid/app/Activity;Ljava/lang/String;)V */
    public static void k(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = "activity";
                    api.kotlin.jvm.internal.p.g(arg2, arg1);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.android.content.Intent.$allocate();
                    o0 = "android.intent.action.SEND";
                    ((api.android.content.Intent) arg1).$init(o0);
                    o0 = "text/plain";
                    ((api.android.content.Intent) arg1).setType(o0);
                    o0 = "android.intent.extra.TEXT";
                    ((api.android.content.Intent) arg1).putExtra$2(o0, arg3);
                    arg3 = api.android.content.Intent.createChooser(arg1, arg3);
                    o0 = ((api.android.content.Context) arg2).getPackageManager();
                    arg1 = ((api.android.content.Intent) arg1).resolveActivity(o0);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.app.Activity) arg2).startActivity(arg3);
                case 4:
                    return;
            }
        }
    }
}
