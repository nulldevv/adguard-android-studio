package j7;

/** methodSignatureMapping.kt */
public final class C implements j7.B {
    public static final j7.C a;

    static {
        j7.C item = new j7.C();
        a = item;
    }

    public C() {}

    public String a(R6.e classDescriptor) {
        kotlin.jvm.internal.p.f((Object) classDescriptor, "classDescriptor");
        return null;
    }

    public I7.G b(I7.G kotlinType) {
        kotlin.jvm.internal.p.f((Object) kotlinType, "kotlinType");
        return null;
    }

    public String c(R6.e classDescriptor) {
        kotlin.jvm.internal.p.f((Object) classDescriptor, "classDescriptor");
        return null;
    }

    public I7.G d(java.util.Collection types) {
        kotlin.jvm.internal.p.f((Object) types, "types");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("There should be no intersection type in existing descriptors, but found: ");
        String text = n6.q.v0((Iterable) types, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 63, (Object) null);
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        AssertionError assertionError = new AssertionError((Object) text2);
        throw assertionError;
    }

    public Object e(R6.e item) {
        j7.o item2 = this.g(item);
        return item2;
    }

    public void f(I7.G kotlinType, R6.e descriptor) {
        kotlin.jvm.internal.p.f((Object) kotlinType, "kotlinType");
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
    }

    public j7.o g(R6.e classDescriptor) {
        kotlin.jvm.internal.p.f((Object) classDescriptor, "classDescriptor");
        return null;
    }
}
