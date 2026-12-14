package A8;

/** AnnotationsTypeAttribute.kt */
public final class j extends A8.b0 {
    public final K7.g a;

    public j(K7.g annotations) {
        super();
        kotlin.jvm.internal.p.g((Object) annotations, "annotations");
        this.a = annotations;
    }

    public A8.b0 a(A8.b0 item) {
        A8.j item2 = (A8.j) item;
        A8.j item3 = this.d(item2);
        return item3;
    }

    public kotlin.reflect.KClass b() {
        Class type = A8.j.class;
        return kotlin.jvm.internal.H.b(type);
    }

    public A8.b0 c(A8.b0 item) {
        A8.j item2 = (A8.j) item;
        A8.j item3 = this.f(item2);
        return item3;
    }

    public A8.j d(A8.j item) {
        if (item != null) {
            K7.g item2 = this.a;
            K7.g item3 = item.a;
            K7.g item4 = K7.i.a(item2, item3);
            return new A8.j(item4);
        }
        return this;
    }

    public final K7.g e() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof A8.j;
        if (flag) {
            A8.j item = (A8.j) object;
            K7.g item2 = item.a;
            K7.g item3 = this.a;
            return kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
        }
        return false;
    }

    public A8.j f(A8.j item) {
        boolean flag = kotlin.jvm.internal.p.b((Object) item, (Object) this);
        if (!flag) {
            return null;
        }
        return this;
    }

    public int hashCode() {
        K7.g item = this.a;
        return item.hashCode();
    }
}
