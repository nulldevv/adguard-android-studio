package m8;

/** MemberComparator.java */
public class i implements java.util.Comparator {
    public static final m8.i e;

    static {
        m8.i item = new m8.i();
        e = item;
    }

    public i() {}

    public static Integer b(J7.m item, J7.m item2) {
        int value = m8.i.c(item2);
        int value2 = m8.i.c(item);
        int value3 = (value - value2);
        if (value3 == 0) {
            boolean flag = m8.f.B(item);
            if (!flag) {
                i8.f item3 = ((J7.J) item).getName();
                i8.f item4 = ((J7.J) item2).getName();
                int value4 = item3.e(item4);
                if (value4 == 0) {
                    return null;
                }
                return Integer.valueOf(value4);
            }
            boolean flag2 = m8.f.B(item2);
            if (!flag2) {
                i8.f item5 = ((J7.J) item).getName();
                i8.f item6 = ((J7.J) item2).getName();
                int value5 = item5.e(item6);
                if (value5 == 0) {
                    return null;
                }
                return Integer.valueOf(value5);
            }
            return Integer.valueOf(0);
        }
        return Integer.valueOf(value3);
    }

    public static int c(J7.m item) {
        boolean flag = m8.f.B(item);
        if (!flag) {
            boolean flag2 = item instanceof J7.l;
            if (!flag2) {
                boolean flag3 = item instanceof J7.V;
                if (!flag3) {
                    boolean flag4 = item instanceof J7.y;
                    if (!flag4) {
                        boolean flag5 = item instanceof J7.e;
                        if (!flag5) {
                            boolean flag6 = item instanceof J7.f0;
                            if (!flag6) {
                                return 0;
                            }
                            return 1;
                        }
                        return 2;
                    }
                    J7.y item2 = (J7.y) item;
                    J7.Y item3 = ((J7.a) item2).e0();
                    if (item3 != null) {
                        return 3;
                    }
                    return 4;
                }
                J7.V item4 = (J7.V) item;
                J7.Y item5 = ((J7.a) item4).e0();
                if (item5 != null) {
                    return 5;
                }
                return 6;
            }
            return 7;
        }
        return 8;
    }

    public int a(J7.m item, J7.m item2) {
        Integer integer = m8.i.b(item, item2);
        if (integer == null) {
            return 0;
        }
        int value = integer.intValue();
        return value;
    }

    public int compare(Object object, Object object2) {
        J7.m item = (J7.m) object;
        J7.m item2 = (J7.m) object2;
        return this.a(item, item2);
    }
}
