package w7;

/** ObservableProperty.kt */
public abstract class b implements w7.d {
    public Object a;

    public b(Object object) {
        this.a = object;
    }

    public Object a(Object object, A7.k property) {
        kotlin.jvm.internal.p.g((Object) property, "property");
        return this.a;
    }

    public void b(Object object, A7.k property, Object object2) {
        kotlin.jvm.internal.p.g((Object) property, "property");
        Object object3 = this.a;
        boolean flag = this.d(property, object3, object2);
        if (flag) {
            this.a = object2;
            this.c(property, object3, object2);
            return;
        }
    }

    public void c(A7.k property, Object object, Object object2) {
        kotlin.jvm.internal.p.g((Object) property, "property");
    }

    public boolean d(A7.k property, Object object, Object object2) {
        kotlin.jvm.internal.p.g((Object) property, "property");
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ObservableProperty(value=");
        Object object = this.a;
        stringBuilder.append(object);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
