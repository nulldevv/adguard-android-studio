package e7;

/** LazyJavaScope.kt */
public final class j$c extends kotlin.jvm.internal.r implements B6.a {
    public final e7.j e;

    public j$c(e7.j item) {
        super(0);
        this.e = item;
    }

    public final java.util.Collection a() {
        e7.j item = this.e;
        B7.d item2 = B7.d.o;
        B7.h$a item3 = B7.h.a;
        kotlin.jvm.functions.Function1 function1 = item3.a();
        java.util.List list = item.m(item2, function1);
        return list;
    }

    public Object invoke() {
        java.util.Collection collection = this.a();
        return collection;
    }
}
