package S8;

/** Builders.kt */
public final class r extends S8.a {
    public final kotlin.jvm.functions.Function2 e;

    public r(kotlin.jvm.functions.Function2 function2) {
        super();
        this.e = function2;
    }

    public Object c(S8.f item, j7.d item2) {
        kotlin.jvm.functions.Function2 function2 = this.e;
        Object object = function2.invoke((Object) item, (Object) item2);
        Object object2 = k7.b.d();
        if (object != object2) {
            e7.E item3 = e7.E.a;
            return item3;
        }
        return object;
    }
}
