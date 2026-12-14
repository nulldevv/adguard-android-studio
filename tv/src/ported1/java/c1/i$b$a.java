package c1;

/** SupporterKit.kt */
public final class i$b$a extends kotlin.jvm.internal.r implements B6.a {
    public final c1.i e;

    public i$b$a(c1.i item) {
        super(0);
        this.e = item;
    }

    public final byte[] a() {
        c1.i item = this.e;
        B6.a item2 = c1.i.a(item);
        Object object = item2.invoke();
        return (byte[]) object;
    }

    public Object invoke() {
        byte[] array = this.a();
        return array;
    }
}
