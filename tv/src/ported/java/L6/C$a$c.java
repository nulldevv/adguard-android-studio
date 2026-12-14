package L6;

/** KTypeImpl.kt */
public final class C$a$c extends kotlin.jvm.internal.r implements B6.a {
    public final L6.C e;

    public C$a$c(L6.C item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        L6.C item = this.e;
        java.lang.reflect.Type type = item.q();
        kotlin.jvm.internal.p.c((Object) type);
        return X6.d.c(type);
    }
}
