package T8;

/** ChannelFlow.kt */
public final class v implements S8.f {
    public final j7.g e;
    public final Object i;
    public final kotlin.jvm.functions.Function2 j;

    public v(S8.f item, j7.g item2) {
        this.e = item2;
        Object object = U8.J.b(item2);
        this.i = object;
        T8.v$a item3 = new T8.v$a(item, (j7.d) null);
        this.j = item3;
    }

    public Object emit(Object object, j7.d item) {
        j7.g item2 = this.e;
        Object object2 = this.i;
        kotlin.jvm.functions.Function2 function2 = this.j;
        Object object3 = T8.e.b(item2, object, object2, function2, item);
        Object object4 = k7.b.d();
        if (object3 != object4) {
            e7.E item3 = e7.E.a;
            return item3;
        }
        return object3;
    }
}
