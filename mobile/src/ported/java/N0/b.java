package N0;

/** ActiveProtectionStateImpl.kt */
public final class b implements N0.a {
    public volatile Boolean a;

    public b(m3.e bus) {
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        N0.b$a item = new N0.b$a((Object) this);
        Class type = T0.i.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        bus.b((Object) kClass, false, true, true, (kotlin.jvm.functions.Function1) item);
    }

    public static final void a(N0.b item, T0.i item2) {
        item.b(item2);
    }

    public final void b(T0.i item) {
        T0.i$d item2 = item.f();
        int[] array = N0.b$b.a;
        int value = ((Enum) item2).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            Boolean item3 = Boolean.FALSE;
            this.a = item3;
            return;
        }
        if (value2 == 2) {
            Boolean item4 = Boolean.FALSE;
            this.a = item4;
            return;
        }
        if (value2 == 3) {
            Boolean item5 = Boolean.TRUE;
            this.a = item5;
            return;
        }
        if (value2 == 4) {
            Boolean item6 = Boolean.TRUE;
            this.a = item6;
            return;
        }
        if (value2 != 5) {
            e7.l item7 = new e7.l();
            throw item7;
        }
        Boolean item8 = Boolean.TRUE;
        this.a = item8;
    }

    public Boolean isEnabled() {
        return this.a;
    }
}
