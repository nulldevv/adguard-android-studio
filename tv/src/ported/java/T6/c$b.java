package T6;

/** PlatformDependentDeclarationFilter.kt */
public final class c$b implements T6.c {
    public static final T6.c$b a;

    static {
        T6.c$b item = new T6.c$b();
        a = item;
    }

    public c$b() {}

    public boolean c(R6.e classDescriptor, R6.a0 functionDescriptor) {
        kotlin.jvm.internal.p.f((Object) classDescriptor, "classDescriptor");
        kotlin.jvm.internal.p.f((Object) functionDescriptor, "functionDescriptor");
        S6.g item = ((S6.a) functionDescriptor).getAnnotations();
        q7.c item2 = T6.d.a();
        boolean flag = item.T(item2);
        return (flag ^ true);
    }
}
