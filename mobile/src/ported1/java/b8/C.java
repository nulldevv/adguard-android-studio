package b8;

/** methodSignatureMapping.kt */
public final class C implements b8.B {
    public static final b8.C a;

    static {
        b8.C item = new b8.C();
        a = item;
    }

    public C() {}

    public String a(J7.e classDescriptor) {
        kotlin.jvm.internal.p.g((Object) classDescriptor, "classDescriptor");
        return null;
    }

    public String b(J7.e classDescriptor) {
        kotlin.jvm.internal.p.g((Object) classDescriptor, "classDescriptor");
        return null;
    }

    public A8.G c(java.util.Collection types) {
        kotlin.jvm.internal.p.g((Object) types, "types");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("There should be no intersection type in existing descriptors, but found: ");
        String text = f7.q.u0((Iterable) types, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 63, (Object) null);
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        AssertionError assertionError = new AssertionError((Object) text2);
        throw assertionError;
    }

    public A8.G d(A8.G kotlinType) {
        kotlin.jvm.internal.p.g((Object) kotlinType, "kotlinType");
        return null;
    }

    public Object e(J7.e item) {
        b8.o item2 = this.g(item);
        return item2;
    }

    public void f(A8.G kotlinType, J7.e descriptor) {
        kotlin.jvm.internal.p.g((Object) kotlinType, "kotlinType");
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
    }

    public b8.o g(J7.e classDescriptor) {
        kotlin.jvm.internal.p.g((Object) classDescriptor, "classDescriptor");
        return null;
    }
}
