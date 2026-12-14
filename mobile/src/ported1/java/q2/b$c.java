package q2;

/** DefaultSettingsTextResolver.kt */
public final class b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final q2.b e;
    public final q2.b$b i;

    public b$c(q2.b item, q2.b$b item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final CharSequence a(o2.F0 it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        q2.b item = this.e;
        q2.b$b item2 = this.i;
        String text = q2.b.e(item, it, item2);
        if (text != null) {
            return text;
        }
        return "";
    }

    public Object invoke(Object object) {
        o2.F0 item = (o2.F0) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
