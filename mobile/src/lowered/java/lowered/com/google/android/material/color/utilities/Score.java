package lowered.com.google.android.material.color.utilities;

/** Score.java (com.google.android.material.color.utilities.Score) */
public final class Score {
    public static final double CUTOFF_CHROMA = 0x1.e000000000000p+3d;
    public static final double CUTOFF_EXCITED_PROPORTION = 0x1.47ae147ae147bp-7d;
    public static final double CUTOFF_TONE = 0x1.4000000000000p+3d;
    public static final double TARGET_CHROMA = 0x1.8000000000000p+5d;
    public static final double WEIGHT_CHROMA_ABOVE = 0x1.3333333333333p-2d;
    public static final double WEIGHT_CHROMA_BELOW = 0x1.999999999999ap-4d;
    public static final double WEIGHT_PROPORTION = 0x1.6666666666666p-1d;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** filter(Ljava/util/Map;Ljava/util/Map;)Ljava/util/List; */
    public static Object filter(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i3 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o2).intValue();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.color.utilities.Cam16.class);
                    o4 = ((api.java.util.Map) arg1).get(o2);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Double.class);
                    l4 = Double.doubleToRawLongBits(((api.java.lang.Double) o4).doubleValue());
                    l6 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) o1).getChroma());
                    l8 = 4624633867356078080L;
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l6), Double.longBitsToDouble(l8));
                    if (i1 < 0) { block = 1; continue; }
                case 3:
                    l6 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.lstarFromArgb(i3));
                    l8 = 4621819117588971520L;
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l6), Double.longBitsToDouble(l8));
                    if (i1 < 0) { block = 1; continue; }
                case 4:
                    l6 = 4576918229304087675L;
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (i1 < 0) { block = 1; continue; }
                case 5:
                    ((api.java.util.List) o0).add(o2);
                    block = 1; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** score(Ljava/util/Map;)Ljava/util/List; */
    public static Object score(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, iA0 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map) arg1).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    l1 = 0L;
                    l3 = l1;
                case 1:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 3; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    l5 = Double.doubleToRawLongBits((double) i5);
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l5));
                    block = 1; continue;
                case 3:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    i5 = 361;
                    o5 = new double[i5];
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 4:
                    i6 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i6 == 0) { block = 6; continue; }
                case 5:
                    o6 = ((api.java.util.Iterator) arg1).next();
                    o6 = bridge.Runtime.cast(o6, api.java.util.Map$Entry.class);
                    o7 = ((api.java.util.Map$Entry) o6).getKey();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Integer.class);
                    i8 = ((api.java.lang.Integer) o7).intValue();
                    o6 = ((api.java.util.Map$Entry) o6).getValue();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Integer.class);
                    i6 = ((api.java.lang.Integer) o6).intValue();
                    l9 = Double.doubleToRawLongBits((double) i6);
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l3));
                    o6 = api.com.google.android.material.color.utilities.Cam16.fromInt(i8);
                    ((api.java.util.Map) o0).put(o7, o6);
                    l6 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) o6).getHue());
                    l6 = api.java.lang.Math.round(Double.longBitsToDouble(l6));
                    i6 = (int) l6;
                    l7 = Double.doubleToRawLongBits(((double[]) o5)[i6]);
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) + Double.longBitsToDouble(l9));
                    ((double[]) o5)[i6] = Double.longBitsToDouble(l7);
                    block = 4; continue;
                case 6:
                    arg1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) arg1).$init();
                    o3 = ((api.java.util.Map) o0).entrySet();
                    o3 = ((api.java.util.Set) o3).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o4).getKey();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Integer.class);
                    ((api.java.lang.Integer) o6).intValue();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    o4 = bridge.Runtime.cast(o4, api.com.google.android.material.color.utilities.Cam16.class);
                    l7 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) o4).getHue());
                    l7 = api.java.lang.Math.round(Double.longBitsToDouble(l7));
                    i4 = (int) l7;
                    i7 = i4 + -15;
                    l8 = l1;
                case 9:
                    i10 = i4 + 15;
                    if (i7 >= i10) { block = 11; continue; }
                case 10:
                    i10 = api.com.google.android.material.color.utilities.MathUtils.sanitizeDegreesInt(i7);
                    l10 = Double.doubleToRawLongBits(((double[]) o5)[i10]);
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) + Double.longBitsToDouble(l10));
                    i7 = i7 + 1;
                    block = 9; continue;
                case 11:
                    o4 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l8));
                    ((api.java.util.Map) arg1).put(o6, o4);
                    block = 7; continue;
                case 12:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    o2 = ((api.java.util.Map) o0).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 13:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 18; continue; }
                case 14:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    ((api.java.lang.Integer) o4).intValue();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.color.utilities.Cam16.class);
                    o5 = ((api.java.util.Map) arg1).get(o4);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Double.class);
                    l5 = Double.doubleToRawLongBits(((api.java.lang.Double) o5).doubleValue());
                    l7 = 4636737291354636288L;
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l7));
                    l7 = 4604480259023595110L;
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l7));
                    l7 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) o3).getChroma());
                    l9 = 4631952216750555136L;
                    i7 = bridge.Runtime.cmpg(Double.longBitsToDouble(l7), Double.longBitsToDouble(l9));
                    if (i7 >= 0) { block = 16; continue; }
                case 15:
                    l7 = 4591870180066957722L;
                    block = 17; continue;
                case 16:
                    l7 = 4599075939470750515L;
                case 17:
                    l11 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) o3).getChroma());
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) - Double.longBitsToDouble(l9));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l7));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) + Double.longBitsToDouble(l11));
                    o3 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l5));
                    ((api.java.util.Map) o1).put(o4, o3);
                    block = 13; continue;
                case 18:
                    arg1 = api.com.google.android.material.color.utilities.Score.filter(arg1, o0);
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 19:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 21; continue; }
                case 20:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    ((api.java.lang.Integer) o3).intValue();
                    o4 = ((api.java.util.Map) o1).get(o3);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Double.class);
                    ((api.java.util.Map) o2).put(o3, o4);
                    block = 19; continue;
                case 21:
                    arg1 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.java.util.Map) o2).entrySet();
                    ((api.java.util.ArrayList) arg1).$init(o1);
                    o1 = api.com.google.android.material.color.utilities.Score$ScoredComparator.$allocate();
                    ((api.com.google.android.material.color.utilities.Score$ScoredComparator) o1).$init();
                    api.java.util.Collections.sort(arg1, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 22:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 28; continue; }
                case 23:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    ((api.java.lang.Integer) o3).intValue();
                    o3 = ((api.java.util.Map) o0).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.color.utilities.Cam16.class);
                    o4 = ((api.java.util.List) o1).iterator();
                case 24:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 27; continue; }
                case 25:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    o5 = ((api.java.util.Map) o0).get(o5);
                    o5 = bridge.Runtime.cast(o5, api.com.google.android.material.color.utilities.Cam16.class);
                    l6 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) o3).getHue());
                    l8 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) o5).getHue());
                    l5 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.MathUtils.differenceDegrees(Double.longBitsToDouble(l6), Double.longBitsToDouble(l8)));
                    l7 = 4624633867356078080L;
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(l5), Double.longBitsToDouble(l7));
                    if (i5 >= 0) { block = 24; continue; }
                case 26:
                    block = 22; continue;
                case 27:
                    o2 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    ((api.java.util.List) o1).add(o2);
                    block = 22; continue;
                case 28:
                    iA0 = ((api.java.util.List) o1).isEmpty();
                    if (iA0 == 0) { block = 30; continue; }
                case 29:
                    iA0 = -12417548;
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    ((api.java.util.List) o1).add(arg1);
                case 30:
                    return o1;
            }
        }
    }
}
