package I7;

/** AbstractTypeChecker.kt */
public final class f$b$a extends kotlin.jvm.internal.r implements B6.a {
    public final I7.g0 e;
    public final M7.o i;
    public final M7.j j;
    public final M7.j k;

    public f$b$a(I7.g0 item, M7.o item2, M7.j item3, M7.j item4) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
    }

    public final Boolean invokeTyped() {
        I7.f item = I7.f.a;
        I7.g0 item2 = this.e;
        M7.o item3 = this.i;
        M7.j item4 = this.j;
        M7.k item5 = item3.J(item4);
        M7.j item6 = this.k;
        boolean flag = item.q(item2, item5, item6);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
