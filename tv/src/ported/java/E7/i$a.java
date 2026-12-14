package E7;

/** ClassDeserializer.kt */
public final class i$a {
    public final q7.b a;
    public final E7.g b;

    public i$a(q7.b classId, E7.g item) {
        kotlin.jvm.internal.p.f((Object) classId, "classId");
        this.a = classId;
        this.b = item;
    }

    public final E7.g a() {
        return this.b;
    }

    public final q7.b b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof E7.i$a;
        if (!flag) {
            return false;
        }
        q7.b item = this.a;
        E7.i$a item2 = (E7.i$a) object;
        q7.b item3 = item2.a;
        boolean flag2 = kotlin.jvm.internal.p.a((Object) item, (Object) item3);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        q7.b item = this.a;
        return item.hashCode();
    }
}
