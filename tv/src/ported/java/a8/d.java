package a8;

/** Distinct.kt */
public final class d implements a8.e {
    public final a8.e e;
    public final kotlin.jvm.functions.Function1 i;
    public final kotlin.jvm.functions.Function2 j;

    public d(a8.e item, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function2 function2) {
        this.e = item;
        this.i = function1;
        this.j = function2;
    }

    public Object collect(a8.f item, r6.d item2) {
        kotlin.jvm.internal.F item3 = new kotlin.jvm.internal.F();
        c8.F item4 = b8.o.a;
        item3.e = item4;
        a8.e item5 = this.e;
        a8.d$a item6 = new a8.d$a(this, item3, item);
        Object object = item5.collect((a8.f) item6, item2);
        Object object2 = s6.b.d();
        if (object != object2) {
            m6.E item7 = m6.E.a;
            return item7;
        }
        return object;
    }
}
