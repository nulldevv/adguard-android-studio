package u2;

/** Subject.kt */
public final class b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final t2.b e;
    public final kotlin.jvm.functions.Function2 i;

    public b$a(t2.b item, kotlin.jvm.functions.Function2 function2) {
        super(2);
        this.e = item;
        this.i = function2;
    }

    public final void a(Object type, Object object) {
        kotlin.jvm.internal.p.f(type, "type");
        t2.b item = this.e;
        kotlin.jvm.functions.Function2 function2 = this.i;
        u2.b$a$a item2 = new u2.b$a$a(function2, type, object);
        item.a((B6.a) item2);
    }

    public Object invoke(Object object, Object object2) {
        this.a(object, object2);
        m6.E item = m6.E.a;
        return item;
    }
}
