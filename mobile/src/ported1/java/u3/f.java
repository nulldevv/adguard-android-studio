package u3;

/** RequestedData.kt */
public abstract class f {
    public f() {}

    public f(kotlin.jvm.internal.h item) {
        this();
    }

    public final Object a() {
        boolean flag = this instanceof u3.f$b;
        if (!flag) {
            boolean flag2 = this instanceof u3.f$a;
            if (!flag2) {
                e7.l item = new e7.l();
                throw item;
            }
            u3.f$a item2 = (u3.f$a) this;
            m3.s item3 = item2.b();
            return item3.c();
        }
        u3.f$b item4 = (u3.f$b) this;
        Object object = item4.b();
        return object;
    }
}
