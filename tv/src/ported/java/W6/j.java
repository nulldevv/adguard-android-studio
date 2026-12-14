package W6;

/** RuntimeErrorReporter.kt */
public final class j implements E7.r {
    public static final W6.j b;

    static {
        W6.j item = new W6.j();
        b = item;
    }

    public j() {}

    public void a(R6.e descriptor, java.util.List unresolvedSuperClasses) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) unresolvedSuperClasses, "unresolvedSuperClasses");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Incomplete hierarchy for class ");
        q7.f item = ((R6.J) descriptor).getName();
        stringBuilder.append((Object) item);
        stringBuilder.append(", unresolved classes ");
        stringBuilder.append((Object) unresolvedSuperClasses);
        String text = stringBuilder.toString();
        IllegalStateException illegalStateException = new IllegalStateException(text);
        throw illegalStateException;
    }

    public void b(R6.b descriptor) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot infer visibility for ");
        stringBuilder.append((Object) descriptor);
        String text = stringBuilder.toString();
        IllegalStateException illegalStateException = new IllegalStateException(text);
        throw illegalStateException;
    }
}
