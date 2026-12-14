package a8;

/** Builders.kt */
public final class r extends a8.a {
    public final kotlin.jvm.functions.Function2 e;

    public r(kotlin.jvm.functions.Function2 function2) {
        super();
        this.e = function2;
    }

    public Object c(a8.f item, r6.d item2) {
        kotlin.jvm.functions.Function2 function2 = this.e;
        Object object = function2.invoke((Object) item, (Object) item2);
        Object object2 = s6.b.d();
        if (object != object2) {
            m6.E item3 = m6.E.a;
            return item3;
        }
        return object;
    }
}
