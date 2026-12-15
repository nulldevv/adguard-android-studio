package lowered.H5;

/** WebViewYouTubePlayer.kt (H5.c$a) */
public final class WebViewYouTubePlayer$a {
    /** LH5/c; */
    public Object a;

    /** <init>(LH5/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.H5.WebViewYouTubePlayer$a) self).a = arg1;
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
        o0 = ((api.H5.WebViewYouTubePlayer$a) self).a;
        o0 = api.H5.WebViewYouTubePlayer$c.b(o0);
        ((api.E5.FullscreenListener) o0).a();
        return;
    }

    /** onShowCustomView(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V */
    public static void onShowCustomView(Object self, Object view, Object callback) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(view, o0);
        o0 = "callback";
        api.kotlin.jvm.internal.Intrinsics.f(callback, o0);
        ((api.android.webkit.WebChromeClient) self).$parent$onShowCustomView(view, callback);
        o0 = ((api.H5.WebViewYouTubePlayer$a) self).a;
        o0 = ((api.android.view.View) o0).getContext();
        o1 = api.H5.WebViewYouTubePlayer$a$b.$allocate();
        o2 = ((api.H5.WebViewYouTubePlayer$a) self).a;
        ((api.H5.WebViewYouTubePlayer$a$b) o1).$init(o2, o0);
        ((api.android.view.ViewGroup) o1).addView(view);
        i0 = 1;
        ((api.android.view.View) view).setKeepScreenOn(i0);
        view = ((api.H5.WebViewYouTubePlayer$a) self).a;
        view = api.H5.WebViewYouTubePlayer$c.b(view);
        o0 = api.H5.WebViewYouTubePlayer$a$a.$allocate();
        ((api.H5.WebViewYouTubePlayer$a$a) o0).$init(callback);
        ((api.E5.FullscreenListener) view).b(o1, o0);
        return;
    }
}
