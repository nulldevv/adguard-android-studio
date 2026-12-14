package b8;

/** ChannelFlow.kt */
public final class v implements a8.f {
    public final r6.g e;
    public final Object i;
    public final kotlin.jvm.functions.Function2 j;

    public v(a8.f item, r6.g item2) {
        this.e = item2;
        Object object = c8.J.b(item2);
        this.i = object;
        b8.v$a item3 = new b8.v$a(item, (r6.d) null);
        this.j = item3;
    }

    public Object emit(Object object, r6.d item) {
        r6.g item2 = this.e;
        Object object2 = this.i;
        kotlin.jvm.functions.Function2 function2 = this.j;
        Object object3 = b8.e.b(item2, object, object2, function2, item);
        Object object4 = s6.b.d();
        if (object3 != object4) {
            m6.E item3 = m6.E.a;
            return item3;
        }
        return object3;
    }
}
