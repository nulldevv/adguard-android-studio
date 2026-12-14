package q0;

/** LogDataManager.kt */
public final class a$k {
    public long a;
    public final m3.e b;
    public long c;
    public int d;

    public a$k(long value, m3.e bus) {
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        this.a = value;
        this.b = bus;
    }

    public a$k(long value, m3.e item, int value2, kotlin.jvm.internal.h item2) {
        this(((value2 & 1) != 0 ? 0L : value), item);
    }

    public final void a() {
        m3.e item = this.b;
        q0.a$j item2 = new q0.a$j(100);
        Class type = q0.a$j.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item.a((Object) kClass, (Object) item2);
    }

    public final void b() {
        m3.e item = this.b;
        q0.a$j item2 = new q0.a$j(-1);
        Class type = q0.a$j.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item.a((Object) kClass, (Object) item2);
    }

    public final void c(long value) {
        this.a = value;
    }

    public final void d() {
        m3.e item = this.b;
        q0.a$j item2 = new q0.a$j(0);
        Class type = q0.a$j.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item.a((Object) kClass, (Object) item2);
    }

    public final void e(long value) {
        long value2 = this.c;
        long value3 = (value2 + value);
        this.c = value3;
        long value4 = (long) 100;
        long value5 = (value3 * value4);
        long value6 = this.a;
        long value7 = (value5 / value6);
        int value8 = (int) value7;
        int value9 = this.d;
        if (value8 == value9) {
            return;
        }
        this.d = value8;
        m3.e item = this.b;
        q0.a$j item2 = new q0.a$j(value8);
        Class type = q0.a$j.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item.a((Object) kClass, (Object) item2);
    }
}
