package w8;

/** ProtoEnumFlags.kt */
public final class B {
    public static final w8.B a;

    static {
        w8.B item = new w8.B();
        a = item;
    }

    public B() {}

    public final J7.f a(d8.c$c item) {
        if (item != null) {
            int[] array = w8.B$a.d;
            int value = ((Enum) item).ordinal();
            int value2 = array[value];
            switch (value2) {
                case 1:
                {
                    return J7.f.CLASS;
                }
                case 2:
                {
                    J7.f item2 = J7.f.INTERFACE;
                    return item2;
                }
                case 3:
                {
                    J7.f item3 = J7.f.ENUM_CLASS;
                    return item3;
                }
                case 4:
                {
                    J7.f item4 = J7.f.ENUM_ENTRY;
                    return item4;
                }
                case 5:
                {
                    J7.f item5 = J7.f.ANNOTATION_CLASS;
                    return item5;
                }
                case 6:
                case 7:
                {
                    J7.f item6 = J7.f.OBJECT;
                    return item6;
                }
            }
            J7.f item7 = J7.f.CLASS;
            return item7;
        }
        switch (-1) {
            case 1:
            {
                return J7.f.CLASS;
            }
            case 2:
            {
                J7.f item8 = J7.f.INTERFACE;
                return item8;
            }
            case 3:
            {
                J7.f item9 = J7.f.ENUM_CLASS;
                return item9;
            }
            case 4:
            {
                J7.f item10 = J7.f.ENUM_ENTRY;
                return item10;
            }
            case 5:
            {
                J7.f item11 = J7.f.ANNOTATION_CLASS;
                return item11;
            }
            case 6:
            case 7:
            {
                J7.f item12 = J7.f.OBJECT;
                return item12;
            }
        }
        J7.f item13 = J7.f.CLASS;
        return item13;
    }

    public final J7.E b(d8.k item) {
        if (item != null) {
            int[] array = w8.B$a.a;
            int value = ((Enum) item).ordinal();
            int value2 = array[value];
            if (value2 == 1) {
                return J7.E.FINAL;
            }
            if (value2 == 2) {
                J7.E item2 = J7.E.OPEN;
                return item2;
            }
            if (value2 == 3) {
                J7.E item3 = J7.E.ABSTRACT;
                return item3;
            }
            if (value2 == 4) {
                J7.E item4 = J7.E.SEALED;
                return item4;
            }
            J7.E item5 = J7.E.FINAL;
            return item5;
        }
        if (-1 == 1) {
            return J7.E.FINAL;
        }
        if (-1 == 2) {
            J7.E item6 = J7.E.OPEN;
            return item6;
        }
        if (-1 == 3) {
            J7.E item7 = J7.E.ABSTRACT;
            return item7;
        }
        if (-1 == 4) {
            J7.E item8 = J7.E.SEALED;
            return item8;
        }
        J7.E item9 = J7.E.FINAL;
        return item9;
    }

    public final A8.x0 c(d8.q$b$c projection) {
        kotlin.jvm.internal.p.g((Object) projection, "projection");
        int[] array = w8.B$a.g;
        int value = ((Enum) projection).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return A8.x0.IN_VARIANCE;
        }
        if (value2 == 2) {
            A8.x0 item = A8.x0.OUT_VARIANCE;
            return item;
        }
        if (value2 == 3) {
            A8.x0 item2 = A8.x0.INVARIANT;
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
        e7.l item3 = new e7.l();
        throw item3;
    }

    public final A8.x0 d(d8.s$c variance) {
        kotlin.jvm.internal.p.g((Object) variance, "variance");
        int[] array = w8.B$a.f;
        int value = ((Enum) variance).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return A8.x0.IN_VARIANCE;
        }
        if (value2 == 2) {
            A8.x0 item = A8.x0.OUT_VARIANCE;
            return item;
        }
        if (value2 != 3) {
            e7.l item2 = new e7.l();
            throw item2;
        }
        A8.x0 item3 = A8.x0.INVARIANT;
        return item3;
    }
}
