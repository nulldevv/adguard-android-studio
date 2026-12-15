package lowered.com.adguard.android.ui.fragment.protection.private_browser;

/** CreateBrowserWidgetFragment.kt (com.adguard.android.ui.fragment.protection.private_browser.CreateBrowserWidgetFragment) */
public final class CreateBrowserWidgetFragment {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.w0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.f.O2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
                    view = ((api.android.view.View) view).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    i0 = api.e.l.Vy;
                    i1 = 0;
                    o1 = null;
                    o2 = new api.java.lang.Object[i1];
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    view = null;
                    block = 3; continue;
                case 2:
                    o1 = api.java.util.Arrays.copyOf(o2, i1);
                    view = ((api.android.content.Context) view).getString(i0, o1);
                    i0 = 63;
                    view = api.androidx.core.text.HtmlCompat.fromHtml(view, i0);
                case 3:
                    ((api.android.widget.TextView) savedInstanceState).setText(view);
                    return;
            }
        }
    }
}
