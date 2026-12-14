package c8;

/** Scopes.kt */
public class B extends X7.a implements t6.e {
    public final r6.d k;

    public B(r6.g item, r6.d item2) {
        super(item, true, true);
        this.k = item2;
    }

    public void F0(Object object) {
        r6.d item = this.k;
        Object object2 = X7.A.a(object, item);
        item.resumeWith(object2);
    }

    public final boolean a0() {
        return true;
    }

    public final t6.e getCallerFrame() {
        r6.d item = this.k;
        boolean flag = item instanceof t6.e;
        if (!flag) {
            return null;
        }
        t6.e item2 = (t6.e) item;
        return item2;
    }

    public void v(Object object) {
        r6.d item = this.k;
        r6.d item2 = s6.b.c(item);
        r6.d item3 = this.k;
        Object object2 = X7.A.a(object, item3);
        c8.k.c(item2, object2, (kotlin.jvm.functions.Function1) null, 2, (Object) null);
    }
}
