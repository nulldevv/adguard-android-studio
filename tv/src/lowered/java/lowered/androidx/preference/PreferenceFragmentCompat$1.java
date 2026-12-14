package lowered.androidx.preference;

/** androidx.preference.PreferenceFragmentCompat$1 */
public final class PreferenceFragmentCompat$1 {
    /** Landroidx/preference/PreferenceFragmentCompat; */
    public Object this$0;

    /** <init>(Landroidx/preference/PreferenceFragmentCompat;Landroid/os/Looper;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.preference.PreferenceFragmentCompat$1) self).this$0 = arg1;
        ((api.android.os.Handler) self).$init(arg2);
        return;
    }

    /** handleMessage(Landroid/os/Message;)V */
    public static void handleMessage(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.android.os.Message) arg1).what;
                    i0 = 1;
                    if (iA1 == i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.preference.PreferenceFragmentCompat$1) self).this$0;
                    ((api.androidx.preference.PreferenceFragmentCompat) arg1).bindPreferences();
                case 3:
                    return;
            }
        }
    }
}
