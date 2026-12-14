package I2;
import I2.w;
import C.d;
import C.a;

/** ExtensionsViewModel.kt */
public final class w$h extends kotlin.jvm.internal.r implements t7.a {
    public final w e;
    public final a i;

    public w$h(w item, a item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Integer a() {
        w item = this.e;
        d item2 = w.h(item);
        a item3 = this.i;
        int value = item2.g0(item3);
        return Integer.valueOf(value);
    }

    public Object invoke() {
        Integer integer = this.a();
        return integer;
    }
}
