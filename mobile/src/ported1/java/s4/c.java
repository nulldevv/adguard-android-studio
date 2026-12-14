package s4;

/** VpnPrepareViewModel.kt */
public final class c extends androidx.lifecycle.ViewModel {
    public s4.c$a a;

    public c() {
        super();
        s4.c$a item = s4.c$a.NotShown;
        this.a = item;
    }

    public final boolean a() {
        s4.c$a item = this.a;
        s4.c$a item2 = s4.c$a.Shown;
        if (item != item2) {
            return false;
        }
        return true;
    }

    public final void b() {
        s4.c$a item = s4.c$a.Shown;
        this.a = item;
    }
}
