package V7;

/** ModuleClassResolver.kt */
public final class j implements V7.i {
    public r8.c a;

    public j() {}

    public J7.e a(Z7.g javaClass) {
        kotlin.jvm.internal.p.g((Object) javaClass, "javaClass");
        r8.c item = this.b();
        return item.b(javaClass);
    }

    public final r8.c b() {
        r8.c item = this.a;
        if (item == null) {
            kotlin.jvm.internal.p.x("resolver");
            return null;
        }
        return item;
    }

    public final void c(r8.c item) {
        kotlin.jvm.internal.p.g((Object) item, "<set-?>");
        this.a = item;
    }
}
