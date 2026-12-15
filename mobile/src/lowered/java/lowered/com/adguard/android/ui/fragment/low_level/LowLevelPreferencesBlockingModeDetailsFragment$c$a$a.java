package lowered.com.adguard.android.ui.fragment.low_level;

/** InputExtensions.kt (com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$a$a) */
public final class LowLevelPreferencesBlockingModeDetailsFragment$c$a$a {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment; */
    public Object i;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$a$a) self).i = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** afterTextChanged(Landroid/text/Editable;)V */
    public static void afterTextChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$a$a) self).e;
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).getTrimmedText();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    o0 = api.G5.Networker.n;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i0 = api.G5.NetworkerCommonPart.f(o0, arg1, i3, i1, o2);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$a$a) self).e;
                    o0 = ((api.android.view.View) arg1).getContext();
                    i1 = api.e.l.An;
                    o0 = ((api.android.content.Context) o0).getString(i1);
                    o1 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).z(o0, i1);
                    block = 7; continue;
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$a$a) self).e;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).v();
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$c$a$a) self).i;
                    api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.J(o0, arg1);
                case 7:
                    return;
            }
        }
    }

    /** beforeTextChanged(Ljava/lang/CharSequence;III)V */
    public static void beforeTextChanged(Object self, Object text, int start, int count, int after) throws Throwable {
        return;
    }

    /** onTextChanged(Ljava/lang/CharSequence;III)V */
    public static void onTextChanged(Object self, Object text, int start, int before, int count) throws Throwable {
        return;
    }
}
