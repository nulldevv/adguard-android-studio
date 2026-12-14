package F0;

/** ExtTrialInfo.kt */
public final class a$a implements a3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        F0.a item2 = this.b(item);
        return item2;
    }

    public F0.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        Boolean item = view.g("available");
        Integer integer = view.b("duration_days");
        return new F0.a(item, integer);
    }
}
