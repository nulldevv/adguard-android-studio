package R6;

/** DescriptorVisibilities.java */
public final class t$j extends R6.r {
    public t$j(R6.o0 item) {
        super(item);
    }

    private static void g(int value) {
        Object[] array = new Object[3];
        if (value == 1) {
            array[0] = "from";
            array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
            array[2] = "isVisible";
            String text = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        array[0] = "what";
        array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
        array[2] = "isVisible";
        String text2 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
        IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
        throw illegalArgumentException2;
    }

    public boolean e(C7.g item, R6.q item2, R6.m item3, boolean flag) {
        if (item2 != null) {
            if (item3 != null) {
                IllegalStateException illegalStateException = new IllegalStateException("Visibility is unknown yet");
                throw illegalStateException;
            }
            R6.t$j.g(1);
            IllegalStateException illegalStateException2 = new IllegalStateException("Visibility is unknown yet");
            throw illegalStateException2;
        }
        R6.t$j.g(0);
        if (item3 != null) {
            IllegalStateException illegalStateException3 = new IllegalStateException("Visibility is unknown yet");
            throw illegalStateException3;
        }
        R6.t$j.g(1);
        IllegalStateException illegalStateException4 = new IllegalStateException("Visibility is unknown yet");
        throw illegalStateException4;
    }
}
