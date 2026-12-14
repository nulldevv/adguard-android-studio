package A8;

/** AbstractTypeChecker.kt */
public final class f$b$a extends kotlin.jvm.internal.r implements t7.a {
    public final A8.g0 e;
    public final E8.o i;
    public final E8.j j;
    public final E8.j k;

    public f$b$a(A8.g0 item, E8.o item2, E8.j item3, E8.j item4) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
    }

    public final Boolean invokeTyped() {
        A8.f item = A8.f.a;
        A8.g0 item2 = this.e;
        E8.o item3 = this.i;
        E8.j item4 = this.j;
        E8.k item5 = item3.k0(item4);
        E8.j item6 = this.k;
        boolean flag = item.q(item2, item5, item6);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
