package O7;

/** RuntimeErrorReporter.kt */
public final class j implements w8.r {
    public static final O7.j b;

    static {
        O7.j item = new O7.j();
        b = item;
    }

    public j() {}

    public void a(J7.e descriptor, java.util.List unresolvedSuperClasses) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) unresolvedSuperClasses, "unresolvedSuperClasses");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Incomplete hierarchy for class ");
        i8.f item = ((J7.J) descriptor).getName();
        stringBuilder.append((Object) item);
        stringBuilder.append(", unresolved classes ");
        stringBuilder.append((Object) unresolvedSuperClasses);
        String text = stringBuilder.toString();
        IllegalStateException illegalStateException = new IllegalStateException(text);
        throw illegalStateException;
    }

    public void b(J7.b descriptor) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot infer visibility for ");
        stringBuilder.append((Object) descriptor);
        String text = stringBuilder.toString();
        IllegalStateException illegalStateException = new IllegalStateException(text);
        throw illegalStateException;
    }
}
