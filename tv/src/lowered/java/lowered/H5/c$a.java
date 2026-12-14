package lowered.H5;

/** H5.c$a */
public final class c$a {
    /** LH5/c; */
    public Object a;

    /** <init>(LH5/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.H5.c$a) self).a = arg1;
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
        o0 = ((api.H5.c$a) self).a;
        o0 = api.H5.c.b(o0);
        ((api.E5.b) o0).a();
        return;
    }

    /** onShowCustomView(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V */
    public static void onShowCustomView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "callback";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.android.webkit.WebChromeClient) self).$parent$onShowCustomView(arg1, arg2);
        o0 = ((api.H5.c$a) self).a;
        o0 = ((api.android.view.View) o0).getContext();
        o1 = api.H5.c$a$b.$allocate();
        o2 = ((api.H5.c$a) self).a;
        ((api.H5.c$a$b) o1).$init(o2, o0);
        ((api.android.view.ViewGroup) o1).addView(arg1);
        i0 = 1;
        ((api.android.view.View) arg1).setKeepScreenOn(i0);
        arg1 = ((api.H5.c$a) self).a;
        arg1 = api.H5.c.b(arg1);
        o0 = api.H5.c$a$a.$allocate();
        ((api.H5.c$a$a) o0).$init(arg2);
        ((api.E5.b) arg1).b(o1, o0);
        return;
    }
}
