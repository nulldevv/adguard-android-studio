package i7;

/** AbstractSignatureParts.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final i7.a e;
    public final i7.a$a i;

    public a$c(i7.a item, i7.a$a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(Object object) {
        kotlin.jvm.internal.p.f(object, "$this$extractNullability");
        i7.a item = this.e;
        i7.a$a item2 = this.i;
        M7.i item3 = item2.b();
        boolean flag = item.h(object, item3);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        Boolean item = this.a(object);
        return item;
    }
}
