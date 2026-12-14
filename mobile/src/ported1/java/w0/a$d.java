package w0;

/** Adaptation_N88.kt */
public final class a$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final w0.a$d e;

    static {
        w0.a$d item = new w0.a$d();
        e = item;
    }

    public a$d() {
        super(1);
    }

    public final CharSequence a(w0.a$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        long value = it.b();
        long value2 = it.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(average_time < ");
        stringBuilder.append(value);
        stringBuilder.append(" OR average_time >= ");
        stringBuilder.append(value2);
        stringBuilder.append(")");
        String text = stringBuilder.toString();
        return text;
    }

    public Object invoke(Object object) {
        w0.a$b item = (w0.a$b) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
