package lowered.v2;

/** v2.e */
public final class e {
    /** Lv2/e$a; */
    public static Object p;
    /** LC3/a; */
    public static Object q;
    public String e;
    /** Lt7/p; */
    public Object i;
    /** Lkotlin/jvm/functions/Function2; */
    public Object j;
    /** Lkotlin/jvm/functions/Function1; */
    public Object k;
    /** Lv2/l; */
    public Object l;
    /** Landroid/view/View; */
    public Object m;
    /** Landroid/webkit/JsResult; */
    public Object n;
    public String o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.v2.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.v2.e$a) o0).$init(o1);
        api.v2.e.p = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.v2.e.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.v2.e.q = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Lt7/p;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lv2/l;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "namespaceId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "onProgressChangedListener";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "onReceivedIconListener";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.android.webkit.WebChromeClient) self).$init();
        ((api.v2.e) self).e = arg1;
        ((api.v2.e) self).i = arg2;
        ((api.v2.e) self).j = arg3;
        ((api.v2.e) self).k = arg4;
        ((api.v2.e) self).l = arg5;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v2.e) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.webkit.JsResult) o0).cancel();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.v2.e) self).n = o0;
                    ((api.v2.e) self).o = o0;
                    ((api.v2.e) self).k = o0;
                    ((api.v2.e) self).l = o0;
                    return;
            }
        }
    }

    /** f(Lkotlin/jvm/functions/Function1;Lv2/l;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.v2.e) self).k = arg1;
        ((api.v2.e) self).l = arg2;
        return;
    }

    /** getDefaultVideoPoster()Landroid/graphics/Bitmap; */
    public static Object getDefaultVideoPoster(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 10;
        o1 = api.android.graphics.Bitmap$Config.ARGB_8888;
        o0 = api.android.graphics.Bitmap.createBitmap(i0, i0, o1);
        o1 = "createBitmap(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        return o0;
    }

    /** onHideCustomView()V */
    public static void onHideCustomView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v2.e) self).m;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.v2.e) self).l;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.v2.l) o0).e();
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.v2.e) self).m = o0;
                    return;
            }
        }
    }

    /** onJsAlert(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)Z */
    public static int onJsAlert(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.v2.e) self).n = arg4;
                    o0 = ((api.v2.e) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.v2.p$b.$allocate();
                    ((api.v2.p$b) o1).$init(arg1, arg2, arg3, arg4);
                    arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** onJsBeforeUnload(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)Z */
    public static int onJsBeforeUnload(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v2.e) self).o;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    try {
                        i1 = api.kotlin.jvm.internal.p.b(o0, arg2);
                        i2 = 0;
                        o2 = null;
                        if (i1 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = api.android.net.Uri.parse(o0);
                        o1 = ((api.android.net.Uri) o1).buildUpon();
                        o3 = api.android.net.Uri.parse(arg2);
                        o3 = ((api.android.net.Uri) o3).getScheme();
                        o1 = ((api.android.net.Uri$Builder) o1).scheme(o3);
                        o1 = ((api.android.net.Uri$Builder) o1).build();
                        o1 = ((api.android.net.Uri) o1).$toString();
                        i1 = api.kotlin.jvm.internal.p.b(o1, arg2);
                        if (i1 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        if (arg4 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.android.webkit.JsResult) arg4).confirm();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        ((api.v2.e) self).o = o2;
                        iA1 = 1;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        ((api.v2.e) self).o = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    o2 = api.v2.e.q;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Failed to compare old OnBeforeUnloadUrl: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = " and new OnBeforeUnloadUrl: ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.a) o2).error(o0, o1);
                case 10:
                    ((api.v2.e) self).o = arg2;
                    ((api.v2.e) self).n = arg4;
                    o0 = ((api.v2.e) self).k;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = api.v2.p$c.$allocate();
                    ((api.v2.p$c) o1).$init(arg1, arg2, arg3, arg4);
                    arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 13; continue;
                case 12:
                    iA1 = 0;
                    arg1 = null;
                case 13:
                    return iA1;
            }
        }
    }

    /** onJsConfirm(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)Z */
    public static int onJsConfirm(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.v2.e) self).n = arg4;
                    o0 = ((api.v2.e) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.v2.p$d.$allocate();
                    ((api.v2.p$d) o1).$init(arg1, arg2, arg3, arg4);
                    arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** onJsPrompt(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsPromptResult;)Z */
    public static int onJsPrompt(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.v2.e) self).n = arg5;
                    o0 = ((api.v2.e) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o7 = api.v2.p$e.$allocate();
                    o1 = o7;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    ((api.v2.p$e) o1).$init(o2, o3, o4, o5, o6);
                    arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o7);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** onProgressChanged(Landroid/webkit/WebView;I)V */
    public static void onProgressChanged(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.v2.e.q;
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.android.webkit.WebView) arg1).getUrl();
                    block = 3; continue;
                case 2:
                    o2 = o1;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    i3 = ((api.android.webkit.WebView) arg1).getProgress();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    block = 6; continue;
                case 5:
                    o3 = o1;
                case 6:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "onProgressChanged: url=";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ", viewProgress=";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append$2(o3);
                    o2 = ", progress=";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(arg2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.a) o0).debug(o2);
                    o0 = ((api.v2.e) self).i;
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    i2 = ((api.android.webkit.WebView) arg1).getProgress();
                    block = 9; continue;
                case 8:
                    i2 = arg2;
                case 9:
                    o2 = api.java.lang.Integer.valueOf(i2);
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    o3 = ((api.android.webkit.WebView) arg1).getUrl();
                    block = 12; continue;
                case 11:
                    o3 = o1;
                case 12:
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    o4 = ((api.android.webkit.WebView) arg1).getTitle();
                    block = 15; continue;
                case 14:
                    o4 = o1;
                case 15:
                    ((api.t7.p) o0).invoke(arg1, o2, o3, o4);
                    o0 = ((api.v2.e) self).o;
                    if (arg1 == null) { block = 17; continue; }
                case 16:
                    arg1 = ((api.android.webkit.WebView) arg1).getUrl();
                    block = 18; continue;
                case 17:
                    arg1 = o1;
                case 18:
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 == 0) { block = 21; continue; }
                case 19:
                    iA1 = 100;
                    if (arg2 != iA1) { block = 21; continue; }
                case 20:
                    ((api.v2.e) self).o = o1;
                case 21:
                    return;
            }
        }
    }

    /** onReceivedIcon(Landroid/webkit/WebView;Landroid/graphics/Bitmap;)V */
    public static void onReceivedIcon(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.webkit.WebChromeClient) self).$parent$onReceivedIcon(arg1, arg2);
                    o0 = ((api.v2.e) self).j;
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.android.webkit.WebView) arg1).getUrl();
                    block = 3; continue;
                case 2:
                    o2 = o1;
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    iA1 = ((api.android.webkit.WebView) arg1).getProgress();
                    i3 = 10;
                    if (iA1 <= i3) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg2 = o1;
                case 7:
                    ((api.kotlin.jvm.functions.Function2) o0).invoke(o2, arg2);
                    return;
            }
        }
    }

    /** onShowCustomView(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V */
    public static void onShowCustomView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v2.e) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    if (arg2 == null) { block = 6; continue; }
                case 4:
                    ((api.v2.e) self).m = arg1;
                    o0 = ((api.v2.e) self).l;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.v2.l) o0).a(arg1, arg2);
                case 6:
                    return;
            }
        }
    }
}
