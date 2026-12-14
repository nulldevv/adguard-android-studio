package lowered.y6;

/** y6.c */
public final class c {
    /** Lv6/b; */
    public Object e;
    /** Ly6/f; */
    public Object i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;
    public boolean k;

    /** <init>(Landroid/content/Context;Lv6/b;Landroid/util/AttributeSet;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "listener";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.android.webkit.WebView) self).$init(arg1, arg3, arg4);
        ((api.y6.c) self).e = arg2;
        arg1 = api.y6.f.$allocate();
        ((api.y6.f) arg1).$init(self);
        ((api.y6.c) self).i = arg1;
        return;
    }

    /** <init>(Landroid/content/Context;Lv6/b;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA4 = null;
        int iA3 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg3 = null;
                case 2:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = 0;
                    oA4 = null;
                case 4:
                    ((api.y6.c) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** b(Ly6/c;)Lv6/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.y6.c) arg1).e;
        return arg1;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y6.c) self).j;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "youTubePlayerInitListener";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    o1 = ((api.y6.c) self).i;
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    return;
            }
        }
    }

    /** c(Lv6/d;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "listener";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.y6.c) self).i;
        o0 = ((api.y6.f) o0).j();
        iA1 = ((api.java.util.Set) o0).add(arg1);
        return iA1;
    }

    /** d(Lw6/a;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i1 = 0, i5 = 0, i6 = 0, i7 = 0, i13 = 0;
        o0 = ((api.android.webkit.WebView) self).getSettings();
        i1 = 1;
        ((api.android.webkit.WebSettings) o0).setJavaScriptEnabled(i1);
        i1 = 0;
        o1 = null;
        ((api.android.webkit.WebSettings) o0).setMediaPlaybackRequiresUserGesture(i1);
        i1 = -1;
        ((api.android.webkit.WebSettings) o0).setCacheMode(i1);
        o0 = api.u6.q.$allocate();
        ((api.u6.q) o0).$init(self);
        o1 = "YouTubePlayerBridge";
        ((api.android.webkit.WebView) self).addJavascriptInterface(o0, o1);
        o0 = ((api.android.view.View) self).getResources();
        i1 = api.t6.a.a;
        o0 = ((api.android.content.res.Resources) o0).openRawResource(i1);
        o1 = "openRawResource(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o2 = api.y6.d.b(o0);
        o4 = ((api.w6.a) arg1).$toString();
        i6 = 4;
        i7 = 0;
        o7 = null;
        o3 = "<<injectedPlayerVars>>";
        i5 = 0;
        o5 = null;
        o10 = api.N8.o.E(o2, o3, o4, i5, i6, o7);
        o9 = ((api.w6.a) arg1).b();
        o12 = "utf-8";
        i13 = 0;
        o13 = null;
        o11 = "text/html";
        o8 = self;
        ((api.android.webkit.WebView) o8).loadDataWithBaseURL(o9, o10, o11, o12, o13);
        arg1 = api.y6.c$a.$allocate();
        ((api.y6.c$a) arg1).$init(self);
        ((api.android.webkit.WebView) self).setWebChromeClient(arg1);
        arg1 = api.y6.c$b.$allocate();
        ((api.y6.c$b) arg1).$init(self);
        ((api.android.webkit.WebView) self).setWebViewClient(arg1);
        return;
    }

    /** destroy()V */
    public static void destroy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y6.c) self).i;
        ((api.y6.f) o0).m();
        ((api.android.webkit.WebView) self).$parent$destroy();
        return;
    }

    /** dispatchProvideStructure(Landroid/view/ViewStructure;)V */
    public static void dispatchProvideStructure(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 28;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    try {
                        ((api.android.view.View) self).$parent$dispatchProvideStructure(arg1);
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.view.View) self).$parent$dispatchProvideStructure(arg1);
                case 4:
                    return;
            }
        }
    }

    /** e(Lkotlin/jvm/functions/Function1;Lw6/a;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "initListener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.y6.c) self).j = arg1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.w6.a.b;
                    arg2 = ((api.w6.a$b) arg1).a();
                case 2:
                    ((api.y6.c) self).d(arg2);
                    return;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y6.c) self).k;
        return i0;
    }

    /** getInstance()Lu6/e; */
    public static Object getInstance(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y6.c) self).i;
        return o0;
    }

    /** getListeners()Ljava/util/Collection; */
    public static Object getListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y6.c) self).i;
        o0 = ((api.y6.f) o0).j();
        o0 = api.f7.q.d1(o0);
        return o0;
    }

    /** getYoutubePlayer$core_release()Lu6/e; */
    public static Object getYoutubePlayer$core_release(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y6.c) self).i;
        return o0;
    }

    /** onWindowVisibilityChanged(I)V */
    public static void onWindowVisibilityChanged(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y6.c) self).k;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = 8;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    i0 = 4;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.android.webkit.WebView) self).$parent$onWindowVisibilityChanged(arg1);
                    return;
            }
        }
    }

    /** setBackgroundPlaybackEnabled$core_release(Z)V */
    public static void setBackgroundPlaybackEnabled$core_release(Object self, int arg1) throws Throwable {
        ((api.y6.c) self).k = arg1;
        return;
    }
}
