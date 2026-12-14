package J7;

/** DescriptorVisibilities.java */
public final class t$e extends J7.r {
    public t$e(J7.o0 item) {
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

    public boolean e(u8.g item, J7.q item2, J7.m item3, boolean flag) {
        if (item2 != null) {
            if (item3 != null) {
                J7.u item4 = J7.t.a;
                boolean flag2 = item4.e(item, item2, item3, flag);
                if (!flag2) {
                    return false;
                }
                u8.g item5 = J7.t.n;
                if (item != item5) {
                    u8.g item6 = J7.t.b();
                    if (item != item6) {
                        Class type = J7.e.class;
                        J7.m item7 = m8.f.q((J7.m) item2, type);
                        if (item7 == null) {
                            return false;
                        }
                        boolean flag3 = item instanceof u8.i;
                        if (!flag3) {
                            return false;
                        }
                        u8.i item8 = (u8.i) item;
                        J7.e item9 = item8.q();
                        J7.e item10 = item9.a();
                        J7.m item11 = item7.a();
                        return item10.equals((Object) item11);
                    }
                    return false;
                }
                return true;
            }
            J7.t$e.g(1);
            J7.u item12 = J7.t.a;
            boolean flag4 = item12.e(item, item2, item3, flag);
            if (!flag4) {
                return false;
            }
            u8.g item13 = J7.t.n;
            if (item != item13) {
                u8.g item14 = J7.t.b();
                if (item != item14) {
                    Class type2 = J7.e.class;
                    J7.m item15 = m8.f.q((J7.m) item2, type2);
                    if (item15 == null) {
                        return false;
                    }
                    boolean flag5 = item instanceof u8.i;
                    if (!flag5) {
                        return false;
                    }
                    u8.i item16 = (u8.i) item;
                    J7.e item17 = item16.q();
                    J7.e item18 = item17.a();
                    J7.m item19 = item15.a();
                    return item18.equals((Object) item19);
                }
                return false;
            }
            return true;
        }
        J7.t$e.g(0);
        if (item3 != null) {
            J7.u item20 = J7.t.a;
            boolean flag6 = item20.e(item, item2, item3, flag);
            if (!flag6) {
                return false;
            }
            u8.g item21 = J7.t.n;
            if (item != item21) {
                u8.g item22 = J7.t.b();
                if (item != item22) {
                    Class type3 = J7.e.class;
                    J7.m item23 = m8.f.q((J7.m) item2, type3);
                    if (item23 == null) {
                        return false;
                    }
                    boolean flag7 = item instanceof u8.i;
                    if (!flag7) {
                        return false;
                    }
                    u8.i item24 = (u8.i) item;
                    J7.e item25 = item24.q();
                    J7.e item26 = item25.a();
                    J7.m item27 = item23.a();
                    return item26.equals((Object) item27);
                }
                return false;
            }
            return true;
        }
        J7.t$e.g(1);
        J7.u item28 = J7.t.a;
        boolean flag8 = item28.e(item, item2, item3, flag);
        if (!flag8) {
            return false;
        }
        u8.g item29 = J7.t.n;
        if (item != item29) {
            u8.g item30 = J7.t.b();
            if (item != item30) {
                Class type4 = J7.e.class;
                J7.m item31 = m8.f.q((J7.m) item2, type4);
                if (item31 == null) {
                    return false;
                }
                boolean flag9 = item instanceof u8.i;
                if (!flag9) {
                    return false;
                }
                u8.i item32 = (u8.i) item;
                J7.e item33 = item32.q();
                J7.e item34 = item33.a();
                J7.m item35 = item31.a();
                return item34.equals((Object) item35);
            }
            return false;
        }
        return true;
    }
}
