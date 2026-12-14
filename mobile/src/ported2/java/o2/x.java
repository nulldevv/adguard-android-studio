package o2;

/** R8$$SyntheticClass */
public final class x implements Runnable {
    public final o2.z0 e;
    public final android.app.Activity i;
    public final com.adguard.android.storage.Theme j;
    public final boolean k;
    public final com.adguard.android.storage.Theme l;
    public final m3.e m;

    public x(o2.z0 item, android.app.Activity activity, com.adguard.android.storage.Theme theme, boolean flag, com.adguard.android.storage.Theme theme2, m3.e item2) {
        this.e = item;
        this.i = activity;
        this.j = theme;
        this.k = flag;
        this.l = theme2;
        this.m = item2;
    }

    public final void run() {
        o2.z0 item = this.e;
        android.app.Activity activity = this.i;
        com.adguard.android.storage.Theme theme = this.j;
        boolean flag = this.k;
        com.adguard.android.storage.Theme theme2 = this.l;
        m3.e item2 = this.m;
        o2.v$c.a(item, activity, theme, flag, theme2, item2);
    }
}
