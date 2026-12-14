package w8;

/** ProtoEnumFlagsUtils.kt */
public final class C {
    private C() {}

    public static final J7.u a(w8.B LOCAL, d8.x item) {
        kotlin.jvm.internal.p.g((Object) LOCAL, "<this>");
        if (item != null) {
            int[] array = w8.C$a.c;
            int value = ((Enum) item).ordinal();
            int value2 = array[value];
            switch (value2) {
                case 1:
                {
                    J7.u item2 = J7.t.d;
                    kotlin.jvm.internal.p.f((Object) item2, "INTERNAL");
                    return item2;
                }
                case 2:
                {
                    J7.u item3 = J7.t.a;
                    kotlin.jvm.internal.p.f((Object) item3, "PRIVATE");
                    return item3;
                }
                case 3:
                {
                    J7.u item4 = J7.t.b;
                    kotlin.jvm.internal.p.f((Object) item4, "PRIVATE_TO_THIS");
                    return item4;
                }
                case 4:
                {
                    J7.u item5 = J7.t.c;
                    kotlin.jvm.internal.p.f((Object) item5, "PROTECTED");
                    return item5;
                }
                case 5:
                {
                    J7.u item6 = J7.t.e;
                    kotlin.jvm.internal.p.f((Object) item6, "PUBLIC");
                    return item6;
                }
                case 6:
                {
                    J7.u item7 = J7.t.f;
                    kotlin.jvm.internal.p.f((Object) item7, "LOCAL");
                    return item7;
                }
            }
            J7.u item8 = J7.t.a;
            kotlin.jvm.internal.p.f((Object) item8, "PRIVATE");
            return item8;
        }
        switch (-1) {
            case 1:
            {
                J7.u item9 = J7.t.d;
                kotlin.jvm.internal.p.f((Object) item9, "INTERNAL");
                return item9;
            }
            case 2:
            {
                J7.u item10 = J7.t.a;
                kotlin.jvm.internal.p.f((Object) item10, "PRIVATE");
                return item10;
            }
            case 3:
            {
                J7.u item11 = J7.t.b;
                kotlin.jvm.internal.p.f((Object) item11, "PRIVATE_TO_THIS");
                return item11;
            }
            case 4:
            {
                J7.u item12 = J7.t.c;
                kotlin.jvm.internal.p.f((Object) item12, "PROTECTED");
                return item12;
            }
            case 5:
            {
                J7.u item13 = J7.t.e;
                kotlin.jvm.internal.p.f((Object) item13, "PUBLIC");
                return item13;
            }
            case 6:
            {
                J7.u item14 = J7.t.f;
                kotlin.jvm.internal.p.f((Object) item14, "LOCAL");
                return item14;
            }
        }
        J7.u item15 = J7.t.a;
        kotlin.jvm.internal.p.f((Object) item15, "PRIVATE");
        return item15;
    }

    public static final J7.b$a b(w8.B item, d8.j item2) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        if (item2 != null) {
            int[] array = w8.C$a.a;
            int value = ((Enum) item2).ordinal();
            int value2 = array[value];
            if (value2 == 1) {
                return J7.b$a.DECLARATION;
            }
            if (value2 == 2) {
                J7.b$a item3 = J7.b$a.FAKE_OVERRIDE;
                return item3;
            }
            if (value2 == 3) {
                J7.b$a item4 = J7.b$a.DELEGATION;
                return item4;
            }
            if (value2 == 4) {
                J7.b$a item5 = J7.b$a.SYNTHESIZED;
                return item5;
            }
            J7.b$a item6 = J7.b$a.DECLARATION;
            return item6;
        }
        if (-1 == 1) {
            return J7.b$a.DECLARATION;
        }
        if (-1 == 2) {
            J7.b$a item7 = J7.b$a.FAKE_OVERRIDE;
            return item7;
        }
        if (-1 == 3) {
            J7.b$a item8 = J7.b$a.DELEGATION;
            return item8;
        }
        if (-1 == 4) {
            J7.b$a item9 = J7.b$a.SYNTHESIZED;
            return item9;
        }
        J7.b$a item10 = J7.b$a.DECLARATION;
        return item10;
    }
}
