package M1;

import X3.a;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** Filter_N97_b4ffe63840.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"},
    d2 = {"LM1/a$a;", "LX3/a;", "LM1/a;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LM1/a;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class a$a implements a {
    public a$a() {
    }

    public a$a(h value) {
        this();
    }

    public Object a(c4.a value) {
        return this.b(value);
    }

    public M1.a b(c4.a view) {
        p.g(view, "view");
        Integer integer = view.b("id");
        int number;
        if (integer != null) {
            number = integer;
        } else {
            number = 0;
        }

        String text = view.p("title");
        String text2 = view.p("description");
        String text3 = view.p("downloadUrl");
        if (text3 == null) {
            text3 = "";
        }

        Boolean value = view.g("isEnabled");
        boolean flag;
        if (value != null) {
            flag = value;
        } else {
            flag = false;
        }

        value = view.g("isTrusted");
        boolean flag2;
        if (value != null) {
            flag2 = value;
        } else {
            flag2 = false;
        }

        Long value2 = view.a("lastDownloadTime");
        String text4 = view.p("filterBody");
        String text5 = text4;
        if (text4 == null) {
            text5 = "";
        }

        return new M1.a(number, text, text2, text3, flag, flag2, value2, text5);
    }
}
