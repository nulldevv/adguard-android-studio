package A;

/** SessionStartResponseDto.kt */
public final class i$a implements X3.a {
    public i$a() {}

    public i$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        A.i item2 = this.b(item);
        return item2;
    }

    public A.i b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        A.i$a$a item = new A.i$a$a((java.util.Map) linkedHashMap);
        view.k("versions", (kotlin.jvm.functions.Function1) item);
        return new A.i((java.util.Map) linkedHashMap);
    }
}
