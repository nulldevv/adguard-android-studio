package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogBindLicenseFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogBindLicenseFragment) */
public final class TvDialogBindLicenseFragment {
    /** Lcom/adguard/android/ui/fragment/tv/TvDialogBindLicenseFragment$a; */
    public static Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogBindLicenseFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogBindLicenseFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.TvDialogBindLicenseFragment.j = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.G3.TvDialogFragment) self).$init();
        return;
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
        iA3 = api.e.f.L;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.h1;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    o1 = view;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    view = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (view == null) { block = 3; continue; }
                case 1:
                    savedInstanceState = "BIND_LICENSE_URL";
                    view = ((api.android.os.BaseBundle) view).getString(savedInstanceState);
                case 2:
                    o2 = view;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    view = null;
                    block = 2; continue;
                case 4:
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    o0 = api.c4.QRCodeGenerator.a;
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.c4.QRCodeGenerator.d(o0, o1, o2, i3, i4, o5);
                case 6:
                    return;
            }
        }
    }
}
