package P7;

/** ReflectJavaValueParameter.kt */
public final class B extends P7.p implements Z7.B {
    public final P7.z a;
    public final java.lang.annotation.Annotation[] b;
    public final String c;
    public final boolean d;

    public B(P7.z type, java.lang.annotation.Annotation[] reflectAnnotations, String text, boolean flag) {
        super();
        kotlin.jvm.internal.p.g((Object) type, "type");
        kotlin.jvm.internal.p.g((Object) reflectAnnotations, "reflectAnnotations");
        this.a = type;
        this.b = reflectAnnotations;
        this.c = text;
        this.d = flag;
    }

    public P7.z Q() {
        return this.a;
    }

    public P7.e fTyped(i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        java.lang.annotation.Annotation[] array = this.b;
        return P7.i.a(array, fqName);
    }

    public Z7.a f(i8.c item) {
        P7.e item2 = this.fTyped(item);
        return item2;
    }

    public java.util.Collection getAnnotations() {
        java.util.List list = this.getAnnotationsTyped();
        return list;
    }

    public java.util.List getAnnotationsTyped() {
        java.lang.annotation.Annotation[] array = this.b;
        return P7.i.b(array);
    }

    public i8.f getName() {
        String text = this.c;
        if (text == null) {
            return null;
        }
        i8.f item = i8.f.i(text);
        return item;
    }

    public Z7.x getType() {
        P7.z item = this.Q();
        return item;
    }

    public boolean h() {
        return this.d;
    }

    public boolean o() {
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = P7.B.class;
        String text = type.getName();
        stringBuilder.append(text);
        stringBuilder.append(": ");
        boolean flag = this.h();
        if (!flag) {
            stringBuilder.append("");
            i8.f item = this.getName();
            stringBuilder.append((Object) item);
            stringBuilder.append(": ");
            P7.z item2 = this.Q();
            stringBuilder.append((Object) item2);
            return stringBuilder.toString();
        }
        stringBuilder.append("vararg ");
        i8.f item3 = this.getName();
        stringBuilder.append((Object) item3);
        stringBuilder.append(": ");
        P7.z item4 = this.Q();
        stringBuilder.append((Object) item4);
        return stringBuilder.toString();
    }
}
