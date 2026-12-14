package m6;

/** LazyJVM.kt */
public class i {
    public i() {}

    public static m6.g a(B6.a initializer) {
        kotlin.jvm.internal.p.f((Object) initializer, "initializer");
        m6.r item = new m6.r(initializer, (Object) null, 2, (kotlin.jvm.internal.h) null);
        return item;
    }

    public static m6.g b(m6.k mode, B6.a initializer) {
        kotlin.jvm.internal.p.f((Object) mode, "mode");
        kotlin.jvm.internal.p.f((Object) initializer, "initializer");
        int[] array = m6.i$a.a;
        int value = ((Enum) mode).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            m6.r item = new m6.r(initializer, (Object) null, 2, (kotlin.jvm.internal.h) null);
            return item;
        }
        if (value2 == 2) {
            m6.q item2 = new m6.q(initializer);
            return item2;
        }
        if (value2 != 3) {
            m6.l item3 = new m6.l();
            throw item3;
        }
        m6.F item4 = new m6.F(initializer);
        return item4;
    }
}
