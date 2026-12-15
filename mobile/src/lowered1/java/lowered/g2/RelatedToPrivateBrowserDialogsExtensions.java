package lowered.g2;

/** RelatedToPrivateBrowserDialogsExtensions.kt (g2.b) */
public final class RelatedToPrivateBrowserDialogsExtensions {

    /** a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = api.g2.RelatedToPrivateBrowserDialogsExtensions.b(arg1, arg2);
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
                        api.kotlin.jvm.internal.Intrinsics.d(arg2);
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
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "dialogType";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    i0 = (arg4 instanceof api.v2.PrivateBrowserDialog$f ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg4 = bridge.Runtime.cast(arg4, api.v2.PrivateBrowserDialog$f.class);
                    arg1 = ((api.v2.PrivateBrowserDialog$f) arg4).getView();
                    o0 = ((api.v2.PrivateBrowserDialog$f) arg4).getHandler();
                    arg4 = ((api.v2.PrivateBrowserDialog$f) arg4).getHost();
                    api.g2.RelatedToPrivateBrowserDialogsExtensions.j(arg2, arg3, arg1, o0, arg4);
                    block = 22; continue;
                case 4:
                    i0 = (arg4 instanceof api.v2.PrivateBrowserDialog$b ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg4 = bridge.Runtime.cast(arg4, api.v2.PrivateBrowserDialog$b.class);
                    o4 = ((api.v2.PrivateBrowserDialog$b) arg4).d();
                    o5 = ((api.v2.PrivateBrowserDialog$b) arg4).c();
                    o6 = ((api.v2.PrivateBrowserDialog$b) arg4).a();
                    o7 = ((api.v2.PrivateBrowserDialog$b) arg4).b();
                    o2 = arg2;
                    o3 = arg3;
                    api.g2.RelatedToPrivateBrowserDialogsExtensions.e(o2, o3, o4, o5, o6, o7);
                    block = 22; continue;
                case 6:
                    i0 = (arg4 instanceof api.v2.PrivateBrowserDialog$a ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg4 = bridge.Runtime.cast(arg4, api.v2.PrivateBrowserDialog$a.class);
                    arg1 = ((api.v2.PrivateBrowserDialog$a) arg4).c();
                    arg3 = ((api.v2.PrivateBrowserDialog$a) arg4).a();
                    arg4 = ((api.v2.PrivateBrowserDialog$a) arg4).b();
                    i1 = api.g2.RelatedToPrivateBrowserDialogsExtensions.d(arg2, arg1, arg3, arg4);
                    block = 22; continue;
                case 8:
                    i0 = (arg4 instanceof api.v2.PrivateBrowserDialog$c ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 9:
                    arg4 = bridge.Runtime.cast(arg4, api.v2.PrivateBrowserDialog$c.class);
                    o4 = ((api.v2.PrivateBrowserDialog$c) arg4).c();
                    arg3 = ((api.v2.PrivateBrowserDialog$c) arg4).d();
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
                    o6 = ((api.v2.PrivateBrowserDialog$c) arg4).a();
                    o7 = ((api.v2.PrivateBrowserDialog$c) arg4).b();
                    i9 = 32;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o2 = arg1;
                    o3 = arg2;
                    api.g2.RelatedToPrivateBrowserDialogsExtensions.g(o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    block = 22; continue;
                case 16:
                    i0 = (arg4 instanceof api.v2.PrivateBrowserDialog$d ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg4 = bridge.Runtime.cast(arg4, api.v2.PrivateBrowserDialog$d.class);
                    o4 = ((api.v2.PrivateBrowserDialog$d) arg4).d();
                    o5 = ((api.v2.PrivateBrowserDialog$d) arg4).c();
                    o6 = ((api.v2.PrivateBrowserDialog$d) arg4).a();
                    o7 = ((api.v2.PrivateBrowserDialog$d) arg4).b();
                    o2 = arg2;
                    o3 = arg3;
                    api.g2.RelatedToPrivateBrowserDialogsExtensions.h(o2, o3, o4, o5, o6, o7);
                    block = 22; continue;
                case 18:
                    i0 = (arg4 instanceof api.v2.PrivateBrowserDialog$e ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    arg4 = bridge.Runtime.cast(arg4, api.v2.PrivateBrowserDialog$e.class);
                    o4 = ((api.v2.PrivateBrowserDialog$e) arg4).getView();
                    o5 = ((api.v2.PrivateBrowserDialog$e) arg4).getUrl();
                    o6 = ((api.v2.PrivateBrowserDialog$e) arg4).getJsMessage();
                    o7 = ((api.v2.PrivateBrowserDialog$e) arg4).getDefaultValue();
                    o8 = ((api.v2.PrivateBrowserDialog$e) arg4).getResult();
                    o2 = arg2;
                    o3 = arg3;
                    api.g2.RelatedToPrivateBrowserDialogsExtensions.i(o2, o3, o4, o5, o6, o7, o8);
                    block = 22; continue;
                case 20:
                    iA2 = (arg4 instanceof api.v2.PrivateBrowserDialog$h ? 1 : 0);
                    if (iA2 == 0) { block = 23; continue; }
                case 21:
                    arg4 = bridge.Runtime.cast(arg4, api.v2.PrivateBrowserDialog$h.class);
                    arg3 = ((api.v2.PrivateBrowserDialog$h) arg4).a();
                    api.g2.RelatedToPrivateBrowserDialogsExtensions.k(arg1, arg2, arg3);
                case 22:
                    return i1;
                case 23:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z */
    public static int d(Object activity, Object url, Object contentDisposition, Object mimetype) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.E2.FileNameExtractor.a;
                    contentDisposition = ((api.E2.FileNameExtractor) o0).a(url, contentDisposition, mimetype);
                    if (contentDisposition != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    activity = null;
                    return iA0;
                case 2:
                    mimetype = api.y4.DialogThemeStrategy.FollowParent;
                    o0 = api.g2.RelatedToPrivateBrowserDialogsExtensions$a.$allocate();
                    ((api.g2.RelatedToPrivateBrowserDialogsExtensions$a) o0).$init(contentDisposition, url, activity);
                    url = "Download file dialog";
                    iA2 = 0;
                    contentDisposition = null;
                    api.C4.DefaultDialogPackager$c.a(activity, url, mimetype, contentDisposition, o0);
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** e(Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)V */
    public static void e(Object activity, Object icon, Object view, Object url, Object jsMessage, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int iA2 = 0;
        o0 = api.y4.DialogThemeStrategy.FollowParent;
        o7 = api.g2.RelatedToPrivateBrowserDialogsExtensions$b.$allocate();
        o1 = o7;
        o2 = icon;
        o3 = url;
        o4 = view;
        o5 = jsMessage;
        o6 = arg6;
        ((api.g2.RelatedToPrivateBrowserDialogsExtensions$b) o1).$init(o2, o3, o4, o5, o6);
        icon = "Alert Dialog";
        iA2 = 0;
        view = null;
        api.C4.DefaultDialogPackager$c.a(activity, icon, o0, view, o7);
        return;
    }

    /** f(Lg2/a;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;Lt7/a;)V */
    public static void f(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int iA3 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "customAction";
        api.kotlin.jvm.internal.Intrinsics.g(arg7, arg1);
        arg1 = api.y4.DialogThemeStrategy.FollowParent;
        o6 = api.g2.RelatedToPrivateBrowserDialogsExtensions$d.$allocate();
        o0 = o6;
        o1 = arg3;
        o2 = arg4;
        o3 = arg5;
        o4 = arg6;
        o5 = arg7;
        ((api.g2.RelatedToPrivateBrowserDialogsExtensions$d) o0).$init(o1, o2, o3, o4, o5);
        arg3 = "Before unload dialog";
        iA3 = 0;
        arg4 = null;
        api.C4.DefaultDialogPackager$c.a(arg2, arg3, arg1, arg4, o6);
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
                    arg7 = api.g2.RelatedToPrivateBrowserDialogsExtensions$c.e;
                case 2:
                    o6 = arg7;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    o4 = arg5;
                    o5 = arg6;
                    api.g2.RelatedToPrivateBrowserDialogsExtensions.f(o0, o1, o2, o3, o4, o5, o6);
                    return;
            }
        }
    }

    /** h(Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)V */
    public static void h(Object activity, Object icon, Object view, Object url, Object jsMessage, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int iA2 = 0;
        o0 = api.y4.DialogThemeStrategy.FollowParent;
        o7 = api.g2.RelatedToPrivateBrowserDialogsExtensions$e.$allocate();
        o1 = o7;
        o2 = icon;
        o3 = url;
        o4 = view;
        o5 = jsMessage;
        o6 = arg6;
        ((api.g2.RelatedToPrivateBrowserDialogsExtensions$e) o1).$init(o2, o3, o4, o5, o6);
        icon = "Confirm dialog";
        iA2 = 0;
        view = null;
        api.C4.DefaultDialogPackager$c.a(activity, icon, o0, view, o7);
        return;
    }

    /** i(Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsPromptResult;)V */
    public static void i(Object activity, Object icon, Object view, Object url, Object jsMessage, Object defaultValue, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int iA2 = 0;
        o0 = api.y4.DialogThemeStrategy.FollowParent;
        o8 = api.g2.RelatedToPrivateBrowserDialogsExtensions$f.$allocate();
        o1 = o8;
        o2 = icon;
        o3 = url;
        o4 = view;
        o5 = jsMessage;
        o6 = defaultValue;
        o7 = arg7;
        ((api.g2.RelatedToPrivateBrowserDialogsExtensions$f) o1).$init(o2, o3, o4, o5, o6, o7);
        icon = "Prompt Dialog";
        iA2 = 0;
        view = null;
        api.C4.DefaultDialogPackager$c.a(activity, icon, o0, view, o8);
        return;
    }

    /** j(Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V */
    public static void j(Object activity, Object icon, Object view, Object handler, Object host) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        o0 = api.y4.DialogThemeStrategy.FollowParent;
        o1 = api.g2.RelatedToPrivateBrowserDialogsExtensions$g.$allocate();
        ((api.g2.RelatedToPrivateBrowserDialogsExtensions$g) o1).$init(icon, view, host, handler);
        icon = "Log in dialog";
        iA2 = 0;
        view = null;
        api.C4.DefaultDialogPackager$c.a(activity, icon, o0, view, o1);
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
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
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
