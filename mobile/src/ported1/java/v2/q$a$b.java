package v2;

/** RelatedToCreateShorcutXiaomiExtensions.kt */
public final class q$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.app.Activity e;
    public final int i;
    public final t7.a j;

    public q$a$b(android.app.Activity activity, int value, t7.a item) {
        super(1);
        this.e = activity;
        this.i = value;
        this.j = item;
    }

    public final void a(E4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        android.app.Activity activity = this.e;
        int value = this.i;
        v2.q$a$b$a item2 = new v2.q$a$b$a(activity, value);
        item.q((kotlin.jvm.functions.Function1) item2);
        t7.a item3 = this.j;
        int value2 = this.i;
        v2.q$a$b$b item4 = new v2.q$a$b$b(item3, value2);
        item.o((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        E4.b item = (E4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
