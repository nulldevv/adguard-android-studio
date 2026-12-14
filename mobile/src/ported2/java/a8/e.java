package a8;

/** typeQualifiers.kt */
public final class e {
    public static final a8.e$a e;
    public static final a8.e f;
    public final a8.h a;
    public final a8.f b;
    public final boolean c;
    public final boolean d;

    static {
        a8.e$a item = new a8.e$a((kotlin.jvm.internal.h) null);
        e = item;
        a8.e item2 = new a8.e((a8.h) null, (a8.f) null, false, false, 8, (kotlin.jvm.internal.h) null);
        f = item2;
    }

    public e(a8.h item, a8.f item2, boolean flag, boolean flag2) {
        this.a = item;
        this.b = item2;
        this.c = flag;
        this.d = flag2;
    }

    public e(a8.h item, a8.f item2, boolean flag, boolean flag2, int value, kotlin.jvm.internal.h item3) {
        this(item, item2, flag, ((value & 8) != 0 ? false : flag2));
    }

    public static final a8.e a() {
        return a8.e.f;
    }

    public final boolean b() {
        return this.c;
    }

    public final a8.f c() {
        return this.b;
    }

    public final a8.h d() {
        return this.a;
    }

    public final boolean e() {
        return this.d;
    }
}
