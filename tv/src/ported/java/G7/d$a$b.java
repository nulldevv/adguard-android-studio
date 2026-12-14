package G7;

/** DeserializedClassDescriptor.kt */
public final class d$a$b extends kotlin.jvm.internal.r implements B6.a {
    public final G7.d$a e;

    public d$a$b(G7.d$a item) {
        super(0);
        this.e = item;
    }

    public final java.util.Collection a() {
        G7.d$a item = this.e;
        B7.d item2 = B7.d.o;
        B7.h$a item3 = B7.h.a;
        kotlin.jvm.functions.Function1 function1 = item3.a();
        Z6.d item4 = Z6.d.WHEN_GET_ALL_DESCRIPTORS;
        return ((G7.h) item).j(item2, function1, (Z6.b) item4);
    }

    public Object invoke() {
        java.util.Collection collection = this.a();
        return collection;
    }
}
