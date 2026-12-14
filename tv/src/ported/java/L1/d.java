package L1;

/** R8$$SyntheticClass */
public final class d implements Runnable {
    public final com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT e;
    public final int i;
    public final int j;

    public d(com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT tVConstructLEIT, int value, int value2) {
        this.e = tVConstructLEIT;
        this.i = value;
        this.j = value2;
    }

    public final void run() {
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT tVConstructLEIT = this.e;
        int value = this.i;
        int value2 = this.j;
        com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistAddItemFragment.s(tVConstructLEIT, value, value2);
    }
}
