package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$j) */
public final class TvDialogDnsServersListFragment$j {

    /** <init>(LB6/o;LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object bindViewHolder, Object copy, Object areItemsTheSame, Object areContentsTheSame) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "bindViewHolder";
        api.kotlin.jvm.internal.Intrinsics.f(bindViewHolder, o0);
        i2 = api.e.f.v0;
        o3 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$j$a.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$j$a) o3).$init(bindViewHolder);
        i8 = 32;
        i9 = 0;
        o9 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        o4 = copy;
        o5 = areItemsTheSame;
        o6 = areContentsTheSame;
        ((api.L3.RecyclerEntities$p) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        return;
    }

    /** <init>(LB6/o;LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                case 2:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = o0;
                case 6:
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$j) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }
}
