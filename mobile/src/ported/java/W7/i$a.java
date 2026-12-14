package W7;

/** LazyJavaPackageScope.kt */
public final class i$a {
    public final i8.f a;
    public final Z7.g b;

    public i$a(i8.f name, Z7.g item) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        this.a = name;
        this.b = item;
    }

    public final Z7.g a() {
        return this.b;
    }

    public final i8.f b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof W7.i$a;
        if (!flag) {
            return false;
        }
        i8.f item = this.a;
        W7.i$a item2 = (W7.i$a) object;
        i8.f item3 = item2.a;
        boolean flag2 = kotlin.jvm.internal.p.b((Object) item, (Object) item3);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        i8.f item = this.a;
        return item.hashCode();
    }
}
