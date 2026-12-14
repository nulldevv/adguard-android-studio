package E7;

/** ProtoEnumFlags.kt */
public final class B {
    public static final E7.B a;

    static {
        E7.B item = new E7.B();
        a = item;
    }

    public B() {}

    public final R6.f a(l7.c$c item) {
        if (item != null) {
            int[] array = E7.B$a.d;
            int value = ((Enum) item).ordinal();
            int value2 = array[value];
            switch (value2) {
                case 1:
                {
                    return R6.f.CLASS;
                }
                case 2:
                {
                    R6.f item2 = R6.f.INTERFACE;
                    return item2;
                }
                case 3:
                {
                    R6.f item3 = R6.f.ENUM_CLASS;
                    return item3;
                }
                case 4:
                {
                    R6.f item4 = R6.f.ENUM_ENTRY;
                    return item4;
                }
                case 5:
                {
                    R6.f item5 = R6.f.ANNOTATION_CLASS;
                    return item5;
                }
                case 6:
                case 7:
                {
                    R6.f item6 = R6.f.OBJECT;
                    return item6;
                }
            }
            R6.f item7 = R6.f.CLASS;
            return item7;
        }
        switch (-1) {
            case 1:
            {
                return R6.f.CLASS;
            }
            case 2:
            {
                R6.f item8 = R6.f.INTERFACE;
                return item8;
            }
            case 3:
            {
                R6.f item9 = R6.f.ENUM_CLASS;
                return item9;
            }
            case 4:
            {
                R6.f item10 = R6.f.ENUM_ENTRY;
                return item10;
            }
            case 5:
            {
                R6.f item11 = R6.f.ANNOTATION_CLASS;
                return item11;
            }
            case 6:
            case 7:
            {
                R6.f item12 = R6.f.OBJECT;
                return item12;
            }
        }
        R6.f item13 = R6.f.CLASS;
        return item13;
    }

    public final R6.E b(l7.k item) {
        if (item != null) {
            int[] array = E7.B$a.a;
            int value = ((Enum) item).ordinal();
            int value2 = array[value];
            if (value2 == 1) {
                return R6.E.FINAL;
            }
            if (value2 == 2) {
                R6.E item2 = R6.E.OPEN;
                return item2;
            }
            if (value2 == 3) {
                R6.E item3 = R6.E.ABSTRACT;
                return item3;
            }
            if (value2 == 4) {
                R6.E item4 = R6.E.SEALED;
                return item4;
            }
            R6.E item5 = R6.E.FINAL;
            return item5;
        }
        if (-1 == 1) {
            return R6.E.FINAL;
        }
        if (-1 == 2) {
            R6.E item6 = R6.E.OPEN;
            return item6;
        }
        if (-1 == 3) {
            R6.E item7 = R6.E.ABSTRACT;
            return item7;
        }
        if (-1 == 4) {
            R6.E item8 = R6.E.SEALED;
            return item8;
        }
        R6.E item9 = R6.E.FINAL;
        return item9;
    }

    public final I7.x0 c(l7.q$b$c projection) {
        kotlin.jvm.internal.p.f((Object) projection, "projection");
        int[] array = E7.B$a.g;
        int value = ((Enum) projection).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return I7.x0.IN_VARIANCE;
        }
        if (value2 == 2) {
            I7.x0 item = I7.x0.OUT_VARIANCE;
            return item;
        }
        if (value2 == 3) {
            I7.x0 item2 = I7.x0.INVARIANT;
            return item2;
        }
        if (value2 == 4) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Only IN, OUT and INV are supported. Actual argument: ");
            stringBuilder.append((Object) projection);
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        m6.l item3 = new m6.l();
        throw item3;
    }

    public final I7.x0 d(l7.s$c variance) {
        kotlin.jvm.internal.p.f((Object) variance, "variance");
        int[] array = E7.B$a.f;
        int value = ((Enum) variance).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return I7.x0.IN_VARIANCE;
        }
        if (value2 == 2) {
            I7.x0 item = I7.x0.OUT_VARIANCE;
            return item;
        }
        if (value2 != 3) {
            m6.l item2 = new m6.l();
            throw item2;
        }
        I7.x0 item3 = I7.x0.INVARIANT;
        return item3;
    }
}
