package lowered.com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt (com.adguard.android.ui.fragment.preferences.PreferencesFragment$t) */
public final class PreferencesFragment$t {
    /** Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$t) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Boolean; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$t) self).e;
                    o0 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment.C(o0);
                    o0 = ((api.R2.SettingsSearchViewModel) o0).getConfigurationLiveData();
                    o0 = ((api.androidx.lifecycle.LiveData) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.C5.OptionalHolder.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.R2.SettingsSearchViewModel$b.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.R2.SettingsSearchViewModel$b) o0).a();
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                    block = 9; continue;
                case 8:
                    i0 = 1;
                case 9:
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$t) self).invoke();
        return o0;
    }
}
