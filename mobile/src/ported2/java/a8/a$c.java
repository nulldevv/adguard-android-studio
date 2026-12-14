package a8;

/** AbstractSignatureParts.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a8.a e;
    public final a8.a$a i;

    public a$c(a8.a item, a8.a$a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(Object object) {
        kotlin.jvm.internal.p.g(object, "$this$extractNullability");
        a8.a item = this.e;
        a8.a$a item2 = this.i;
        E8.i item3 = item2.b();
        boolean flag = item.h(object, item3);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        Boolean item = this.a(object);
        return item;
    }
}
