package v3;

/** VpnPrepareViewModel.kt */
public final class c extends androidx.lifecycle.ViewModel {
    public v3.c$a a;

    public c() {
        super();
        v3.c$a item = v3.c$a.NotShown;
        this.a = item;
    }

    public final boolean a() {
        v3.c$a item = this.a;
        v3.c$a item2 = v3.c$a.Shown;
        if (item != item2) {
            return false;
        }
        return true;
    }

    public final void b() {
        v3.c$a item = v3.c$a.Shown;
        this.a = item;
    }
}
