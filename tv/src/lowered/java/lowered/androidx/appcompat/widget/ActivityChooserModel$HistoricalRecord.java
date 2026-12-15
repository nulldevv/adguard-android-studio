package lowered.androidx.appcompat.widget;

/** ActivityChooserModel.java (androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) */
public final class ActivityChooserModel$HistoricalRecord {
    /** Landroid/content/ComponentName; */
    public Object activity;
    public long time;
    public float weight;

    /** <init>(Landroid/content/ComponentName;JF)V */
    public static void initialize(Object self, Object arg1, long arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) self).activity = arg1;
        ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) self).time = arg2;
        ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) self).weight = Float.intBitsToFloat(bits3);
        return;
    }

    /** <init>(Ljava/lang/String;JF)V */
    public static void initialize$2(Object self, Object arg1, long arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        arg1 = api.android.content.ComponentName.unflattenFromString(arg1);
        ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) self).$init$2(arg1, arg2, Float.intBitsToFloat(bits3));
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord.class;
                    if (o3 == o2) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord.class);
                    o2 = ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) self).activity;
                    if (o2 != null) { block = 9; continue; }
                case 7:
                    o2 = ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) arg1).activity;
                    if (o2 == null) { block = 11; continue; }
                case 8:
                    return i1;
                case 9:
                    o3 = ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) arg1).activity;
                    i2 = ((api.android.content.ComponentName) o2).$equals(o3);
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    l2 = ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) self).time;
                    l4 = ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) arg1).time;
                    i2 = Long.compare(l2, l4);
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    return i1;
                case 13:
                    i2 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) self).weight);
                    i2 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i2));
                    iA1 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) arg1).weight);
                    iA1 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(iA1));
                    if (i2 == iA1) { block = 15; continue; }
                case 14:
                    return i1;
                case 15:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) self).activity;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.android.content.ComponentName) o0).$hashCode();
                case 3:
                    i1 = 31;
                    i0 = i0 + i1;
                    i0 = i0 * i1;
                    l2 = ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) self).time;
                    i4 = 32;
                    l4 = l2 >>> i4;
                    l2 = l2 ^ l4;
                    i2 = (int) l2;
                    i0 = i0 + i2;
                    i0 = i0 * i1;
                    i1 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) self).weight);
                    i1 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i1));
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        long l1 = 0L, l2 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "[";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "; activity:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) self).activity;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "; time:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) self).time;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = "; weight:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = api.java.math.BigDecimal.$allocate();
        i2 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) self).weight);
        l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
        ((api.java.math.BigDecimal) o1).$init(Double.longBitsToDouble(l2));
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
