package L7;

/** PlatformDependentDeclarationFilter.kt */
public final class c$b implements L7.c {
    public static final L7.c$b a;

    static {
        L7.c$b item = new L7.c$b();
        a = item;
    }

    public c$b() {}

    public boolean d(J7.e classDescriptor, J7.a0 functionDescriptor) {
        kotlin.jvm.internal.p.g((Object) classDescriptor, "classDescriptor");
        kotlin.jvm.internal.p.g((Object) functionDescriptor, "functionDescriptor");
        K7.g item = ((K7.a) functionDescriptor).getAnnotations();
        i8.c item2 = L7.d.a();
        boolean flag = item.E0(item2);
        return (flag ^ true);
    }
}
