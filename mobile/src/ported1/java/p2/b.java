package p2;

/** Kind.kt */
public abstract class b {
    public final boolean a;
    public final kotlin.reflect.KClass b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;

    public b(boolean flag, kotlin.reflect.KClass kClass, int value, int value2, int value3, int value4, int value5, int value6) {
        this.a = flag;
        this.b = kClass;
        this.c = value;
        this.d = value2;
        this.e = value3;
        this.f = value4;
        this.g = value5;
        this.h = value6;
    }

    public b(boolean flag, kotlin.reflect.KClass kClass, int value, int value2, int value3, int value4, int value5, int value6, kotlin.jvm.internal.h item) {
        this(flag, kClass, value, value2, value3, value4, value5, value6);
    }

    public abstract String a(q0.a item);

    public abstract void b(q0.a item, android.content.Context context, android.net.Uri uri);

    public final int c() {
        return this.f;
    }

    public final boolean d() {
        return this.a;
    }

    public final int e() {
        return this.h;
    }

    public final int f() {
        return this.c;
    }

    public final kotlin.reflect.KClass g() {
        return this.b;
    }

    public final int h() {
        return this.e;
    }

    public final int i() {
        return this.d;
    }

    public final int j() {
        return this.g;
    }

    public abstract java.util.List k(m3.e item, kotlin.jvm.functions.Function1 function1, t7.o item2);
}
