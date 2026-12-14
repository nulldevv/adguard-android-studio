package o2;
import t7.a;
import o2.w0$d;
import o2.w0;
import o2.b0;
import o2.N0$b;
import o2.N0$a;
import o2.N0;
import J.l;
import J.i;

/** NetworkSettingsCatalog.kt */
public final class b0$c$a extends kotlin.jvm.internal.r implements a {
    public final b0 e;
    public final boolean i;

    public b0$c$a(b0 item, boolean flag) {
        super(0);
        this.e = item;
        this.i = flag;
    }

    public final N0 a() {
        b0 item = this.e;
        i item2 = b0.c(item);
        boolean flag = this.i;
        item2.R7(flag);
        b0 item3 = this.e;
        i item4 = b0.c(item3);
        l item5 = item4.B4();
        boolean flag2 = item5.d();
        if (flag2) {
            N0$a item6 = N0$a.a;
            return item6;
        }
        w0$d item7 = w0$d.a;
        N0$b item8 = new N0$b((w0) item7);
        return item8;
    }

    public Object invoke() {
        N0 item = this.a();
        return item;
    }
}
