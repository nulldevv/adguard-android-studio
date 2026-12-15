package lowered.v2;

/** CoreWebChromeClient.kt (v2.e) */
public final class CoreWebChromeClient {
    /** Lv2/e$a; */
    public static Object p;
    /** LC3/a; */
    public static Object q;
    public String namespaceId;
    /** Lt7/p; */
    public Object onProgressChangedListener;
    /** Lkotlin/jvm/functions/Function2; */
    public Object onReceivedIconListener;
    /** Lkotlin/jvm/functions/Function1; */
    public Object browserDialogListener;
    /** Lv2/l; */
    public Object fullscreenEventListener;
    /** Landroid/view/View; */
    public Object customView;
    /** Landroid/webkit/JsResult; */
    public Object jsResult;
    public String lastBeforeUnloadUrl;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.v2.CoreWebChromeClient$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.v2.CoreWebChromeClient$a) o0).$init(o1);
        api.v2.CoreWebChromeClient.p = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.v2.CoreWebChromeClient.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.v2.CoreWebChromeClient.q = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Lt7/p;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lv2/l;)V */
    public static void initialize(Object self, Object namespaceId, Object onProgressChangedListener, Object onReceivedIconListener, Object browserDialogListener, Object fullscreenEventListener) throws Throwable {
        Object o0 = null;
        o0 = "namespaceId";
        api.kotlin.jvm.internal.Intrinsics.g(namespaceId, o0);
        o0 = "onProgressChangedListener";
        api.kotlin.jvm.internal.Intrinsics.g(onProgressChangedListener, o0);
        o0 = "onReceivedIconListener";
        api.kotlin.jvm.internal.Intrinsics.g(onReceivedIconListener, o0);
        ((api.android.webkit.WebChromeClient) self).$init();
        ((api.v2.CoreWebChromeClient) self).namespaceId = namespaceId;
        ((api.v2.CoreWebChromeClient) self).onProgressChangedListener = onProgressChangedListener;
        ((api.v2.CoreWebChromeClient) self).onReceivedIconListener = onReceivedIconListener;
        ((api.v2.CoreWebChromeClient) self).browserDialogListener = browserDialogListener;
        ((api.v2.CoreWebChromeClient) self).fullscreenEventListener = fullscreenEventListener;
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
                    o0 = ((api.v2.CoreWebChromeClient) self).jsResult;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.webkit.JsResult) o0).cancel();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.v2.CoreWebChromeClient) self).jsResult = o0;
                    ((api.v2.CoreWebChromeClient) self).lastBeforeUnloadUrl = o0;
                    ((api.v2.CoreWebChromeClient) self).browserDialogListener = o0;
                    ((api.v2.CoreWebChromeClient) self).fullscreenEventListener = o0;
                    return;
            }
        }
    }

    /** f(Lkotlin/jvm/functions/Function1;Lv2/l;)V */
    public static void f(Object self, Object browserDialogListener, Object fullscreenEventListener) throws Throwable {
        ((api.v2.CoreWebChromeClient) self).browserDialogListener = browserDialogListener;
        ((api.v2.CoreWebChromeClient) self).fullscreenEventListener = fullscreenEventListener;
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
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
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
                    o0 = ((api.v2.CoreWebChromeClient) self).customView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.v2.CoreWebChromeClient) self).fullscreenEventListener;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.v2.FullscreenEventListener) o0).e();
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.v2.CoreWebChromeClient) self).customView = o0;
                    return;
            }
        }
    }

    /** onJsAlert(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)Z */
    public static int onJsAlert(Object self, Object view, Object url, Object jsMessage, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.v2.CoreWebChromeClient) self).jsResult = arg4;
                    o0 = ((api.v2.CoreWebChromeClient) self).browserDialogListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.v2.PrivateBrowserDialog$b.$allocate();
                    ((api.v2.PrivateBrowserDialog$b) o1).$init(view, url, jsMessage, arg4);
                    view = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    view = bridge.Runtime.cast(view, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) view).booleanValue();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    view = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** onJsBeforeUnload(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)Z */
    public static int onJsBeforeUnload(Object self, Object view, Object url, Object jsMessage, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v2.CoreWebChromeClient) self).lastBeforeUnloadUrl;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    try {
                        i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, url);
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
                        o3 = api.android.net.Uri.parse(url);
                        o3 = ((api.android.net.Uri) o3).getScheme();
                        o1 = ((api.android.net.Uri$Builder) o1).scheme(o3);
                        o1 = ((api.android.net.Uri$Builder) o1).build();
                        o1 = ((api.android.net.Uri) o1).$toString();
                        i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, url);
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
                        ((api.v2.CoreWebChromeClient) self).lastBeforeUnloadUrl = o2;
                        iA1 = 1;
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        ((api.v2.CoreWebChromeClient) self).lastBeforeUnloadUrl = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    o2 = api.v2.CoreWebChromeClient.q;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Failed to compare old OnBeforeUnloadUrl: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = " and new OnBeforeUnloadUrl: ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(url);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.AsyncLoggerDecorator) o2).error(o0, o1);
                case 10:
                    ((api.v2.CoreWebChromeClient) self).lastBeforeUnloadUrl = url;
                    ((api.v2.CoreWebChromeClient) self).jsResult = arg4;
                    o0 = ((api.v2.CoreWebChromeClient) self).browserDialogListener;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = api.v2.PrivateBrowserDialog$c.$allocate();
                    ((api.v2.PrivateBrowserDialog$c) o1).$init(view, url, jsMessage, arg4);
                    view = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    view = bridge.Runtime.cast(view, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) view).booleanValue();
                    block = 13; continue;
                case 12:
                    iA1 = 0;
                    view = null;
                case 13:
                    return iA1;
            }
        }
    }

    /** onJsConfirm(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)Z */
    public static int onJsConfirm(Object self, Object view, Object url, Object jsMessage, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.v2.CoreWebChromeClient) self).jsResult = arg4;
                    o0 = ((api.v2.CoreWebChromeClient) self).browserDialogListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.v2.PrivateBrowserDialog$d.$allocate();
                    ((api.v2.PrivateBrowserDialog$d) o1).$init(view, url, jsMessage, arg4);
                    view = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    view = bridge.Runtime.cast(view, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) view).booleanValue();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    view = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** onJsPrompt(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsPromptResult;)Z */
    public static int onJsPrompt(Object self, Object view, Object url, Object jsMessage, Object defaultValue, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.v2.CoreWebChromeClient) self).jsResult = arg5;
                    o0 = ((api.v2.CoreWebChromeClient) self).browserDialogListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o7 = api.v2.PrivateBrowserDialog$e.$allocate();
                    o1 = o7;
                    o2 = view;
                    o3 = url;
                    o4 = jsMessage;
                    o5 = defaultValue;
                    o6 = arg5;
                    ((api.v2.PrivateBrowserDialog$e) o1).$init(o2, o3, o4, o5, o6);
                    view = ((api.kotlin.jvm.functions.Function1) o0).invoke(o7);
                    view = bridge.Runtime.cast(view, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) view).booleanValue();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    view = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** onProgressChanged(Landroid/webkit/WebView;I)V */
    public static void onProgressChanged(Object self, Object view, int newProgress) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.v2.CoreWebChromeClient.q;
                    i1 = 0;
                    o1 = null;
                    if (view == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.android.webkit.WebView) view).getUrl();
                    block = 3; continue;
                case 2:
                    o2 = o1;
                case 3:
                    if (view == null) { block = 5; continue; }
                case 4:
                    i3 = ((api.android.webkit.WebView) view).getProgress();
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
                    ((api.java.lang.StringBuilder) o4).append(newProgress);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o2);
                    o0 = ((api.v2.CoreWebChromeClient) self).onProgressChangedListener;
                    if (view == null) { block = 8; continue; }
                case 7:
                    i2 = ((api.android.webkit.WebView) view).getProgress();
                    block = 9; continue;
                case 8:
                    i2 = newProgress;
                case 9:
                    o2 = api.java.lang.Integer.valueOf(i2);
                    if (view == null) { block = 11; continue; }
                case 10:
                    o3 = ((api.android.webkit.WebView) view).getUrl();
                    block = 12; continue;
                case 11:
                    o3 = o1;
                case 12:
                    if (view == null) { block = 14; continue; }
                case 13:
                    o4 = ((api.android.webkit.WebView) view).getTitle();
                    block = 15; continue;
                case 14:
                    o4 = o1;
                case 15:
                    ((api.t7.Functions$p) o0).invoke(view, o2, o3, o4);
                    o0 = ((api.v2.CoreWebChromeClient) self).lastBeforeUnloadUrl;
                    if (view == null) { block = 17; continue; }
                case 16:
                    view = ((api.android.webkit.WebView) view).getUrl();
                    block = 18; continue;
                case 17:
                    view = o1;
                case 18:
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, view);
                    if (iA1 == 0) { block = 21; continue; }
                case 19:
                    iA1 = 100;
                    if (newProgress != iA1) { block = 21; continue; }
                case 20:
                    ((api.v2.CoreWebChromeClient) self).lastBeforeUnloadUrl = o1;
                case 21:
                    return;
            }
        }
    }

    /** onReceivedIcon(Landroid/webkit/WebView;Landroid/graphics/Bitmap;)V */
    public static void onReceivedIcon(Object self, Object view, Object icon) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.webkit.WebChromeClient) self).$parent$onReceivedIcon(view, icon);
                    o0 = ((api.v2.CoreWebChromeClient) self).onReceivedIconListener;
                    i1 = 0;
                    o1 = null;
                    if (view == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.android.webkit.WebView) view).getUrl();
                    block = 3; continue;
                case 2:
                    o2 = o1;
                case 3:
                    if (view == null) { block = 6; continue; }
                case 4:
                    iA1 = ((api.android.webkit.WebView) view).getProgress();
                    i3 = 10;
                    if (iA1 <= i3) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    icon = o1;
                case 7:
                    ((api.kotlin.jvm.functions.Function2) o0).invoke(o2, icon);
                    return;
            }
        }
    }

    /** onShowCustomView(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V */
    public static void onShowCustomView(Object self, Object view, Object callback) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v2.CoreWebChromeClient) self).customView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (view == null) { block = 6; continue; }
                case 3:
                    if (callback == null) { block = 6; continue; }
                case 4:
                    ((api.v2.CoreWebChromeClient) self).customView = view;
                    o0 = ((api.v2.CoreWebChromeClient) self).fullscreenEventListener;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.v2.FullscreenEventListener) o0).a(view, callback);
                case 6:
                    return;
            }
        }
    }
}
