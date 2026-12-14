package d7;

/** ModuleClassResolver.kt */
public final class j implements d7.i {
    public z7.c a;

    public j() {}

    public R6.e a(h7.g javaClass) {
        kotlin.jvm.internal.p.f((Object) javaClass, "javaClass");
        z7.c item = this.b();
        return item.b(javaClass);
    }

    public final z7.c b() {
        z7.c item = this.a;
        if (item == null) {
            kotlin.jvm.internal.p.w("resolver");
            return null;
        }
        return item;
    }

    public final void c(z7.c item) {
        kotlin.jvm.internal.p.f((Object) item, "<set-?>");
        this.a = item;
    }
}
