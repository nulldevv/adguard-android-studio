package M7;

/** EnumEntrySyntheticClassDescriptor.java */
public class n$a$d extends m8.j {
    public final java.util.Set a;
    public final M7.n$a b;

    public n$a$d(M7.n$a item, java.util.Set set) {
        super();
        this.b = item;
        this.a = set;
    }

    public static void f(int value) {
        Object[] array = new Object[3];
        if (value == 1) {
            array[0] = "fromSuper";
            array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
            if (value == 1) {
                array[2] = "conflict";
                String text = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
                throw illegalArgumentException;
            }
            if (value == 2) {
                array[2] = "conflict";
                String text2 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
                throw illegalArgumentException2;
            }
            array[2] = "addFakeOverride";
            String text3 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text3);
            throw illegalArgumentException3;
        }
        if (value == 2) {
            array[0] = "fromCurrent";
            array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
            if (value == 1) {
                array[2] = "conflict";
                String text4 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException(text4);
                throw illegalArgumentException4;
            }
            if (value == 2) {
                array[2] = "conflict";
                String text5 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException5 = new IllegalArgumentException(text5);
                throw illegalArgumentException5;
            }
            array[2] = "addFakeOverride";
            String text6 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException6 = new IllegalArgumentException(text6);
            throw illegalArgumentException6;
        }
        array[0] = "fakeOverride";
        array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
        if (value == 1) {
            array[2] = "conflict";
            String text7 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException7 = new IllegalArgumentException(text7);
            throw illegalArgumentException7;
        }
        if (value == 2) {
            array[2] = "conflict";
            String text8 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException8 = new IllegalArgumentException(text8);
            throw illegalArgumentException8;
        }
        array[2] = "addFakeOverride";
        String text9 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
        IllegalArgumentException illegalArgumentException9 = new IllegalArgumentException(text9);
        throw illegalArgumentException9;
    }

    public void a(J7.b item) {
        if (item != null) {
            m8.l.K(item, (kotlin.jvm.functions.Function1) null);
            java.util.Set set = this.a;
            set.add((Object) item);
            return;
        }
        M7.n$a$d.f(0);
        m8.l.K(item, (kotlin.jvm.functions.Function1) null);
        java.util.Set set2 = this.a;
        set2.add((Object) item);
    }

    public void e(J7.b item, J7.b item2) {
        if (item != null) {
            if (item2 != null) {
                return;
            }
            M7.n$a$d.f(2);
            return;
        }
        M7.n$a$d.f(1);
        if (item2 != null) {
            return;
        }
        M7.n$a$d.f(2);
    }
}
