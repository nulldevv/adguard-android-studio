package U6;

/** PackageViewDescriptorFactory.kt */
public final class A$b implements U6.A {
    public static final U6.A$b b;

    static {
        U6.A$b item = new U6.A$b();
        b = item;
    }

    public A$b() {}

    public R6.Q a(U6.x module, q7.c fqName, H7.n storageManager) {
        kotlin.jvm.internal.p.f((Object) module, "module");
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        kotlin.jvm.internal.p.f((Object) storageManager, "storageManager");
        U6.r item = new U6.r(module, fqName, storageManager);
        return item;
    }
}
