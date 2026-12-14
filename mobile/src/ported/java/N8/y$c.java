package N8;

/** Strings.kt */
public final class y$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final CharSequence e;

    public y$c(CharSequence charSequence) {
        super(1);
        this.e = charSequence;
    }

    public final String a(z7.h it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        CharSequence charSequence = this.e;
        return N8.y.M0(charSequence, it);
    }

    public Object invoke(Object object) {
        z7.h item = (z7.h) object;
        String text = this.a(item);
        return text;
    }
}
