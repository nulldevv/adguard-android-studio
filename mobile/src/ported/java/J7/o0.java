package J7;

/** Visibility.kt */
public abstract class o0 {
    public final String a;
    public final boolean b;

    public o0(String name, boolean flag) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        this.a = name;
        this.b = flag;
    }

    public Integer a(J7.o0 visibility) {
        kotlin.jvm.internal.p.g((Object) visibility, "visibility");
        J7.n0 item = J7.n0.a;
        return item.a(this, visibility);
    }

    public String b() {
        return this.a;
    }

    public final boolean c() {
        return this.b;
    }

    public J7.o0 d() {
        return this;
    }

    public final String toString() {
        return this.b();
    }
}
