package lowered.y6;

/** WebViewYouTubePlayer.kt (y6.c$b) */
public final class WebViewYouTubePlayer$b {
    /** Ly6/c; */
    public Object a;

    /** <init>(Ly6/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.y6.WebViewYouTubePlayer$b) self).a = arg1;
        ((api.android.webkit.WebViewClient) self).$init();
        return;
    }

    /** shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z */
    public static int shouldOverrideUrlLoading(Object self, Object view, Object request) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x6.VideoIdParser.a;
                    i1 = 0;
                    o1 = null;
                    if (request == null) { block = 2; continue; }
                case 1:
                    request = ((api.android.webkit.WebResourceRequest) request).getUrl();
                    block = 3; continue;
                case 2:
                    request = o1;
                case 3:
                    request = api.java.lang.String.valueOf(request);
                    if (view == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.android.webkit.WebView) view).getHitTestResult();
                case 5:
                    request = ((api.x6.VideoIdParser) o0).c(request, o1);
                    i0 = (request instanceof api.x6.VideoIdParser$b$b ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 18; continue; }
                case 6:
                    request = bridge.Runtime.cast(request, api.x6.VideoIdParser$b$b.class);
                    o0 = ((api.x6.VideoIdParser$b$b) request).a();
                    o2 = api.y6.WebViewYouTubePlayer$b$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o2)[i0];
                    if (i0 == i1) { block = 16; continue; }
                case 7:
                    i2 = 2;
                    if (i0 == i2) { block = 13; continue; }
                case 8:
                    i2 = 3;
                    if (i0 != i2) { block = 12; continue; }
                case 9:
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init();
                    o2 = "android.intent.action.SEND";
                    ((api.android.content.Intent) o0).setAction(o2);
                    o2 = "android.intent.extra.TEXT";
                    request = ((api.x6.VideoIdParser$b$b) request).b();
                    ((api.android.content.Intent) o0).putExtra$2(o2, request);
                    request = "text/plain";
                    ((api.android.content.Intent) o0).setType(request);
                    request = "Share link";
                    request = api.android.content.Intent.createChooser(o0, request);
                    if (view == null) { block = 24; continue; }
                case 10:
                    view = ((api.android.view.View) view).getContext();
                    if (view == null) { block = 24; continue; }
                case 11:
                    ((api.android.content.Context) view).startActivity(request);
                    block = 24; continue;
                case 12:
                    view = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) view).$init();
                    throw (Throwable) view;
                case 13:
                    o0 = api.android.content.Intent.$allocate();
                    request = ((api.x6.VideoIdParser$b$b) request).b();
                    request = api.android.net.Uri.parse(request);
                    o2 = "android.intent.action.VIEW";
                    ((api.android.content.Intent) o0).$init$2(o2, request);
                    iA2 = 0x40000;
                    ((api.android.content.Intent) o0).setFlags(iA2);
                    if (view == null) { block = 24; continue; }
                case 14:
                    view = ((api.android.view.View) view).getContext();
                    if (view == null) { block = 24; continue; }
                case 15:
                    ((api.android.content.Context) view).startActivity(o0);
                    block = 24; continue;
                case 16:
                    if (view == null) { block = 24; continue; }
                case 17:
                    request = ((api.x6.VideoIdParser$b$b) request).b();
                    api.y6.WebViewYouTubePlayer$d.a(view, request);
                    block = 24; continue;
                case 18:
                    iA1 = (request instanceof api.x6.VideoIdParser$b$a ? 1 : 0);
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    block = 24; continue;
                case 20:
                    iA1 = (request instanceof api.x6.VideoIdParser$b$c ? 1 : 0);
                    if (iA1 == 0) { block = 25; continue; }
                case 21:
                    view = ((api.y6.WebViewYouTubePlayer$b) self).a;
                    view = ((api.y6.WebViewYouTubePlayer$c) view).getYoutubePlayer();
                    request = bridge.Runtime.cast(request, api.x6.VideoIdParser$b$c.class);
                    o0 = ((api.x6.VideoIdParser$b$c) request).a();
                    i2 = Float.floatToRawIntBits(((api.x6.VideoIdParser$b$c) request).b());
                    ((api.u6.YouTubePlayer) view).h(o0, Float.intBitsToFloat(i2));
                    view = ((api.y6.WebViewYouTubePlayer$b) self).a;
                    view = ((api.y6.WebViewYouTubePlayer$c) view).getListeners();
                    o0 = ((api.y6.WebViewYouTubePlayer$b) self).a;
                    view = ((api.java.lang.Iterable) view).iterator();
                case 22:
                    i2 = ((api.java.util.Iterator) view).hasNext();
                    if (i2 == 0) { block = 24; continue; }
                case 23:
                    o2 = ((api.java.util.Iterator) view).next();
                    o2 = bridge.Runtime.cast(o2, api.v6.YouTubePlayerListener.class);
                    o3 = ((api.y6.WebViewYouTubePlayer$c) o0).getYoutubePlayer();
                    o4 = ((api.x6.VideoIdParser$b$c) request).a();
                    ((api.v6.YouTubePlayerListener) o2).h(o3, o4);
                    block = 22; continue;
                case 24:
                    return i1;
                case 25:
                    view = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) view).$init();
                    throw (Throwable) view;
            }
        }
    }
}
