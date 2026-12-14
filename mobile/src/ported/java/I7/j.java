package I7;

/** JvmBuiltInsCustomizer.kt */
public final class j {
    public static final i8.f a;
    public static final i8.f b;

    private j() {}

    static {
        i8.f item = i8.f.j("getFirst");
        kotlin.jvm.internal.p.f((Object) item, "identifier(...)");
        a = item;
        i8.f item2 = i8.f.j("getLast");
        kotlin.jvm.internal.p.f((Object) item2, "identifier(...)");
        b = item2;
    }

    public static final i8.f a() {
        return I7.j.a;
    }

    public static final i8.f b() {
        return I7.j.b;
    }
}
