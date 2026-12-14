package e7;

/** LazyJVM.kt */
public class i {
    public i() {}

    public static e7.g a(e7.k mode, t7.a initializer) {
        kotlin.jvm.internal.p.g((Object) mode, "mode");
        kotlin.jvm.internal.p.g((Object) initializer, "initializer");
        int[] array = e7.i$a.a;
        int value = ((Enum) mode).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            e7.r item = new e7.r(initializer, (Object) null, 2, (kotlin.jvm.internal.h) null);
            return item;
        }
        if (value2 == 2) {
            e7.q item2 = new e7.q(initializer);
            return item2;
        }
        if (value2 != 3) {
            e7.l item3 = new e7.l();
            throw item3;
        }
        e7.F item4 = new e7.F(initializer);
        return item4;
    }

    public static e7.g b(t7.a initializer) {
        kotlin.jvm.internal.p.g((Object) initializer, "initializer");
        e7.r item = new e7.r(initializer, (Object) null, 2, (kotlin.jvm.internal.h) null);
        return item;
    }
}
