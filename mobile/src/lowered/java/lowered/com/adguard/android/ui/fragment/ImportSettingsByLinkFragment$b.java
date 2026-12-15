package lowered.com.adguard.android.ui.fragment;

/** ImportSettingsByLinkFragment.kt (com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b) */
public final class ImportSettingsByLinkFragment$b {
    /** LI2/L$d; */
    public Object settingKey;
    /** Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment; */
    public Object h;

    /** <init>(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;LI2/L$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "title";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b) self).h = arg1;
        o2 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b$a.$allocate();
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b$a) o2).$init(arg3, arg4, arg5);
        o4 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b$b.$allocate();
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b$b) o4).$init(arg2);
        i7 = 26;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$v) o1).$init(o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b) self).settingKey = arg2;
        return;
    }

    /** <init>(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;LI2/L$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, iA4 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg6 & 4;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    o5 = o0;
                    block = 3; continue;
                case 2:
                    o5 = arg4;
                case 3:
                    iA4 = arg6 & 8;
                    if (iA4 == 0) { block = 5; continue; }
                case 4:
                    o6 = o0;
                    block = 6; continue;
                case 5:
                    o6 = arg5;
                case 6:
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b) o1).$init(o2, o3, o4, o5, o6);
                    return;
            }
        }
    }

    /** i()LI2/L$d; */
    public static Object getSettingKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$b) self).settingKey;
        return o0;
    }
}
