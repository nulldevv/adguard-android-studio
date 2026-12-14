package v2;

/** DuckDuckGoSuggestionResponse.kt */
public final class j$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final v2.j$a$a$a e;

    static {
        v2.j$a$a$a item = new v2.j$a$a$a();
        e = item;
    }

    public j$a$a$a() {
        super(1);
    }

    public final String a(c4.a obj) {
        kotlin.jvm.internal.p.g((Object) obj, "obj");
        return obj.p("phrase");
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        String text = this.a(item);
        return text;
    }
}
