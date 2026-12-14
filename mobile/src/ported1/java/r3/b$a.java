package r3;

/** Subject.kt */
public final class b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final q3.b e;
    public final kotlin.jvm.functions.Function2 i;

    public b$a(q3.b item, kotlin.jvm.functions.Function2 function2) {
        super(2);
        this.e = item;
        this.i = function2;
    }

    public final void a(Object type, Object object) {
        kotlin.jvm.internal.p.g(type, "type");
        q3.b item = this.e;
        kotlin.jvm.functions.Function2 function2 = this.i;
        r3.b$a$a item2 = new r3.b$a$a(function2, type, object);
        item.a((t7.a) item2);
    }

    public Object invoke(Object object, Object object2) {
        this.a(object, object2);
        e7.E item = e7.E.a;
        return item;
    }
}
