package S8;

/** Distinct.kt */
public final class d implements S8.e {
    public final S8.e e;
    public final kotlin.jvm.functions.Function1 i;
    public final kotlin.jvm.functions.Function2 j;

    public d(S8.e item, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function2 function2) {
        this.e = item;
        this.i = function1;
        this.j = function2;
    }

    public Object collect(S8.f item, j7.d item2) {
        kotlin.jvm.internal.G item3 = new kotlin.jvm.internal.G();
        U8.F item4 = T8.o.a;
        item3.e = item4;
        S8.e item5 = this.e;
        S8.d$a item6 = new S8.d$a(this, item3, item);
        Object object = item5.collect((S8.f) item6, item2);
        Object object2 = k7.b.d();
        if (object != object2) {
            e7.E item7 = e7.E.a;
            return item7;
        }
        return object;
    }
}
