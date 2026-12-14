package E7;

/** ProtoEnumFlagsUtils.kt */
public final class C {
    private C() {}

    public static final R6.u a(E7.B LOCAL, l7.x item) {
        kotlin.jvm.internal.p.f((Object) LOCAL, "<this>");
        if (item != null) {
            int[] array = E7.C$a.c;
            int value = ((Enum) item).ordinal();
            int value2 = array[value];
            switch (value2) {
                case 1:
                {
                    R6.u item2 = R6.t.d;
                    kotlin.jvm.internal.p.e((Object) item2, "INTERNAL");
                    return item2;
                }
                case 2:
                {
                    R6.u item3 = R6.t.a;
                    kotlin.jvm.internal.p.e((Object) item3, "PRIVATE");
                    return item3;
                }
                case 3:
                {
                    R6.u item4 = R6.t.b;
                    kotlin.jvm.internal.p.e((Object) item4, "PRIVATE_TO_THIS");
                    return item4;
                }
                case 4:
                {
                    R6.u item5 = R6.t.c;
                    kotlin.jvm.internal.p.e((Object) item5, "PROTECTED");
                    return item5;
                }
                case 5:
                {
                    R6.u item6 = R6.t.e;
                    kotlin.jvm.internal.p.e((Object) item6, "PUBLIC");
                    return item6;
                }
                case 6:
                {
                    R6.u item7 = R6.t.f;
                    kotlin.jvm.internal.p.e((Object) item7, "LOCAL");
                    return item7;
                }
            }
            R6.u item8 = R6.t.a;
            kotlin.jvm.internal.p.e((Object) item8, "PRIVATE");
            return item8;
        }
        switch (-1) {
            case 1:
            {
                R6.u item9 = R6.t.d;
                kotlin.jvm.internal.p.e((Object) item9, "INTERNAL");
                return item9;
            }
            case 2:
            {
                R6.u item10 = R6.t.a;
                kotlin.jvm.internal.p.e((Object) item10, "PRIVATE");
                return item10;
            }
            case 3:
            {
                R6.u item11 = R6.t.b;
                kotlin.jvm.internal.p.e((Object) item11, "PRIVATE_TO_THIS");
                return item11;
            }
            case 4:
            {
                R6.u item12 = R6.t.c;
                kotlin.jvm.internal.p.e((Object) item12, "PROTECTED");
                return item12;
            }
            case 5:
            {
                R6.u item13 = R6.t.e;
                kotlin.jvm.internal.p.e((Object) item13, "PUBLIC");
                return item13;
            }
            case 6:
            {
                R6.u item14 = R6.t.f;
                kotlin.jvm.internal.p.e((Object) item14, "LOCAL");
                return item14;
            }
        }
        R6.u item15 = R6.t.a;
        kotlin.jvm.internal.p.e((Object) item15, "PRIVATE");
        return item15;
    }

    public static final R6.b$a b(E7.B item, l7.j item2) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        if (item2 != null) {
            int[] array = E7.C$a.a;
            int value = ((Enum) item2).ordinal();
            int value2 = array[value];
            if (value2 == 1) {
                return R6.b$a.DECLARATION;
            }
            if (value2 == 2) {
                R6.b$a item3 = R6.b$a.FAKE_OVERRIDE;
                return item3;
            }
            if (value2 == 3) {
                R6.b$a item4 = R6.b$a.DELEGATION;
                return item4;
            }
            if (value2 == 4) {
                R6.b$a item5 = R6.b$a.SYNTHESIZED;
                return item5;
            }
            R6.b$a item6 = R6.b$a.DECLARATION;
            return item6;
        }
        if (-1 == 1) {
            return R6.b$a.DECLARATION;
        }
        if (-1 == 2) {
            R6.b$a item7 = R6.b$a.FAKE_OVERRIDE;
            return item7;
        }
        if (-1 == 3) {
            R6.b$a item8 = R6.b$a.DELEGATION;
            return item8;
        }
        if (-1 == 4) {
            R6.b$a item9 = R6.b$a.SYNTHESIZED;
            return item9;
        }
        R6.b$a item10 = R6.b$a.DECLARATION;
        return item10;
    }
}
