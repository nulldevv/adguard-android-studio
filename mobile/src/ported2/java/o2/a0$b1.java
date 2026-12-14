package o2;
import o2.a0;
import o2.F0$g;
import o2.F0;
import l1.a;
import f7.q;
import e.l;

/** LowLevelSettingsCatalog.kt */
public final class a0$b1 extends kotlin.jvm.internal.r implements t7.a {
    public final a0 e;

    public a0$b1(a0 item) {
        super(0);
        this.e = item;
    }

    public final F0 a() {
        int value = l.Tm;
        a0 item = this.e;
        a item2 = a0.q(item);
        int value2 = item2.m0();
        Integer integer = Integer.valueOf(value2);
        java.util.List list = q.e((Object) integer);
        F0$g item3 = new F0$g(value, list);
        return item3;
    }

    public Object invoke() {
        F0 item = this.a();
        return item;
    }
}
