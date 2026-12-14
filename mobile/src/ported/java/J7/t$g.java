package J7;

/** DescriptorVisibilities.java */
public final class t$g extends J7.r {
    public t$g(J7.o0 item) {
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

    public boolean e(u8.g item, J7.q item2, J7.m item3, boolean flag) {
        if (item2 != null) {
            if (item3 != null) {
                J7.H item4 = m8.f.g((J7.m) item2);
                J7.H item5 = m8.f.g(item3);
                boolean flag2 = item5.z0(item4);
                if (flag2) {
                    H8.l item6 = J7.t.c();
                    return item6.a((J7.m) item2, item3);
                }
                return false;
            }
            J7.t$g.g(1);
            J7.H item7 = m8.f.g((J7.m) item2);
            J7.H item8 = m8.f.g(item3);
            boolean flag3 = item8.z0(item7);
            if (flag3) {
                H8.l item9 = J7.t.c();
                return item9.a((J7.m) item2, item3);
            }
            return false;
        }
        J7.t$g.g(0);
        if (item3 != null) {
            J7.H item10 = m8.f.g((J7.m) item2);
            J7.H item11 = m8.f.g(item3);
            boolean flag4 = item11.z0(item10);
            if (flag4) {
                H8.l item12 = J7.t.c();
                return item12.a((J7.m) item2, item3);
            }
            return false;
        }
        J7.t$g.g(1);
        J7.H item13 = m8.f.g((J7.m) item2);
        J7.H item14 = m8.f.g(item3);
        boolean flag5 = item14.z0(item13);
        if (flag5) {
            H8.l item15 = J7.t.c();
            return item15.a((J7.m) item2, item3);
        }
        return false;
    }
}
