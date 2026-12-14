package I2;
import m3.P;
import m3.N;
import m3.L;
import e7.l;
import a1.a;
import L.q;
import I2.c0$e;
import I2.c0$d;
import I2.c0$c;
import I2.c0$b;
import I2.c0$a;
import C5.b;

/** UpdateChannelViewModel.kt */
public final class c0 extends androidx.lifecycle.ViewModel {
    public final a a;
    public final q b;
    public final g5.l c;
    public final b d;
    public final L e;
    public boolean f;

    public c0(a settingsManager, q storageImpExManager, N threading) {
        super();
        kotlin.jvm.internal.p.g((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.g((Object) storageImpExManager, "storageImpExManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.a = settingsManager;
        this.b = storageImpExManager;
        g5.l item = new g5.l();
        this.c = item;
        b item2 = new b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.d = item2;
        L item3 = threading.b("update-channel-view-model");
        this.e = item3;
    }

    public static final a a(I2.c0 item) {
        return item.a;
    }

    public static final int b(I2.c0 item, com.adguard.android.storage.UpdateChannel updateChannel) {
        return item.g(updateChannel);
    }

    public static final void c(I2.c0 item) {
        item.j();
    }

    public static final void d(I2.c0 item, boolean flag) {
        item.f = flag;
    }

    private final void j() {
        b item = this.d;
        a item2 = this.a;
        com.adguard.android.storage.UpdateChannel updateChannel = item2.k2();
        boolean flag = this.f;
        c0$a item3 = new c0$a(updateChannel, flag);
        item.e((Object) item3);
        g5.l item4 = this.c;
        b item5 = this.d;
        ((androidx.lifecycle.MutableLiveData) item4).postValue((Object) item5);
    }

    public final String e() {
        q item = this.b;
        return item.a();
    }

    public final g5.l f() {
        return this.c;
    }

    public final int g(com.adguard.android.storage.UpdateChannel updateChannel) {
        int[] array = c0$b.a;
        int value = ((Enum) updateChannel).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return 1;
        }
        if (value2 == 2) {
            return 2;
        }
        if (value2 != 3) {
            l item = new l();
            throw item;
        }
        return 3;
    }

    public final void h() {
        L item = this.e;
        c0$c item2 = new c0$c(this);
        ((P) item).d((t7.a) item2);
    }

    public final void i() {
        L item = this.e;
        c0$d item2 = new c0$d(this);
        ((P) item).d((t7.a) item2);
    }

    public final void k(com.adguard.android.storage.UpdateChannel channel) {
        kotlin.jvm.internal.p.g((Object) channel, "channel");
        L item = this.e;
        c0$e item2 = new c0$e(this, channel);
        ((P) item).d((t7.a) item2);
    }
}
