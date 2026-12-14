package y;

/** SessionStartResponseDto.kt */
public final class i$a implements a3.a {
    public i$a() {}

    public i$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        y.i item2 = this.b(item);
        return item2;
    }

    public y.i b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        y.i$a$a item = new y.i$a$a((java.util.Map) linkedHashMap);
        view.k("versions", (kotlin.jvm.functions.Function1) item);
        return new y.i((java.util.Map) linkedHashMap);
    }
}
