package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ActivityChooserModel$DefaultSorter */
public final class ActivityChooserModel$DefaultSorter {
    public static final float WEIGHT_DECAY_COEFFICIENT = 0x1.e666660000000p-1f;
    /** Ljava/util/Map; */
    public Object mPackageNameToActivityMap;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.appcompat.widget.ActivityChooserModel$DefaultSorter) self).mPackageNameToActivityMap = o0;
        return;
    }

    /** sort(Landroid/content/Intent;Ljava/util/List;Ljava/util/List;)V */
    public static void sort(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.appcompat.widget.ActivityChooserModel$DefaultSorter) self).mPackageNameToActivityMap;
                    ((api.java.util.Map) arg1).clear();
                    i0 = ((api.java.util.List) arg2).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.List) arg2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo.class);
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) o2).weight = Float.intBitsToFloat(i3);
                    o3 = api.android.content.ComponentName.$allocate();
                    o4 = ((api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) o2).resolveInfo;
                    o4 = ((api.android.content.pm.ResolveInfo) o4).activityInfo;
                    o5 = ((api.android.content.pm.ActivityInfo) o4).packageName;
                    o4 = ((api.android.content.pm.ActivityInfo) o4).name;
                    ((api.android.content.ComponentName) o3).$init$3(o5, o4);
                    ((api.java.util.Map) arg1).put(o3, o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    i0 = ((api.java.util.List) arg3).size();
                    i0 = i0 + -1;
                    i1 = 0x3f800000;
                case 4:
                    if (i0 < 0) { block = 8; continue; }
                case 5:
                    o2 = ((api.java.util.List) arg3).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord.class);
                    o3 = ((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) o2).activity;
                    o3 = ((api.java.util.Map) arg1).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo.class);
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    i4 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) o3).weight);
                    i2 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) o2).weight);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2));
                    ((api.androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) o3).weight = Float.intBitsToFloat(i4);
                    i2 = 0x3f733333;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                case 7:
                    i0 = i0 + -1;
                    block = 4; continue;
                case 8:
                    api.java.util.Collections.sort(arg2);
                    return;
            }
        }
    }
}
