package O7;

/** CapturedTypeApproximation.kt */
public final class c {
    public final R6.g0 a;
    public final I7.G b;
    public final I7.G c;

    public c(R6.g0 typeParameter, I7.G inProjection, I7.G outProjection) {
        kotlin.jvm.internal.p.f((Object) typeParameter, "typeParameter");
        kotlin.jvm.internal.p.f((Object) inProjection, "inProjection");
        kotlin.jvm.internal.p.f((Object) outProjection, "outProjection");
        this.a = typeParameter;
        this.b = inProjection;
        this.c = outProjection;
    }

    public final I7.G a() {
        return this.b;
    }

    public final I7.G b() {
        return this.c;
    }

    public final R6.g0 c() {
        return this.a;
    }

    public final boolean d() {
        J7.e item = J7.e.a;
        I7.G item2 = this.b;
        I7.G item3 = this.c;
        return item.c(item2, item3);
    }
}
