package L1;

/** PlusState_N93_3707ec4543.kt */
public final class E$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final L1.E e;

    public E$a(L1.E item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b obj) {
        kotlin.jvm.internal.p.g((Object) obj, "obj");
        L1.E item = this.e;
        String text = item.a();
        obj.e("licenseKey", text);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
