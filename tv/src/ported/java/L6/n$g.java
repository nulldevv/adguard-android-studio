package L6;

/** KDeclarationContainerImpl.kt */
public final class n$g extends L6.e {
    public n$g(L6.n item) {
        super(item);
    }

    public Object i(R6.l item, Object object) {
        m6.E item2 = (m6.E) object;
        L6.j item3 = this.r(item, item2);
        return item3;
    }

    public L6.j r(R6.l descriptor, m6.E data) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) data, "data");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("No constructors should appear here: ");
        stringBuilder.append((Object) descriptor);
        String text = stringBuilder.toString();
        IllegalStateException illegalStateException = new IllegalStateException(text);
        throw illegalStateException;
    }
}
