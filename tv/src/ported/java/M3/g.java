package M3;

/** SpaceSettings.kt */
public final class g {
    public final M3.e a;
    public final String b;
    public final M3.b c;
    public final kotlin.jvm.functions.Function1 d;
    public final kotlin.jvm.functions.Function1 e;
    public final boolean f;
    public final boolean g;

    public g(M3.e id, String name, M3.b primaryTransformStrategy, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 secondaryTransformFunction, boolean flag, boolean flag2) {
        kotlin.jvm.internal.p.f((Object) id, "id");
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) primaryTransformStrategy, "primaryTransformStrategy");
        kotlin.jvm.internal.p.f((Object) secondaryTransformFunction, "secondaryTransformFunction");
        this.a = id;
        this.b = name;
        this.c = primaryTransformStrategy;
        this.d = function1;
        this.e = secondaryTransformFunction;
        this.f = flag;
        this.g = flag2;
    }

    public final kotlin.jvm.functions.Function1 a() {
        return this.d;
    }

    public final M3.e b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final M3.b d() {
        return this.c;
    }

    public final boolean e() {
        return this.g;
    }

    public final kotlin.jvm.functions.Function1 f() {
        return this.e;
    }

    public final boolean g() {
        return this.f;
    }
}
