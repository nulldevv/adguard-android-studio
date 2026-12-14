package lowered.y6;

/** y6.c$b */
public final class c$b {
    /** Ly6/c; */
    public Object a;

    /** <init>(Ly6/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.y6.c$b) self).a = arg1;
        ((api.android.webkit.WebViewClient) self).$init();
        return;
    }

    /** shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z */
    public static int shouldOverrideUrlLoading(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x6.g.a;
                    i1 = 0;
                    o1 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.webkit.WebResourceRequest) arg2).getUrl();
                    block = 3; continue;
                case 2:
                    arg2 = o1;
                case 3:
                    arg2 = api.java.lang.String.valueOf(arg2);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.android.webkit.WebView) arg1).getHitTestResult();
                case 5:
                    arg2 = ((api.x6.g) o0).c(arg2, o1);
                    i0 = (arg2 instanceof api.x6.g$b$b ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 18; continue; }
                case 6:
                    arg2 = bridge.Runtime.cast(arg2, api.x6.g$b$b.class);
                    o0 = ((api.x6.g$b$b) arg2).a();
                    o2 = api.y6.c$b$a.a;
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
                    arg2 = ((api.x6.g$b$b) arg2).b();
                    ((api.android.content.Intent) o0).putExtra$2(o2, arg2);
                    arg2 = "text/plain";
                    ((api.android.content.Intent) o0).setType(arg2);
                    arg2 = "Share link";
                    arg2 = api.android.content.Intent.createChooser(o0, arg2);
                    if (arg1 == null) { block = 24; continue; }
                case 10:
                    arg1 = ((api.android.view.View) arg1).getContext();
                    if (arg1 == null) { block = 24; continue; }
                case 11:
                    ((api.android.content.Context) arg1).startActivity(arg2);
                    block = 24; continue;
                case 12:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 13:
                    o0 = api.android.content.Intent.$allocate();
                    arg2 = ((api.x6.g$b$b) arg2).b();
                    arg2 = api.android.net.Uri.parse(arg2);
                    o2 = "android.intent.action.VIEW";
                    ((api.android.content.Intent) o0).$init$2(o2, arg2);
                    iA2 = 0x40000;
                    ((api.android.content.Intent) o0).setFlags(iA2);
                    if (arg1 == null) { block = 24; continue; }
                case 14:
                    arg1 = ((api.android.view.View) arg1).getContext();
                    if (arg1 == null) { block = 24; continue; }
                case 15:
                    ((api.android.content.Context) arg1).startActivity(o0);
                    block = 24; continue;
                case 16:
                    if (arg1 == null) { block = 24; continue; }
                case 17:
                    arg2 = ((api.x6.g$b$b) arg2).b();
                    api.y6.d.a(arg1, arg2);
                    block = 24; continue;
                case 18:
                    iA1 = (arg2 instanceof api.x6.g$b$a ? 1 : 0);
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    block = 24; continue;
                case 20:
                    iA1 = (arg2 instanceof api.x6.g$b$c ? 1 : 0);
                    if (iA1 == 0) { block = 25; continue; }
                case 21:
                    arg1 = ((api.y6.c$b) self).a;
                    arg1 = ((api.y6.c) arg1).getYoutubePlayer$core_release();
                    arg2 = bridge.Runtime.cast(arg2, api.x6.g$b$c.class);
                    o0 = ((api.x6.g$b$c) arg2).a();
                    i2 = Float.floatToRawIntBits(((api.x6.g$b$c) arg2).b());
                    ((api.u6.e) arg1).h(o0, Float.intBitsToFloat(i2));
                    arg1 = ((api.y6.c$b) self).a;
                    arg1 = ((api.y6.c) arg1).getListeners();
                    o0 = ((api.y6.c$b) self).a;
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 22:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 24; continue; }
                case 23:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.v6.d.class);
                    o3 = ((api.y6.c) o0).getYoutubePlayer$core_release();
                    o4 = ((api.x6.g$b$c) arg2).a();
                    ((api.v6.d) o2).h(o3, o4);
                    block = 22; continue;
                case 24:
                    return i1;
                case 25:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
