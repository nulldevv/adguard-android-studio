package Z4;

/** NavigationCommand.kt */
public final class g {
    public static final Z4.g$a d;
    public final int a;
    public final int[] b;
    public final android.os.Bundle c;

    static {
        Z4.g$a item = new Z4.g$a((kotlin.jvm.internal.h) null);
        d = item;
    }

    public g(int value, int[] wayPoints, android.os.Bundle args) {
        kotlin.jvm.internal.p.g((Object) wayPoints, "wayPoints");
        kotlin.jvm.internal.p.g((Object) args, "args");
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
