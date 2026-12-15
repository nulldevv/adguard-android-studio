package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogAboutQrFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) */
public final class TvDialogAboutQrFragment {
    /** Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$a; */
    public static Object l;
    /** Lm6/g; */
    public Object links;
    /** Lm6/g; */
    public Object settingsManager;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment.l = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$d) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) self).links = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$e) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) self).settingsManager = o0;
        return;
    }

    /** r()Ls1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) self).links;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.s1.Links.class);
        return o0;
    }

    /** s()LU0/a; */
    public static Object getSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) self).settingsManager;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.U0.SettingsManager.class);
        return o0;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.h;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.F1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
                    i0 = api.e.e.i1;
                    view = ((api.android.view.View) view).findViewById(i0);
                    o1 = view;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    view = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i0 = 0;
                    o0 = null;
                    if (view == null) { block = 2; continue; }
                case 1:
                    o2 = "show_strategy";
                    view = ((api.android.os.Bundle) view).getSerializable(o2);
                    block = 3; continue;
                case 2:
                    view = o0;
                case 3:
                    i2 = (view instanceof api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$b ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o0 = view;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$b.class);
                case 5:
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    ((api.G3.TvDialogFragment) self).dismiss();
                    return;
                case 7:
                    view = api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$c.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    iA1 = ((int[]) view)[i0];
                    i0 = 1;
                    if (iA1 == i0) { block = 13; continue; }
                case 8:
                    i0 = 2;
                    if (iA1 == i0) { block = 12; continue; }
                case 9:
                    i0 = 3;
                    if (iA1 == i0) { block = 11; continue; }
                case 10:
                    block = 14; continue;
                case 11:
                    iA1 = api.e.j.N2;
                    ((api.android.widget.TextView) savedInstanceState).setText(iA1);
                    o0 = api.c4.QRCodeGenerator.a;
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    view = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) self).getLinks();
                    o2 = ((api.s1.Links) view).F();
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.c4.QRCodeGenerator.d(o0, o1, o2, i3, i4, o5);
                    block = 14; continue;
                case 12:
                    iA1 = api.e.j.M2;
                    ((api.android.widget.TextView) savedInstanceState).setText(iA1);
                    o0 = api.c4.QRCodeGenerator.a;
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    view = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) self).getLinks();
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) self).getSettingsManager();
                    savedInstanceState = ((api.U0.SettingsManager) savedInstanceState).V();
                    savedInstanceState = ((api.com.adguard.android.storage.UpdateChannel) savedInstanceState).getChannelName();
                    o2 = "tv_about";
                    o2 = ((api.s1.Links) view).B(o2, savedInstanceState);
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.c4.QRCodeGenerator.d(o0, o1, o2, i3, i4, o5);
                    block = 14; continue;
                case 13:
                    iA1 = api.e.j.L2;
                    ((api.android.widget.TextView) savedInstanceState).setText(iA1);
                    o0 = api.c4.QRCodeGenerator.a;
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    view = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) self).getLinks();
                    o2 = ((api.s1.Links) view).h();
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.c4.QRCodeGenerator.d(o0, o1, o2, i3, i4, o5);
                case 14:
                    return;
            }
        }
    }
}
