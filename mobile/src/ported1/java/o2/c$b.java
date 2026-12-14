package o2;
import o2.c;
import m.b;
import e7.E;

/** AdvancedSettingsCatalog.kt */
public final class c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final c e;

    public c$b(c item) {
        super(1);
        this.e = item;
    }

    public final void a(boolean flag) {
        c item = this.e;
        b item2 = c.d(item);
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
