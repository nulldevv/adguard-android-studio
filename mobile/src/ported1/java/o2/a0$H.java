package o2;
import y.c;
import t7.a;
import o2.a0;
import o2.F0$g;
import o2.F0;
import f7.q;
import e.l;

/** LowLevelSettingsCatalog.kt */
public final class a0$H extends kotlin.jvm.internal.r implements a {
    public final a0 e;

    public a0$H(a0 item) {
        super(0);
        this.e = item;
    }

    public final F0 a() {
        int value = l.qn;
        a0 item = this.e;
        c item2 = a0.i(item);
        long value2 = item2.f1();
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
