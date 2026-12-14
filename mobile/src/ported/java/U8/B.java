package U8;

/** Scopes.kt */
public class B extends P8.a implements l7.e {
    public final j7.d k;

    public B(j7.g item, j7.d item2) {
        super(item, true, true);
        this.k = item2;
    }

    public void F0(Object object) {
        j7.d item = this.k;
        Object object2 = P8.A.a(object, item);
        item.resumeWith(object2);
    }

    public final boolean Z() {
        return true;
    }

    public final l7.e getCallerFrame() {
        j7.d item = this.k;
        boolean flag = item instanceof l7.e;
        if (!flag) {
            return null;
        }
        l7.e item2 = (l7.e) item;
        return item2;
    }

    public void u(Object object) {
        j7.d item = this.k;
        j7.d item2 = k7.b.c(item);
        j7.d item3 = this.k;
        Object object2 = P8.A.a(object, item3);
        U8.k.c(item2, object2, (kotlin.jvm.functions.Function1) null, 2, (Object) null);
    }
}
