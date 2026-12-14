package N2;

/** ImportViewModel.kt */
public final class b$e$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N2.b e;
    public final O2.i i;

    public b$e$a(N2.b item, O2.i item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final O2.j a(O2.j state) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        N2.b item = this.e;
        O2.i item2 = this.i;
        O2.j item3 = N2.b.u(item, item2, state);
        O2.i item4 = this.i;
        C3.n item5 = N2.b.m();
        Class type = item4.getClass();
        String text = type.getSimpleName();
        String text2 = N2.c.b(item3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Action \'");
        stringBuilder.append(text);
        stringBuilder.append("\' applied, ");
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        item5.info(text3);
        return item3;
    }

    public Object invoke(Object object) {
        O2.j item = (O2.j) object;
        O2.j item2 = this.a(item);
        return item2;
    }
}
