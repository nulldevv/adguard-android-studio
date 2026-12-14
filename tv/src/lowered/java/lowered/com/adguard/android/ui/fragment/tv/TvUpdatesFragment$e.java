package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvUpdatesFragment$e */
public final class TvUpdatesFragment$e {
    /** Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$e) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Li/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = (arg1 instanceof api.i.a$a ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$e) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.v(arg1);
                    if (arg1 == null) { block = 9; continue; }
                case 2:
                    o0 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.AppUpdateDownloaded;
                    ((api.F4.a) arg1).a(o0);
                    block = 9; continue;
                case 3:
                    i0 = (arg1 instanceof api.i.a$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$e) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.v(arg1);
                    if (arg1 == null) { block = 9; continue; }
                case 5:
                    o0 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.Downloading;
                    ((api.F4.a) arg1).a(o0);
                    block = 9; continue;
                case 6:
                    iA1 = (arg1 instanceof api.i.a$b ? 1 : 0);
                    if (iA1 == 0) { block = 9; continue; }
                case 7:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$e) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.v(arg1);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    o0 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$b.AppUpdateDownloadError;
                    ((api.F4.a) arg1).a(o0);
                case 9:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.i.a.class);
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$e) self).a(arg1);
        arg1 = api.m6.E.a;
        return arg1;
    }
}
