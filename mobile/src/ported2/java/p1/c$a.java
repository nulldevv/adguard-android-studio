package p1;

/** FilterTag.kt */
public final class c$a implements X3.a {
    public c$a() {}

    public c$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        p1.c item2 = this.b(item);
        return item2;
    }

    public p1.c b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Integer integer = view.b("id");
        if (integer == null) {
            String text = view.p("keyword");
            if (text != null) {
                return new p1.c(0, text);
            }
            return new p1.c(0, "");
        }
        int value = integer.intValue();
        String text2 = view.p("keyword");
        if (text2 != null) {
            return new p1.c(value, text2);
        }
        return new p1.c(value, "");
    }
}
