package W3;

/** NavigationCommand.kt */
public final class b {
    public static final W3.b$a d;
    public final int a;
    public final int[] b;
    public final android.os.Bundle c;

    static {
        W3.b$a item = new W3.b$a((kotlin.jvm.internal.h) null);
        d = item;
    }

    public b(int value, int[] wayPoints, android.os.Bundle args) {
        kotlin.jvm.internal.p.f((Object) wayPoints, "wayPoints");
        kotlin.jvm.internal.p.f((Object) args, "args");
        this.a = value;
        this.b = wayPoints;
        this.c = args;
    }

    public final android.os.Bundle a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final int[] c() {
        return this.b;
    }
}
