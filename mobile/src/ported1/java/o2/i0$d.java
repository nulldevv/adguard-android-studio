package o2;
import t7.a;
import o2.i0;
import o2.F0$f;
import o2.F0;
import I0.d;
import I0.c;

/** ProxySettingsCatalog.kt */
public final class i0$d extends kotlin.jvm.internal.r implements a {
    public final i0 e;

    public i0$d(i0 item) {
        super(0);
        this.e = item;
    }

    public final F0 a() {
        i0 item = this.e;
        d item2 = i0.d(item);
        c item3 = item2.h5();
        if (item3 == null) {
            return null;
        }
        String text = item3.f();
        if (text == null) {
            return null;
        }
        F0$f item4 = new F0$f(text, text);
        return item4;
    }

    public Object invoke() {
        F0 item = this.a();
        return item;
    }
}
