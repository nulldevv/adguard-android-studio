package X6;

/** ReflectJavaValueParameter.kt */
public final class B extends X6.p implements h7.B {
    public final X6.z a;
    public final java.lang.annotation.Annotation[] b;
    public final String c;
    public final boolean d;

    public B(X6.z type, java.lang.annotation.Annotation[] reflectAnnotations, String text, boolean flag) {
        super();
        kotlin.jvm.internal.p.f((Object) type, "type");
        kotlin.jvm.internal.p.f((Object) reflectAnnotations, "reflectAnnotations");
        this.a = type;
        this.b = reflectAnnotations;
        this.c = text;
        this.d = flag;
    }

    public X6.z Q() {
        return this.a;
    }

    public X6.e fTyped(q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        java.lang.annotation.Annotation[] array = this.b;
        return X6.i.a(array, fqName);
    }

    public h7.a f(q7.c item) {
        X6.e item2 = this.fTyped(item);
        return item2;
    }

    public java.util.Collection getAnnotations() {
        java.util.List list = this.getAnnotationsTyped();
        return list;
    }

    public java.util.List getAnnotationsTyped() {
        java.lang.annotation.Annotation[] array = this.b;
        return X6.i.b(array);
    }

    public q7.f getName() {
        String text = this.c;
        if (text == null) {
            return null;
        }
        q7.f item = q7.f.i(text);
        return item;
    }

    public h7.x getType() {
        X6.z item = this.Q();
        return item;
    }

    public boolean h() {
        return this.d;
    }

    public boolean p() {
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = X6.B.class;
        String text = type.getName();
        stringBuilder.append(text);
        stringBuilder.append(": ");
        boolean flag = this.h();
        if (!flag) {
            stringBuilder.append("");
            q7.f item = this.getName();
            stringBuilder.append((Object) item);
            stringBuilder.append(": ");
            X6.z item2 = this.Q();
            stringBuilder.append((Object) item2);
            return stringBuilder.toString();
        }
        stringBuilder.append("vararg ");
        q7.f item3 = this.getName();
        stringBuilder.append((Object) item3);
        stringBuilder.append(": ");
        X6.z item4 = this.Q();
        stringBuilder.append((Object) item4);
        return stringBuilder.toString();
    }
}
