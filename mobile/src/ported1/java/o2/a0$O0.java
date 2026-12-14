package o2;
import t7.a;
import o2.a0;
import o2.F0$g;
import o2.F0;
import f7.q;
import e.l;
import Y0.c;

/** LowLevelSettingsCatalog.kt */
public final class a0$O0 extends kotlin.jvm.internal.r implements a {
    public final a0 e;

    public a0$O0(a0 item) {
        super(0);
        this.e = item;
    }

    public final F0 a() {
        int value = l.Dp;
        a0 item = this.e;
        c item2 = a0.n(item);
        int value2 = item2.K0();
        Integer integer = Integer.valueOf(value2);
        a0 item3 = this.e;
        c item4 = a0.n(item3);
        int value3 = item4.V();
        Integer integer2 = Integer.valueOf(value3);
        Integer[] array = new Integer[] {integer, integer2};
        java.util.List list = q.p((Object[]) array);
        F0$g item5 = new F0$g(value, list);
        return item5;
    }

    public Object invoke() {
        F0 item = this.a();
        return item;
    }
}
