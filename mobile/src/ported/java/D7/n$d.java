package D7;

/** KDeclarationContainerImpl.kt */
public final class n$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final D7.n$d e;

    static {
        D7.n$d item = new D7.n$d();
        e = item;
    }

    public n$d() {
        super(1);
    }

    public final CharSequence a(J7.y descriptor) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        StringBuilder stringBuilder = new StringBuilder();
        l8.c item = l8.c.j;
        String text = item.q((J7.m) descriptor);
        stringBuilder.append(text);
        stringBuilder.append(" | ");
        D7.K item2 = D7.K.a;
        D7.h item3 = item2.g(descriptor);
        String text2 = item3.a();
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        return text3;
    }

    public Object invoke(Object object) {
        J7.y item = (J7.y) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
