package lowered.com.google.android.material.color.utilities;

/** TemperatureCache.java (com.google.android.material.color.utilities.TemperatureCache) */
public final class TemperatureCache {
    /** Lcom/google/android/material/color/utilities/Hct; */
    public Object input;
    /** Lcom/google/android/material/color/utilities/Hct; */
    public Object precomputedComplement;
    /** Ljava/util/List; */
    public Object precomputedHctsByHue;
    /** Ljava/util/List; */
    public Object precomputedHctsByTemp;
    /** Ljava/util/Map; */
    public Object precomputedTempsByHct;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) o0).$init();
        throw (Throwable) o0;
    }

    /** <init>(Lcom/google/android/material/color/utilities/Hct;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.google.android.material.color.utilities.TemperatureCache) self).input = arg1;
        return;
    }

    /** a(Lcom/google/android/material/color/utilities/TemperatureCache;Lcom/google/android/material/color/utilities/Hct;)Ljava/lang/Double; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.android.material.color.utilities.TemperatureCache) arg1).lambda$getHctsByTemp$0(arg2);
        return arg1;
    }

    /** getColdest()Lcom/google/android/material/color/utilities/Hct; */
    public static Object getColdest(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getHctsByTemp();
        i1 = 0;
        o1 = null;
        o0 = ((api.java.util.List) o0).get(i1);
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.color.utilities.Hct.class);
        return o0;
    }

    /** getHctsByHue()Ljava/util/List; */
    public static Object getHctsByHue(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        int i3 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).precomputedHctsByHue;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    l1 = 0L;
                case 3:
                    l3 = 4645040803167600640L;
                    i3 = bridge.Runtime.cmpg(Double.longBitsToDouble(l1), Double.longBitsToDouble(l3));
                    if (i3 > 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).input;
                    l5 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Hct) o3).getChroma());
                    o3 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).input;
                    l7 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Hct) o3).getTone());
                    l3 = l1;
                    o3 = api.com.google.android.material.color.utilities.Hct.from(Double.longBitsToDouble(l3), Double.longBitsToDouble(l5), Double.longBitsToDouble(l7));
                    ((api.java.util.List) o0).add(o3);
                    l3 = 4607182418800017408L;
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) + Double.longBitsToDouble(l3));
                    block = 3; continue;
                case 5:
                    o0 = api.java.util.Collections.unmodifiableList(o0);
                    ((api.com.google.android.material.color.utilities.TemperatureCache) self).precomputedHctsByHue = o0;
                    return o0;
            }
        }
    }

    /** getHctsByTemp()Ljava/util/List; */
    public static Object getHctsByTemp(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).precomputedHctsByTemp;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getHctsByHue();
                    ((api.java.util.ArrayList) o0).$init(o1);
                    o1 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).input;
                    ((api.java.util.List) o0).add(o1);
                    o1 = api.com.google.android.material.color.utilities.r2.$allocate();
                    ((api.com.google.android.material.color.utilities.r2) o1).$init(self);
                    o2 = api.com.google.android.material.color.utilities.s2.$allocate();
                    ((api.com.google.android.material.color.utilities.s2) o2).$init();
                    o1 = api.java.util.Comparator.comparing(o1, o2);
                    api.java.util.Collections.sort(o0, o1);
                    ((api.com.google.android.material.color.utilities.TemperatureCache) self).precomputedHctsByTemp = o0;
                    return o0;
            }
        }
    }

    /** getTempsByHct()Ljava/util/Map; */
    public static Object getTempsByHct(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).precomputedTempsByHct;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getHctsByHue();
                    ((api.java.util.ArrayList) o0).$init(o1);
                    o1 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).input;
                    ((api.java.util.List) o0).add(o1);
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.color.utilities.Hct.class);
                    l3 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.TemperatureCache.rawTemperature(o2));
                    o3 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l3));
                    ((api.java.util.Map) o1).put(o2, o3);
                    block = 3; continue;
                case 5:
                    ((api.com.google.android.material.color.utilities.TemperatureCache) self).precomputedTempsByHct = o1;
                    return o1;
            }
        }
    }

    /** getWarmest()Lcom/google/android/material/color/utilities/Hct; */
    public static Object getWarmest(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getHctsByTemp();
        o1 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getHctsByTemp();
        i1 = ((api.java.util.List) o1).size();
        i1 = i1 + -1;
        o0 = ((api.java.util.List) o0).get(i1);
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.color.utilities.Hct.class);
        return o0;
    }

    /** isBetween(DDD)Z */
    public static int isBetween(double arg1, double arg2, double arg3) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(bits2));
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 >= 0) { block = 5; continue; }
                case 1:
                    iA2 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(bits0));
                    if (iA2 > 0) { block = 4; continue; }
                case 2:
                    iA0 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits0), Double.longBitsToDouble(bits2));
                    if (iA0 > 0) { block = 4; continue; }
                case 3:
                    i1 = i2;
                case 4:
                    return i1;
                case 5:
                    iA2 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(bits0));
                    if (iA2 <= 0) { block = 7; continue; }
                case 6:
                    iA0 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits0), Double.longBitsToDouble(bits2));
                    if (iA0 > 0) { block = 8; continue; }
                case 7:
                    i1 = i2;
                case 8:
                    return i1;
            }
        }
    }

    /** lambda$getHctsByTemp$0(Lcom/google/android/material/color/utilities/Hct;)Ljava/lang/Double; */
    public static Object lambda$getHctsByTemp$0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getTempsByHct();
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
        return arg1;
    }

    /** rawTemperature(Lcom/google/android/material/color/utilities/Hct;)D */
    public static double rawTemperature(Object arg1) throws Throwable {
        int i0 = 0, i3 = 0, iA0 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        iA0 = ((api.com.google.android.material.color.utilities.Hct) arg1).toInt();
        arg1 = api.com.google.android.material.color.utilities.ColorUtils.labFromArgb(iA0);
        i0 = 2;
        l1 = Double.doubleToRawLongBits(((double[]) arg1)[i0]);
        i3 = 1;
        l4 = Double.doubleToRawLongBits(((double[]) arg1)[i3]);
        l1 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l1), Double.longBitsToDouble(l4)));
        l1 = Double.doubleToRawLongBits(api.java.lang.Math.toDegrees(Double.longBitsToDouble(l1)));
        l1 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.MathUtils.sanitizeDegreesDouble(Double.longBitsToDouble(l1)));
        l3 = Double.doubleToRawLongBits(((double[]) arg1)[i3]);
        l5 = Double.doubleToRawLongBits(((double[]) arg1)[i0]);
        l3 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l3), Double.longBitsToDouble(l5)));
        l5 = 4607497670773933343L;
        l3 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l3), Double.longBitsToDouble(l5)));
        l5 = 4581421828931458171L;
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l5));
        l5 = 4632233691727265792L;
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) - Double.longBitsToDouble(l5));
        l0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.MathUtils.sanitizeDegreesDouble(Double.longBitsToDouble(l1)));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l0)));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l0)));
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l0));
        l0 = -4620693217682128896L;
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(l3);
    }

    /** getAnalogousColors()Ljava/util/List; */
    public static Object getAnalogousColors(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 5;
        i1 = 12;
        o0 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getAnalogousColors(i0, i1);
        return o0;
    }

    /** getAnalogousColors(II)Ljava/util/List; */
    public static Object getAnalogousColors$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0, i14 = 0, i15 = 0;
        long l3 = 0L, l4 = 0L, l5 = 0L, l8 = 0L, l12 = 0L, l14 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = arg1;
                    i2 = arg2;
                    o3 = ((api.com.google.android.material.color.utilities.TemperatureCache) o0).input;
                    l3 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Hct) o3).getHue());
                    l3 = api.java.lang.Math.round(Double.longBitsToDouble(l3));
                    i3 = (int) l3;
                    o4 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getHctsByHue();
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.com.google.android.material.color.utilities.Hct.class);
                    l5 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.TemperatureCache) o0).getRelativeTemperature(o4));
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    ((api.java.util.List) o7).add(o4);
                    l8 = 0L;
                    i10 = 0;
                    o10 = null;
                    l12 = l8;
                    i11 = i10;
                case 1:
                    i14 = 360;
                    if (i11 >= i14) { block = 3; continue; }
                case 2:
                    i14 = i3 + i11;
                    i14 = api.com.google.android.material.color.utilities.MathUtils.sanitizeDegreesInt(i14);
                    o15 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getHctsByHue();
                    o14 = ((api.java.util.List) o15).get(i14);
                    o14 = bridge.Runtime.cast(o14, api.com.google.android.material.color.utilities.Hct.class);
                    l14 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.TemperatureCache) o0).getRelativeTemperature(o14));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) - Double.longBitsToDouble(l5));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l5)));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) + Double.longBitsToDouble(l5));
                    i11 = i11 + 1;
                    l5 = l14;
                    block = 1; continue;
                case 3:
                    l5 = Double.doubleToRawLongBits((double) i2);
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) / Double.longBitsToDouble(l5));
                    l4 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.TemperatureCache) o0).getRelativeTemperature(o4));
                    i11 = 1;
                case 4:
                    i15 = ((api.java.util.List) o7).size();
                    if (i15 >= i2) { block = 19; continue; }
                case 5:
                    i15 = i3 + i11;
                    i15 = api.com.google.android.material.color.utilities.MathUtils.sanitizeDegreesInt(i15);
                    o6 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getHctsByHue();
                    o6 = ((api.java.util.List) o6).get(i15);
                    o6 = bridge.Runtime.cast(o6, api.com.google.android.material.color.utilities.Hct.class);
                    l16 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.TemperatureCache) o0).getRelativeTemperature(o6));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) - Double.longBitsToDouble(l4));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l4)));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) + Double.longBitsToDouble(l4));
                    i4 = ((api.java.util.List) o7).size();
                    l4 = Double.doubleToRawLongBits((double) i4);
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l12));
                    i4 = bridge.Runtime.cmpl(Double.longBitsToDouble(l8), Double.longBitsToDouble(l4));
                    if (i4 < 0) { block = 7; continue; }
                case 6:
                    i4 = 1;
                    block = 8; continue;
                case 7:
                    i4 = i10;
                case 8:
                    i5 = 1;
                case 9:
                    if (i4 == 0) { block = 15; continue; }
                case 10:
                    i4 = ((api.java.util.List) o7).size();
                    if (i4 >= i2) { block = 15; continue; }
                case 11:
                    ((api.java.util.List) o7).add(o6);
                    i4 = ((api.java.util.List) o7).size();
                    i4 = i4 + i5;
                    l14 = Double.doubleToRawLongBits((double) i4);
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) * Double.longBitsToDouble(l12));
                    i4 = bridge.Runtime.cmpl(Double.longBitsToDouble(l8), Double.longBitsToDouble(l14));
                    if (i4 < 0) { block = 13; continue; }
                case 12:
                    i4 = 1;
                    block = 14; continue;
                case 13:
                    i4 = i10;
                case 14:
                    i5 = i5 + 1;
                    i14 = 360;
                    block = 9; continue;
                case 15:
                    i11 = i11 + 1;
                    i4 = 360;
                    if (i11 <= i4) { block = 18; continue; }
                case 16:
                    i3 = ((api.java.util.List) o7).size();
                    if (i3 >= i2) { block = 19; continue; }
                case 17:
                    ((api.java.util.List) o7).add(o6);
                    block = 16; continue;
                case 18:
                    i14 = i4;
                    l4 = l16;
                    block = 4; continue;
                case 19:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = ((api.com.google.android.material.color.utilities.TemperatureCache) o0).input;
                    ((api.java.util.List) o2).add(o3);
                    l3 = Double.doubleToRawLongBits((double) i1);
                    l5 = 4607182418800017408L;
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) - Double.longBitsToDouble(l5));
                    l5 = 4611686018427387904L;
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(l5));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l3)));
                    i3 = (int) Double.longBitsToDouble(l3);
                    i4 = 1;
                case 20:
                    i5 = i3 + 1;
                    if (i4 >= i5) { block = 27; continue; }
                case 21:
                    i5 = 0 - i4;
                case 22:
                    if (i5 >= 0) { block = 24; continue; }
                case 23:
                    i6 = ((api.java.util.List) o7).size();
                    i5 = i5 + i6;
                    block = 22; continue;
                case 24:
                    i6 = ((api.java.util.List) o7).size();
                    if (i5 < i6) { block = 26; continue; }
                case 25:
                    i6 = ((api.java.util.List) o7).size();
                    i5 = i5 % i6;
                case 26:
                    o5 = ((api.java.util.List) o7).get(i5);
                    o5 = bridge.Runtime.cast(o5, api.com.google.android.material.color.utilities.Hct.class);
                    ((api.java.util.List) o2).add(i10, o5);
                    i4 = i4 + 1;
                    block = 20; continue;
                case 27:
                    i1 = i1 - i3;
                    i6 = 1;
                case 28:
                    if (i6 >= i1) { block = 35; continue; }
                case 29:
                    i3 = i6;
                case 30:
                    if (i3 >= 0) { block = 32; continue; }
                case 31:
                    i4 = ((api.java.util.List) o7).size();
                    i3 = i3 + i4;
                    block = 30; continue;
                case 32:
                    i4 = ((api.java.util.List) o7).size();
                    if (i3 < i4) { block = 34; continue; }
                case 33:
                    i4 = ((api.java.util.List) o7).size();
                    i3 = i3 % i4;
                case 34:
                    o3 = ((api.java.util.List) o7).get(i3);
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.color.utilities.Hct.class);
                    ((api.java.util.List) o2).add(o3);
                    i6 = i6 + 1;
                    block = 28; continue;
                case 35:
                    return o2;
            }
        }
    }

    /** getComplement()Lcom/google/android/material/color/utilities/Hct; */
    public static Object getComplement(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.com.google.android.material.color.utilities.TemperatureCache) o0).precomputedComplement;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o1 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getColdest();
                    l8 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Hct) o1).getHue());
                    o1 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getTempsByHct();
                    o2 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getColdest();
                    o1 = ((api.java.util.Map) o1).get(o2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Double.class);
                    l10 = Double.doubleToRawLongBits(((api.java.lang.Double) o1).doubleValue());
                    o1 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getWarmest();
                    l12 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Hct) o1).getHue());
                    o1 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getTempsByHct();
                    o2 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getWarmest();
                    o1 = ((api.java.util.Map) o1).get(o2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Double.class);
                    l1 = Double.doubleToRawLongBits(((api.java.lang.Double) o1).doubleValue());
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) - Double.longBitsToDouble(l10));
                    o1 = ((api.com.google.android.material.color.utilities.TemperatureCache) o0).input;
                    l2 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Hct) o1).getHue());
                    l4 = l8;
                    l6 = l12;
                    i1 = api.com.google.android.material.color.utilities.TemperatureCache.isBetween(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    l16 = l12;
                    block = 5; continue;
                case 4:
                    l16 = l8;
                case 5:
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    l8 = l12;
                case 8:
                    o1 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getHctsByHue();
                    o2 = ((api.com.google.android.material.color.utilities.TemperatureCache) o0).input;
                    l2 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Hct) o2).getHue());
                    l2 = api.java.lang.Math.round(Double.longBitsToDouble(l2));
                    i2 = (int) l2;
                    o1 = ((api.java.util.List) o1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.color.utilities.Hct.class);
                    o2 = ((api.com.google.android.material.color.utilities.TemperatureCache) o0).input;
                    l2 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.TemperatureCache) o0).getRelativeTemperature(o2));
                    l12 = 4607182418800017408L;
                    l18 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) - Double.longBitsToDouble(l2));
                    l2 = 4652007308841189376L;
                    l4 = 0L;
                    l20 = l2;
                    l22 = l4;
                case 9:
                    l2 = 4645040803167600640L;
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(l22), Double.longBitsToDouble(l2));
                    if (i2 > 0) { block = 15; continue; }
                case 10:
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l22));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) + Double.longBitsToDouble(l2));
                    l24 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.MathUtils.sanitizeDegreesDouble(Double.longBitsToDouble(l2)));
                    l2 = l24;
                    l4 = l16;
                    l6 = l8;
                    i2 = api.com.google.android.material.color.utilities.TemperatureCache.isBetween(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    block = 14; continue;
                case 12:
                    o2 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getHctsByHue();
                    l3 = api.java.lang.Math.round(Double.longBitsToDouble(l24));
                    i3 = (int) l3;
                    o2 = ((api.java.util.List) o2).get(i3);
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.color.utilities.Hct.class);
                    o3 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getTempsByHct();
                    o3 = ((api.java.util.Map) o3).get(o2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Double.class);
                    l3 = Double.doubleToRawLongBits(((api.java.lang.Double) o3).doubleValue());
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) - Double.longBitsToDouble(l10));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(l14));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l18) - Double.longBitsToDouble(l3));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l3)));
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(l3), Double.longBitsToDouble(l20));
                    if (i5 >= 0) { block = 14; continue; }
                case 13:
                    o1 = o2;
                    l20 = l3;
                case 14:
                    l22 = Double.doubleToRawLongBits(Double.longBitsToDouble(l22) + Double.longBitsToDouble(l12));
                    block = 9; continue;
                case 15:
                    ((api.com.google.android.material.color.utilities.TemperatureCache) o0).precomputedComplement = o1;
                    return o1;
            }
        }
    }

    /** getRelativeTemperature(Lcom/google/android/material/color/utilities/Hct;)D */
    public static double getRelativeTemperature(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int iA1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getTempsByHct();
                    o1 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getWarmest();
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Double.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Double) o0).doubleValue());
                    o2 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getTempsByHct();
                    o3 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getColdest();
                    o2 = ((api.java.util.Map) o2).get(o3);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Double.class);
                    l2 = Double.doubleToRawLongBits(((api.java.lang.Double) o2).doubleValue());
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l2));
                    o2 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getTempsByHct();
                    arg1 = ((api.java.util.Map) o2).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
                    l2 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
                    arg1 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getTempsByHct();
                    o4 = ((api.com.google.android.material.color.utilities.TemperatureCache) self).getColdest();
                    arg1 = ((api.java.util.Map) arg1).get(o4);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
                    l4 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l4));
                    l4 = 0L;
                    iA1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l4));
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    l0 = 4602678819172646912L;
                    return Double.longBitsToDouble(l0);
                case 2:
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l0));
                    return Double.longBitsToDouble(l2);
            }
        }
    }
}
