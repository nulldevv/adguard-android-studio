package i7;

/** typeQualifiers.kt */
public final class e {
    public static final i7.e$a e;
    public static final i7.e f;
    public final i7.h a;
    public final i7.f b;
    public final boolean c;
    public final boolean d;

    static {
        i7.e$a item = new i7.e$a((kotlin.jvm.internal.h) null);
        e = item;
        i7.e item2 = new i7.e((i7.h) null, (i7.f) null, false, false, 8, (kotlin.jvm.internal.h) null);
        f = item2;
    }

    public e(i7.h item, i7.f item2, boolean flag, boolean flag2) {
        this.a = item;
        this.b = item2;
        this.c = flag;
        this.d = flag2;
    }

    public e(i7.h item, i7.f item2, boolean flag, boolean flag2, int value, kotlin.jvm.internal.h item3) {
        this(item, item2, flag, ((value & 8) != 0 ? false : flag2));
    }

    public static final i7.e a() {
        return i7.e.f;
    }

    public final boolean b() {
        return this.c;
    }

    public final i7.f c() {
        return this.b;
    }

    public final i7.h d() {
        return this.a;
    }

    public final boolean e() {
        return this.d;
    }
}
