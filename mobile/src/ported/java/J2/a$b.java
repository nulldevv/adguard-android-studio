package J2;

/** AppLanguageViewModel.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final J2.a e;
    public final String i;

    public a$b(J2.a item, String text) {
        super(1);
        this.e = item;
        this.i = text;
    }

    public final J2.a$a a(J2.a$a configuration) {
        kotlin.jvm.internal.p.g((Object) configuration, "configuration");
        J2.a item = this.e;
        a1.a item2 = J2.a.m(item);
        String text = this.i;
        item2.l3(text);
        String text2 = this.i;
        configuration.h(text2);
        return configuration;
    }

    public Object invoke(Object object) {
        J2.a$a item = (J2.a$a) object;
        J2.a$a item2 = this.a(item);
        return item2;
    }
}
