package lowered.com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt (com.adguard.android.ui.fragment.ApplySettingsFragment$a) */
public final class ApplySettingsFragment$a {
    /** LI2/j$c; */
    public Object settingKey;
    /** Lcom/adguard/android/ui/fragment/ApplySettingsFragment; */
    public Object h;

    /** <init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "settingKey";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "title";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) self).h = arg1;
        o2 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a$a) o2).$init(arg3, arg4, arg1, arg2);
        o4 = api.com.adguard.android.ui.fragment.ApplySettingsFragment$a$b.$allocate();
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a$b) o4).$init(arg2);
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
        ((api.N4.RecyclerEntities$o) o1).$init(o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) self).settingKey = arg2;
        return;
    }

    /** <init>(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    iA4 = 0;
                    arg4 = null;
                case 2:
                    ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** i()LI2/j$c; */
    public static Object getSettingKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.ApplySettingsFragment$a) self).settingKey;
        return o0;
    }
}
