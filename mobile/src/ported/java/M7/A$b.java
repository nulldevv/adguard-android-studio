package M7;

/** PackageViewDescriptorFactory.kt */
public final class A$b implements M7.A {
    public static final M7.A$b b;

    static {
        M7.A$b item = new M7.A$b();
        b = item;
    }

    public A$b() {}

    public J7.Q a(M7.x module, i8.c fqName, z8.n storageManager) {
        kotlin.jvm.internal.p.g((Object) module, "module");
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        kotlin.jvm.internal.p.g((Object) storageManager, "storageManager");
        M7.r item = new M7.r(module, fqName, storageManager);
        return item;
    }
}
