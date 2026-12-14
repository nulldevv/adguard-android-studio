package D7;

/** KTypeImpl.kt */
public final class C$a$c extends kotlin.jvm.internal.r implements t7.a {
    public final D7.C e;

    public C$a$c(D7.C item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        D7.C item = this.e;
        java.lang.reflect.Type type = item.q();
        kotlin.jvm.internal.p.d((Object) type);
        return P7.d.c(type);
    }
}
