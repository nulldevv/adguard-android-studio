package e7;

/** LazyJavaPackageScope.kt */
public final class i$a {
    public final q7.f a;
    public final h7.g b;

    public i$a(q7.f name, h7.g item) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        this.a = name;
        this.b = item;
    }

    public final h7.g a() {
        return this.b;
    }

    public final q7.f b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof e7.i$a;
        if (!flag) {
            return false;
        }
        q7.f item = this.a;
        e7.i$a item2 = (e7.i$a) object;
        q7.f item3 = item2.a;
        boolean flag2 = kotlin.jvm.internal.p.a((Object) item, (Object) item3);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        q7.f item = this.a;
        return item.hashCode();
    }
}
