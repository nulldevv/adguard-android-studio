package R6;

/** DescriptorVisibilities.java */
public final class t$g extends R6.r {
    public t$g(R6.o0 item) {
        super(item);
    }

    private static void g(int value) {
        Object[] array = new Object[3];
        if (value == 1) {
            array[0] = "from";
            array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
            array[2] = "isVisible";
            String text = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        array[0] = "what";
        array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
        array[2] = "isVisible";
        String text2 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
        IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
        throw illegalArgumentException2;
    }

    public boolean e(C7.g item, R6.q item2, R6.m item3, boolean flag) {
        if (item2 != null) {
            if (item3 != null) {
                R6.H item4 = u7.f.g((R6.m) item2);
                R6.H item5 = u7.f.g(item3);
                boolean flag2 = item5.K(item4);
                if (flag2) {
                    P7.l item6 = R6.t.c();
                    return item6.a((R6.m) item2, item3);
                }
                return false;
            }
            R6.t$g.g(1);
            R6.H item7 = u7.f.g((R6.m) item2);
            R6.H item8 = u7.f.g(item3);
            boolean flag3 = item8.K(item7);
            if (flag3) {
                P7.l item9 = R6.t.c();
                return item9.a((R6.m) item2, item3);
            }
            return false;
        }
        R6.t$g.g(0);
        if (item3 != null) {
            R6.H item10 = u7.f.g((R6.m) item2);
            R6.H item11 = u7.f.g(item3);
            boolean flag4 = item11.K(item10);
            if (flag4) {
                P7.l item12 = R6.t.c();
                return item12.a((R6.m) item2, item3);
            }
            return false;
        }
        R6.t$g.g(1);
        R6.H item13 = u7.f.g((R6.m) item2);
        R6.H item14 = u7.f.g(item3);
        boolean flag5 = item14.K(item13);
        if (flag5) {
            P7.l item15 = R6.t.c();
            return item15.a((R6.m) item2, item3);
        }
        return false;
    }
}
