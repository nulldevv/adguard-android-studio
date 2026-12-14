package a7;

/** JavaDescriptorVisibilities.java */
public final class s$a extends R6.r {
    public s$a(R6.o0 item) {
        super(item);
    }

    private static void g(int value) {
        Object[] array = new Object[3];
        if (value == 1) {
            array[0] = "from";
            array[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1";
            array[2] = "isVisible";
            String text = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        array[0] = "what";
        array[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1";
        array[2] = "isVisible";
        String text2 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
        IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
        throw illegalArgumentException2;
    }

    public boolean e(C7.g item, R6.q item2, R6.m item3, boolean flag) {
        if (item2 != null) {
            if (item3 != null) {
                return a7.s.b((R6.m) item2, item3);
            }
            a7.s$a.g(1);
            return a7.s.b((R6.m) item2, item3);
        }
        a7.s$a.g(0);
        if (item3 != null) {
            return a7.s.b((R6.m) item2, item3);
        }
        a7.s$a.g(1);
        return a7.s.b((R6.m) item2, item3);
    }
}
