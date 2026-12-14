package lowered.com.adguard.android.ui.fragment.protection.private_browser;

/** com.adguard.android.ui.fragment.protection.private_browser.CreateBrowserWidgetFragment */
public final class CreateBrowserWidgetFragment {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.P1.j) self).$init();
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.w0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.f.O2;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    arg1 = ((api.android.view.View) arg1).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = api.e.l.Vy;
                    i1 = 0;
                    o1 = null;
                    o2 = new api.java.lang.Object[i1];
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o1 = api.java.util.Arrays.copyOf(o2, i1);
                    arg1 = ((api.android.content.Context) arg1).getString(i0, o1);
                    i0 = 63;
                    arg1 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, i0);
                case 3:
                    ((api.android.widget.TextView) arg2).setText(arg1);
                    return;
            }
        }
    }
}
