package o2;
import o2.g;
import m.b;
import e7.E;

/** AutomationSettingsCatalog.kt */
public final class g$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final g e;

    public g$b(g item) {
        super(1);
        this.e = item;
    }

    public final void a(boolean flag) {
        g item = this.e;
        b item2 = g.c(item);
        item2.G8(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        E item2 = E.a;
        return item2;
    }
}
