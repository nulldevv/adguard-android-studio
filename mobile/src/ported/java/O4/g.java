package O4;

/** SpaceSettings.kt */
public final class g {
    public final O4.e a;
    public final String b;
    public final O4.b c;
    public final kotlin.jvm.functions.Function1 d;
    public final kotlin.jvm.functions.Function1 e;
    public final boolean f;
    public final boolean g;

    public g(O4.e id, String name, O4.b primaryTransformStrategy, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 secondaryTransformFunction, boolean flag, boolean flag2) {
        kotlin.jvm.internal.p.g((Object) id, "id");
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) primaryTransformStrategy, "primaryTransformStrategy");
        kotlin.jvm.internal.p.g((Object) secondaryTransformFunction, "secondaryTransformFunction");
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

    public final O4.e b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final O4.b d() {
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
