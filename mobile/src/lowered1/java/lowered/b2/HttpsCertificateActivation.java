package lowered.b2;

/** HttpsCertificateActivation.kt (b2.q) */
public final class HttpsCertificateActivation {

    /** a(Landroidx/fragment/app/Fragment;)V */
    public static void a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    o2 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.g(o2, o0);
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidROrNewer();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.com.adguard.android.ui.activity.HttpsCaActivationActivity.x;
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = arg1;
                    api.com.adguard.android.ui.activity.HttpsCaActivationActivity$a.d(o1, o2, i3, o4, i5, o6);
                    return;
                case 2:
                    o8 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o8 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    try {
                        o7 = api.g5.Navigation.a;
                        o9 = api.com.adguard.android.ui.activity.HttpsCaInstallationActivity.class;
                        i14 = 60;
                        i15 = 0;
                        o15 = null;
                        i10 = 0;
                        o10 = null;
                        i11 = 0;
                        o11 = null;
                        i12 = 0;
                        o12 = null;
                        i13 = 0;
                        o13 = null;
                        api.g5.Navigation.x(o7, o8, o9, o10, o11, o12, i13, i14, o15);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 8; continue;
                case 6:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).getView();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o1).$init(o0);
                    i0 = api.e.l.zk;
                    o0 = ((api.a5.AbstractSnackBuilder) o1).r(i0);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) o0).y();
                case 8:
                    return;
            }
        }
    }
}
