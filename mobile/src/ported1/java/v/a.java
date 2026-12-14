package v;

/** DevSettingsManager.kt */
public final class a {
    public final E1.e a;
    public final D1.a b;
    public final v.a$a c;

    public a(E1.e storage, D1.a configurations) {
        kotlin.jvm.internal.p.g((Object) storage, "storage");
        kotlin.jvm.internal.p.g((Object) configurations, "configurations");
        this.a = storage;
        this.b = configurations;
        v.a$a item = new v.a$a();
        this.c = item;
    }

    public final String a() {
        E1.e item = this.a;
        String text = item.c();
        if (text != null) {
            return text;
        }
        v.a$a item2 = this.c;
        return item2.a();
    }

    public final String b() {
        E1.e item = this.a;
        String text = item.a();
        if (text != null) {
            return text;
        }
        D1.a item2 = this.b;
        return item2.a();
    }

    public final boolean c() {
        E1.e item = this.a;
        Boolean item2 = item.e();
        if (item2 == null) {
            v.a$a item3 = this.c;
            return item3.b();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public final void d(String value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        E1.e item = this.a;
        item.h(value);
    }

    public final void e(String value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        E1.e item = this.a;
        item.f(value);
    }

    public final void f(boolean flag) {
        E1.e item = this.a;
        Boolean item2 = Boolean.valueOf(flag);
        item.g(item2);
    }
}
