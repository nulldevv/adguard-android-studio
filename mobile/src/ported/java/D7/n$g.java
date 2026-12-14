package D7;

/** KDeclarationContainerImpl.kt */
public final class n$g extends D7.e {
    public n$g(D7.n item) {
        super(item);
    }

    public Object c(J7.l item, Object object) {
        e7.E item2 = (e7.E) object;
        D7.j item3 = this.r(item, item2);
        return item3;
    }

    public D7.j r(J7.l descriptor, e7.E data) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) data, "data");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("No constructors should appear here: ");
        stringBuilder.append((Object) descriptor);
        String text = stringBuilder.toString();
        IllegalStateException illegalStateException = new IllegalStateException(text);
        throw illegalStateException;
    }
}
