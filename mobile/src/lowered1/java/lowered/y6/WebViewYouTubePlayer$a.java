package lowered.y6;

/** WebViewYouTubePlayer.kt (y6.c$a) */
public final class WebViewYouTubePlayer$a {
    /** Ly6/c; */
    public Object a;

    /** <init>(Ly6/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.y6.WebViewYouTubePlayer$a) self).a = arg1;
        ((api.android.webkit.WebChromeClient) self).$init();
        return;
    }

    /** getDefaultVideoPoster()Landroid/graphics/Bitmap; */
    public static Object getDefaultVideoPoster(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.webkit.WebChromeClient) self).$parent$getDefaultVideoPoster();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.graphics.Bitmap$Config.RGB_565;
                    i1 = 1;
                    o0 = api.android.graphics.Bitmap.createBitmap(i1, i1, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** onHideCustomView()V */
    public static void onHideCustomView(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.webkit.WebChromeClient) self).$parent$onHideCustomView();
        o0 = ((api.y6.WebViewYouTubePlayer$a) self).a;
        o0 = api.y6.WebViewYouTubePlayer$c.b(o0);
        ((api.v6.FullscreenListener) o0).b();
        return;
    }

    /** onShowCustomView(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V */
    public static void onShowCustomView(Object self, Object view, Object callback) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        o0 = "callback";
        api.kotlin.jvm.internal.Intrinsics.g(callback, o0);
        ((api.android.webkit.WebChromeClient) self).$parent$onShowCustomView(view, callback);
        o0 = ((api.y6.WebViewYouTubePlayer$a) self).a;
        o0 = ((api.android.view.View) o0).getContext();
        o1 = api.y6.WebViewYouTubePlayer$a$b.$allocate();
        o2 = ((api.y6.WebViewYouTubePlayer$a) self).a;
        ((api.y6.WebViewYouTubePlayer$a$b) o1).$init(o2, o0);
        ((api.android.view.ViewGroup) o1).addView(view);
        i0 = 1;
        ((api.android.view.View) view).setKeepScreenOn(i0);
        view = ((api.y6.WebViewYouTubePlayer$a) self).a;
        view = api.y6.WebViewYouTubePlayer$c.b(view);
        o0 = api.y6.WebViewYouTubePlayer$a$a.$allocate();
        ((api.y6.WebViewYouTubePlayer$a$a) o0).$init(callback);
        ((api.v6.FullscreenListener) view).a(o1, o0);
        return;
    }
}
