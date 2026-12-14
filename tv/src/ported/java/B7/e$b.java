package B7;

/** GivenFunctionsMemberScope.kt */
public final class e$b extends u7.j {
    public final java.util.ArrayList a;
    public final B7.e b;

    public e$b(java.util.ArrayList arrayList, B7.e item) {
        super();
        this.a = arrayList;
        this.b = item;
    }

    public void a(R6.b fakeOverride) {
        kotlin.jvm.internal.p.f((Object) fakeOverride, "fakeOverride");
        u7.l.K(fakeOverride, (kotlin.jvm.functions.Function1) null);
        java.util.ArrayList arrayList = this.a;
        arrayList.add((Object) fakeOverride);
    }

    public void e(R6.b fromSuper, R6.b fromCurrent) {
        kotlin.jvm.internal.p.f((Object) fromSuper, "fromSuper");
        kotlin.jvm.internal.p.f((Object) fromCurrent, "fromCurrent");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Conflict in scope of ");
        B7.e item = this.b;
        R6.e item2 = item.l();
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
