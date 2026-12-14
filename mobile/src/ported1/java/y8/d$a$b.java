package y8;

/** DeserializedClassDescriptor.kt */
public final class d$a$b extends kotlin.jvm.internal.r implements t7.a {
    public final y8.d$a e;

    public d$a$b(y8.d$a item) {
        super(0);
        this.e = item;
    }

    public final java.util.Collection a() {
        y8.d$a item = this.e;
        t8.d item2 = t8.d.o;
        t8.h$a item3 = t8.h.a;
        kotlin.jvm.functions.Function1 function1 = item3.a();
        R7.d item4 = R7.d.WHEN_GET_ALL_DESCRIPTORS;
        return ((y8.h) item).j(item2, function1, (R7.b) item4);
    }

    public Object invoke() {
        java.util.Collection collection = this.a();
        return collection;
    }
}
