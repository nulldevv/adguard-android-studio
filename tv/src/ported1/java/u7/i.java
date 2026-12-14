package u7;

/** MemberComparator.java */
public class i implements java.util.Comparator {
    public static final u7.i e;

    static {
        u7.i item = new u7.i();
        e = item;
    }

    public i() {}

    public static Integer b(R6.m item, R6.m item2) {
        int value = u7.i.c(item2);
        int value2 = u7.i.c(item);
        int value3 = (value - value2);
        if (value3 == 0) {
            boolean flag = u7.f.B(item);
            if (!flag) {
                q7.f item3 = ((R6.J) item).getName();
                q7.f item4 = ((R6.J) item2).getName();
                int value4 = item3.f(item4);
                if (value4 == 0) {
                    return null;
                }
                return Integer.valueOf(value4);
            }
            boolean flag2 = u7.f.B(item2);
            if (!flag2) {
                q7.f item5 = ((R6.J) item).getName();
                q7.f item6 = ((R6.J) item2).getName();
                int value5 = item5.f(item6);
                if (value5 == 0) {
                    return null;
                }
                return Integer.valueOf(value5);
            }
            return Integer.valueOf(0);
        }
        return Integer.valueOf(value3);
    }

    public static int c(R6.m item) {
        boolean flag = u7.f.B(item);
        if (!flag) {
            boolean flag2 = item instanceof R6.l;
            if (!flag2) {
                boolean flag3 = item instanceof R6.V;
                if (!flag3) {
                    boolean flag4 = item instanceof R6.y;
                    if (!flag4) {
                        boolean flag5 = item instanceof R6.e;
                        if (!flag5) {
                            boolean flag6 = item instanceof R6.f0;
                            if (!flag6) {
                                return 0;
                            }
                            return 1;
                        }
                        return 2;
                    }
                    R6.y item2 = (R6.y) item;
                    R6.Y item3 = ((R6.a) item2).h0();
                    if (item3 != null) {
                        return 3;
                    }
                    return 4;
                }
                R6.V item4 = (R6.V) item;
                R6.Y item5 = ((R6.a) item4).h0();
                if (item5 != null) {
                    return 5;
                }
                return 6;
            }
            return 7;
        }
        return 8;
    }

    public int a(R6.m item, R6.m item2) {
        Integer integer = u7.i.b(item, item2);
        if (integer == null) {
            return 0;
        }
        int value = integer.intValue();
        return value;
    }

    public int compare(Object object, Object object2) {
        R6.m item = (R6.m) object;
        R6.m item2 = (R6.m) object2;
        return this.a(item, item2);
    }
}
