package lowered.com.google.android.material.color.utilities;

/** QuantizerMap.java (com.google.android.material.color.utilities.QuantizerMap) */
public final class QuantizerMap {
    /** Ljava/util/Map; */
    public Object colorToCount;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getColorToCount()Ljava/util/Map; */
    public static Object getColorToCount(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.color.utilities.QuantizerMap) self).colorToCount;
        return o0;
    }

    /** quantize([II)Lcom/google/android/material/color/utilities/QuantizerResult; */
    public static Object quantize(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) oA2).$init();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    i2 = ((int[]) arg1)[i1];
                    o3 = api.java.lang.Integer.valueOf(i2);
                    o3 = ((api.java.util.Map) oA2).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i4 = 1;
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    i4 = i4 + i3;
                case 5:
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.Map) oA2).put(o2, o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    ((api.com.google.android.material.color.utilities.QuantizerMap) self).colorToCount = oA2;
                    arg1 = api.com.google.android.material.color.utilities.QuantizerResult.$allocate();
                    ((api.com.google.android.material.color.utilities.QuantizerResult) arg1).$init(oA2);
                    return arg1;
            }
        }
    }
}
