package t;

/** DevSettingsManager.kt */
public final class a {
    public final t1.e a;
    public final s1.a b;
    public final t.a$a c;

    public a(t1.e storage, s1.a configurations) {
        kotlin.jvm.internal.p.f((Object) storage, "storage");
        kotlin.jvm.internal.p.f((Object) configurations, "configurations");
        this.a = storage;
        this.b = configurations;
        t.a$a item = new t.a$a();
        this.c = item;
    }

    public final String a() {
        t1.e item = this.a;
        String text = item.c();
        if (text != null) {
            return text;
        }
        t.a$a item2 = this.c;
        return item2.a();
    }

    public final String b() {
        t1.e item = this.a;
        String text = item.a();
        if (text != null) {
            return text;
        }
        s1.a item2 = this.b;
        return item2.a();
    }

    public final boolean c() {
        t1.e item = this.a;
        Boolean item2 = item.e();
        if (item2 == null) {
            t.a$a item3 = this.c;
            return item3.b();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public final void d(String value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        t1.e item = this.a;
        item.h(value);
    }

    public final void e(String value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        t1.e item = this.a;
        item.f(value);
    }

    public final void f(boolean flag) {
        t1.e item = this.a;
        Boolean item2 = Boolean.valueOf(flag);
        item.g(item2);
    }
}
