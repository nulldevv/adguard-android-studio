package h1;

/** FilterTag.kt */
public final class c$a implements a3.a {
    public c$a() {}

    public c$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        h1.c item2 = this.b(item);
        return item2;
    }

    public h1.c b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        Integer integer = view.b("id");
        if (integer == null) {
            String text = view.o("keyword");
            if (text != null) {
                return new h1.c(0, text);
            }
            return new h1.c(0, "");
        }
        int value = integer.intValue();
        String text2 = view.o("keyword");
        if (text2 != null) {
            return new h1.c(value, text2);
        }
        return new h1.c(value, "");
    }
}
