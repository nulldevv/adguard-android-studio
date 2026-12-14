package t8;

/** GivenFunctionsMemberScope.kt */
public final class e$b extends m8.j {
    public final java.util.ArrayList a;
    public final t8.e b;

    public e$b(java.util.ArrayList arrayList, t8.e item) {
        super();
        this.a = arrayList;
        this.b = item;
    }

    public void a(J7.b fakeOverride) {
        kotlin.jvm.internal.p.g((Object) fakeOverride, "fakeOverride");
        m8.l.K(fakeOverride, (kotlin.jvm.functions.Function1) null);
        java.util.ArrayList arrayList = this.a;
        arrayList.add((Object) fakeOverride);
    }

    public void e(J7.b fromSuper, J7.b fromCurrent) {
        kotlin.jvm.internal.p.g((Object) fromSuper, "fromSuper");
        kotlin.jvm.internal.p.g((Object) fromCurrent, "fromCurrent");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Conflict in scope of ");
        t8.e item = this.b;
        J7.e item2 = item.l();
        stringBuilder.append((Object) item2);
        stringBuilder.append(": ");
        stringBuilder.append((Object) fromSuper);
        stringBuilder.append(" vs ");
        stringBuilder.append((Object) fromCurrent);
        String text = stringBuilder.toString();
        String text2 = text.toString();
        IllegalStateException illegalStateException = new IllegalStateException(text2);
        throw illegalStateException;
    }
}
