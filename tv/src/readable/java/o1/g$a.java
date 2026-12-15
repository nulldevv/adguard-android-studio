package o1;

import a3.a;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** ExtensionInfo.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"},
    d2 = {"Lo1/g$a;", "La3/a;", "Lo1/g;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Lo1/g;", "base_tvRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class g$a implements a {
    public g$a() {
    }

    public g$a(h value) {
        this();
    }

    public Object a(f3.a value) {
        return this.b(value);
    }

    public g b(f3.a view) {
        p.f(view, "view");
        String text = view.o("name");
        if (text == null) {
            text = "";
        }

        String text2 = view.o("url");
        String text3 = view.o("sourcePath");
        if (text3 == null) {
            text3 = "";
        }

        String text4 = view.o("metaPath");
        if (text4 == null) {
            text4 = "";
        }

        Boolean value = view.g("enabled");
        boolean flag;
        if (value != null) {
            flag = value;
        } else {
            flag = false;
        }

        Long value2 = view.a("lastUpdateTime");
        long number;
        if (value2 != null) {
            number = value2;
        } else {
            number = 0L;
        }

        return new g(text, text2, text3, text4, flag, number);
    }
}
