package o2;
import t7.a;
import o2.a0;
import o2.F0$g;
import o2.F0;
import f7.q;
import e.l;
import Y0.c;

/** LowLevelSettingsCatalog.kt */
public final class a0$X0 extends kotlin.jvm.internal.r implements a {
    public final a0 e;

    public a0$X0(a0 item) {
        super(0);
        this.e = item;
    }

    public final F0 a() {
        int value = l.Um;
        a0 item = this.e;
        c item2 = a0.n(item);
        long value2 = item2.h1();
        Long item3 = Long.valueOf(value2);
        java.util.List list = q.e((Object) item3);
        F0$g item4 = new F0$g(value, list);
        return item4;
    }

    public Object invoke() {
        F0 item = this.a();
        return item;
    }
}
