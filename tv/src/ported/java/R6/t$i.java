package R6;

/** DescriptorVisibilities.java */
public final class t$i extends R6.r {
    public t$i(R6.o0 item) {
        super(item);
    }

    private static void g(int value) {
        Object[] array = new Object[3];
        if (value == 1) {
            array[0] = "from";
            array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
            array[2] = "isVisible";
            String text = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        array[0] = "what";
        array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
        array[2] = "isVisible";
        String text2 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
        IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
        throw illegalArgumentException2;
    }

    public boolean e(C7.g item, R6.q item2, R6.m item3, boolean flag) {
        if (item2 != null) {
            if (item3 != null) {
                IllegalStateException illegalStateException = new IllegalStateException("This method shouldn\'t be invoked for LOCAL visibility");
                throw illegalStateException;
            }
            R6.t$i.g(1);
            IllegalStateException illegalStateException2 = new IllegalStateException("This method shouldn\'t be invoked for LOCAL visibility");
            throw illegalStateException2;
        }
        R6.t$i.g(0);
        if (item3 != null) {
            IllegalStateException illegalStateException3 = new IllegalStateException("This method shouldn\'t be invoked for LOCAL visibility");
            throw illegalStateException3;
        }
        R6.t$i.g(1);
        IllegalStateException illegalStateException4 = new IllegalStateException("This method shouldn\'t be invoked for LOCAL visibility");
        throw illegalStateException4;
    }
}
