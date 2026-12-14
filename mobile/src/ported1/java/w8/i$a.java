package w8;

/** ClassDeserializer.kt */
public final class i$a {
    public final i8.b a;
    public final w8.g b;

    public i$a(i8.b classId, w8.g item) {
        kotlin.jvm.internal.p.g((Object) classId, "classId");
        this.a = classId;
        this.b = item;
    }

    public final w8.g a() {
        return this.b;
    }

    public final i8.b b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof w8.i$a;
        if (!flag) {
            return false;
        }
        i8.b item = this.a;
        w8.i$a item2 = (w8.i$a) object;
        i8.b item3 = item2.a;
        boolean flag2 = kotlin.jvm.internal.p.b((Object) item, (Object) item3);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        i8.b item = this.a;
        return item.hashCode();
    }
}
