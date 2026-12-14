package o2;
import t7.a;
import I0.d;

/** DI.kt */
public final class f0$e extends kotlin.jvm.internal.r implements a {
    public final String e;

    public f0$e(String text) {
        super(0);
        this.e = text;
    }

    public final Object invoke() {
        v3.d item = v3.d.a;
        Class type = d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        String text = this.e;
        return item.f((Object) kClass, text);
    }
}
