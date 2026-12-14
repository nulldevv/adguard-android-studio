package V7;

/** Strings.kt */
public final class y$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final CharSequence e;

    public y$c(CharSequence charSequence) {
        super(1);
        this.e = charSequence;
    }

    public final String a(H6.h it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        CharSequence charSequence = this.e;
        return V7.y.M0(charSequence, it);
    }

    public Object invoke(Object object) {
        H6.h item = (H6.h) object;
        String text = this.a(item);
        return text;
    }
}
