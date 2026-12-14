package W1;

/** R8$$SyntheticClass */
public final class A implements Runnable {
    public final com.adguard.android.ui.fragment.preferences.AppLanguageFragment e;
    public final J2.a$a i;

    public A(com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment, J2.a$a item) {
        this.e = appLanguageFragment;
        this.i = item;
    }

    public final void run() {
        com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment = this.e;
        J2.a$a item = this.i;
        com.adguard.android.ui.fragment.preferences.AppLanguageFragment$d.a(appLanguageFragment, item);
    }
}
