package A4;

/** ViewContainers.kt */
public abstract class E {
    public final int a;
    public final java.util.List b;

    public E(int value, A4.F[] args) {
        kotlin.jvm.internal.p.g((Object) args, "args");
        this.a = value;
        int length = args.length;
        Object[] array = java.util.Arrays.copyOf((Object[]) args, length);
        java.util.List list = f7.q.r(array);
        this.b = list;
    }

    public final int a() {
        return this.a;
    }

    public final java.util.List b() {
        return this.b;
    }
}
