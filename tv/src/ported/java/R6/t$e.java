package R6;

/** DescriptorVisibilities.java */
public final class t$e extends R6.r {
    public t$e(R6.o0 item) {
        super(item);
    }

    private static void g(int value) {
        Object[] array = new Object[3];
        if (value == 1) {
            array[0] = "from";
            array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
            array[2] = "isVisible";
            String text = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        array[0] = "what";
        array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
        array[2] = "isVisible";
        String text2 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
        IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
        throw illegalArgumentException2;
    }

    public boolean e(C7.g item, R6.q item2, R6.m item3, boolean flag) {
        if (item2 != null) {
            if (item3 != null) {
                R6.u item4 = R6.t.a;
                boolean flag2 = item4.e(item, item2, item3, flag);
                if (!flag2) {
                    return false;
                }
                C7.g item5 = R6.t.n;
                if (item != item5) {
                    C7.g item6 = R6.t.b();
                    if (item != item6) {
                        Class type = R6.e.class;
                        R6.m item7 = u7.f.q((R6.m) item2, type);
                        if (item7 == null) {
                            return false;
                        }
                        boolean flag3 = item instanceof C7.i;
                        if (!flag3) {
                            return false;
                        }
                        C7.i item8 = (C7.i) item;
                        R6.e item9 = item8.p();
                        R6.e item10 = item9.a();
                        R6.m item11 = item7.a();
                        return item10.equals((Object) item11);
                    }
                    return false;
                }
                return true;
            }
            R6.t$e.g(1);
            R6.u item12 = R6.t.a;
            boolean flag4 = item12.e(item, item2, item3, flag);
            if (!flag4) {
                return false;
            }
            C7.g item13 = R6.t.n;
            if (item != item13) {
                C7.g item14 = R6.t.b();
                if (item != item14) {
                    Class type2 = R6.e.class;
                    R6.m item15 = u7.f.q((R6.m) item2, type2);
                    if (item15 == null) {
                        return false;
                    }
                    boolean flag5 = item instanceof C7.i;
                    if (!flag5) {
                        return false;
                    }
                    C7.i item16 = (C7.i) item;
                    R6.e item17 = item16.p();
                    R6.e item18 = item17.a();
                    R6.m item19 = item15.a();
                    return item18.equals((Object) item19);
                }
                return false;
            }
            return true;
        }
        R6.t$e.g(0);
        if (item3 != null) {
            R6.u item20 = R6.t.a;
            boolean flag6 = item20.e(item, item2, item3, flag);
            if (!flag6) {
                return false;
            }
            C7.g item21 = R6.t.n;
            if (item != item21) {
                C7.g item22 = R6.t.b();
                if (item != item22) {
                    Class type3 = R6.e.class;
                    R6.m item23 = u7.f.q((R6.m) item2, type3);
                    if (item23 == null) {
                        return false;
                    }
                    boolean flag7 = item instanceof C7.i;
                    if (!flag7) {
                        return false;
                    }
                    C7.i item24 = (C7.i) item;
                    R6.e item25 = item24.p();
                    R6.e item26 = item25.a();
                    R6.m item27 = item23.a();
                    return item26.equals((Object) item27);
                }
                return false;
            }
            return true;
        }
        R6.t$e.g(1);
        R6.u item28 = R6.t.a;
        boolean flag8 = item28.e(item, item2, item3, flag);
        if (!flag8) {
            return false;
        }
        C7.g item29 = R6.t.n;
        if (item != item29) {
            C7.g item30 = R6.t.b();
            if (item != item30) {
                Class type4 = R6.e.class;
                R6.m item31 = u7.f.q((R6.m) item2, type4);
                if (item31 == null) {
                    return false;
                }
                boolean flag9 = item instanceof C7.i;
                if (!flag9) {
                    return false;
                }
                C7.i item32 = (C7.i) item;
                R6.e item33 = item32.p();
                R6.e item34 = item33.a();
                R6.m item35 = item31.a();
                return item34.equals((Object) item35);
            }
            return false;
        }
        return true;
    }
}
