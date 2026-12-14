package G8;

/** CapturedTypeApproximation.kt */
public final class c {
    public final J7.g0 a;
    public final A8.G b;
    public final A8.G c;

    public c(J7.g0 typeParameter, A8.G inProjection, A8.G outProjection) {
        kotlin.jvm.internal.p.g((Object) typeParameter, "typeParameter");
        kotlin.jvm.internal.p.g((Object) inProjection, "inProjection");
        kotlin.jvm.internal.p.g((Object) outProjection, "outProjection");
        this.a = typeParameter;
        this.b = inProjection;
        this.c = outProjection;
    }

    public final A8.G a() {
        return this.b;
    }

    public final A8.G b() {
        return this.c;
    }

    public final J7.g0 c() {
        return this.a;
    }

    public final boolean d() {
        B8.e item = B8.e.a;
        A8.G item2 = this.b;
        A8.G item3 = this.c;
        return item.b(item2, item3);
    }
}
