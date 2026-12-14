package W1;

/** R8$$SyntheticClass */
public final class S0 implements Runnable {
    public final com.adguard.android.ui.fragment.preferences.PreferencesFragment e;
    public final I2.P$a i;
    public final androidx.fragment.app.FragmentActivity j;

    public S0(com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment, I2.P$a item, androidx.fragment.app.FragmentActivity fragmentActivity) {
        this.e = preferencesFragment;
        this.i = item;
        this.j = fragmentActivity;
    }

    public final void run() {
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment = this.e;
        I2.P$a item = this.i;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.j;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$z$a$a.a(preferencesFragment, item, fragmentActivity);
    }
}
