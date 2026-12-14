package lowered.com.google.android.material.color.utilities;

/** com.google.android.material.color.utilities.QuantizerCelebi */
public final class QuantizerCelebi {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** quantize([II)Ljava/util/Map; */
    public static Object quantize(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.color.utilities.QuantizerWu.$allocate();
                    ((api.com.google.android.material.color.utilities.QuantizerWu) o0).$init();
                    o0 = ((api.com.google.android.material.color.utilities.QuantizerWu) o0).quantize(arg1, arg2);
                    o0 = ((api.com.google.android.material.color.utilities.QuantizerResult) o0).colorToCount;
                    o0 = ((api.java.util.Map) o0).keySet();
                    i1 = ((api.java.util.Set) o0).size();
                    o1 = new int[i1];
                    o0 = ((api.java.util.Set) o0).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i4 = i2 + 1;
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    ((int[]) o1)[i2] = i3;
                    i2 = i4;
                    block = 1; continue;
                case 3:
                    arg1 = api.com.google.android.material.color.utilities.QuantizerWsmeans.quantize(arg1, o1, arg2);
                    return arg1;
            }
        }
    }
}
