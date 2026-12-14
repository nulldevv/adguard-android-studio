package N4;

/** AbstractRecyclerPackager.kt */
public final class a$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final O4.c e;
    public final N4.P i;

    public a$k(O4.c item, N4.P item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(CharSequence charSequence) {
        O4.c item = this.e;
        item.f();
        N4.P item2 = this.i;
        item2.h(charSequence);
    }

    public Object invoke(Object object) {
        CharSequence charSequence = (CharSequence) object;
        this.a(charSequence);
        e7.E item = e7.E.a;
        return item;
    }
}
