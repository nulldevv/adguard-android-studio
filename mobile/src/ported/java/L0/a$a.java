package L0;

/** ExtTrialInfo.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        L0.a item2 = this.b(item);
        return item2;
    }

    public L0.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Boolean item = view.g("available");
        Integer integer = view.b("duration_days");
        return new L0.a(item, integer);
    }
}
