package lowered.S0;

/** PromotionResponse.kt (S0.b$c) */
public final class PromotionResponse$c {
    public String name;
    public String coupon;
    public String locale;
    public String title;
    public String description;
    /** LS0/a; */
    public Object cta;
    /** Ljava/lang/Long; */
    public Object startTimeMillis;
    /** Ljava/lang/Long; */
    public Object endTimeMillis;

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LS0/a;Ljava/lang/Long;Ljava/lang/Long;)V */
    public static void initialize(Object self, Object name, Object coupon, Object locale, Object title, Object description, Object cta, Object startTimeMillis, Object endTimeMillis) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.S0.PromotionResponse$c) self).name = name;
        ((api.S0.PromotionResponse$c) self).coupon = coupon;
        ((api.S0.PromotionResponse$c) self).locale = locale;
        ((api.S0.PromotionResponse$c) self).title = title;
        ((api.S0.PromotionResponse$c) self).description = description;
        ((api.S0.PromotionResponse$c) self).cta = cta;
        ((api.S0.PromotionResponse$c) self).startTimeMillis = startTimeMillis;
        ((api.S0.PromotionResponse$c) self).endTimeMillis = endTimeMillis;
        return;
    }

    /** a()LS0/a; */
    public static Object getCta(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S0.PromotionResponse$c) self).cta;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object getDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S0.PromotionResponse$c) self).description;
        return o0;
    }

    /** c()Ljava/lang/Long; */
    public static Object getEndTimeMillis(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S0.PromotionResponse$c) self).endTimeMillis;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S0.PromotionResponse$c) self).name;
        return o0;
    }

    /** e()Ljava/lang/Long; */
    public static Object getStartTimeMillis(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S0.PromotionResponse$c) self).startTimeMillis;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.S0.PromotionResponse$c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.S0.PromotionResponse$c.class);
                    o1 = ((api.S0.PromotionResponse$c) self).name;
                    o3 = ((api.S0.PromotionResponse$c) other).name;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.S0.PromotionResponse$c) self).coupon;
                    o3 = ((api.S0.PromotionResponse$c) other).coupon;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.S0.PromotionResponse$c) self).locale;
                    o3 = ((api.S0.PromotionResponse$c) other).locale;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.S0.PromotionResponse$c) self).title;
                    o3 = ((api.S0.PromotionResponse$c) other).title;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.S0.PromotionResponse$c) self).description;
                    o3 = ((api.S0.PromotionResponse$c) other).description;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.S0.PromotionResponse$c) self).cta;
                    o3 = ((api.S0.PromotionResponse$c) other).cta;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.S0.PromotionResponse$c) self).startTimeMillis;
                    o3 = ((api.S0.PromotionResponse$c) other).startTimeMillis;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.S0.PromotionResponse$c) self).endTimeMillis;
                    other = ((api.S0.PromotionResponse$c) other).endTimeMillis;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S0.PromotionResponse$c) self).title;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.PromotionResponse$c) self).name;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.String) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.S0.PromotionResponse$c) self).coupon;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.S0.PromotionResponse$c) self).locale;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.S0.PromotionResponse$c) self).title;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.S0.PromotionResponse$c) self).description;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.S0.PromotionResponse$c) self).cta;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.S0.PromotionCtaResponse) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.S0.PromotionResponse$c) self).startTimeMillis;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    i2 = i1;
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.S0.PromotionResponse$c) self).endTimeMillis;
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 24:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        o0 = ((api.S0.PromotionResponse$c) self).name;
        o1 = ((api.S0.PromotionResponse$c) self).coupon;
        o2 = ((api.S0.PromotionResponse$c) self).locale;
        o3 = ((api.S0.PromotionResponse$c) self).title;
        o4 = ((api.S0.PromotionResponse$c) self).description;
        o5 = ((api.S0.PromotionResponse$c) self).cta;
        o6 = ((api.S0.PromotionResponse$c) self).startTimeMillis;
        o7 = ((api.S0.PromotionResponse$c) self).endTimeMillis;
        o8 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o8).$init();
        o9 = "Success(name=";
        ((api.java.lang.StringBuilder) o8).append(o9);
        ((api.java.lang.StringBuilder) o8).append(o0);
        o0 = ", coupon=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append(o1);
        o0 = ", locale=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append(o2);
        o0 = ", title=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append(o3);
        o0 = ", description=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append(o4);
        o0 = ", cta=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o5);
        o0 = ", startTimeMillis=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o6);
        o0 = ", endTimeMillis=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o7);
        o0 = ")";
        ((api.java.lang.StringBuilder) o8).append(o0);
        o0 = ((api.java.lang.StringBuilder) o8).$toString();
        return o0;
    }
}
