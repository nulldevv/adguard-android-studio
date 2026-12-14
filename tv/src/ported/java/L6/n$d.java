package L6;

/** KDeclarationContainerImpl.kt */
public final class n$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final L6.n$d e;

    static {
        L6.n$d item = new L6.n$d();
        e = item;
    }

    public n$d() {
        super(1);
    }

    public final CharSequence a(R6.y descriptor) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        StringBuilder stringBuilder = new StringBuilder();
        t7.c item = t7.c.j;
        String text = item.q((R6.m) descriptor);
        stringBuilder.append(text);
        stringBuilder.append(" | ");
        L6.K item2 = L6.K.a;
        L6.h item3 = item2.g(descriptor);
        String text2 = item3.a();
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        return text3;
    }

    public Object invoke(Object object) {
        R6.y item = (R6.y) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
