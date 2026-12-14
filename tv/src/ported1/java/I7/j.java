package I7;

/** AnnotationsTypeAttribute.kt */
public final class j extends I7.b0 {
    public final S6.g a;

    public j(S6.g annotations) {
        super();
        kotlin.jvm.internal.p.f((Object) annotations, "annotations");
        this.a = annotations;
    }

    public I7.b0 a(I7.b0 item) {
        I7.j item2 = (I7.j) item;
        I7.j item3 = this.d(item2);
        return item3;
    }

    public kotlin.reflect.KClass b() {
        Class type = I7.j.class;
        return kotlin.jvm.internal.G.b(type);
    }

    public I7.b0 c(I7.b0 item) {
        I7.j item2 = (I7.j) item;
        I7.j item3 = this.f(item2);
        return item3;
    }

    public I7.j d(I7.j item) {
        if (item != null) {
            S6.g item2 = this.a;
            S6.g item3 = item.a;
            S6.g item4 = S6.i.a(item2, item3);
            return new I7.j(item4);
        }
        return this;
    }

    public final S6.g e() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof I7.j;
        if (flag) {
            I7.j item = (I7.j) object;
            S6.g item2 = item.a;
            S6.g item3 = this.a;
            return kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
        }
        return false;
    }

    public I7.j f(I7.j item) {
        boolean flag = kotlin.jvm.internal.p.a((Object) item, (Object) this);
        if (!flag) {
            return null;
        }
        return this;
    }

    public int hashCode() {
        S6.g item = this.a;
        return item.hashCode();
    }
}
