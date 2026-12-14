package lowered.com.google.android.material.shape;

/** com.google.android.material.shape.ShapePath$1 */
public final class ShapePath$1 {
    /** Lcom/google/android/material/shape/ShapePath; */
    public Object this$0;
    /** Ljava/util/List; */
    public Object val$operations;
    /** Landroid/graphics/Matrix; */
    public Object val$transformCopy;

    /** <init>(Lcom/google/android/material/shape/ShapePath;Ljava/util/List;Landroid/graphics/Matrix;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.google.android.material.shape.ShapePath$1) self).this$0 = arg1;
        ((api.com.google.android.material.shape.ShapePath$1) self).val$operations = arg2;
        ((api.com.google.android.material.shape.ShapePath$1) self).val$transformCopy = arg3;
        ((api.com.google.android.material.shape.ShapePath$ShadowCompatOperation) self).$init();
        return;
    }

    /** draw(Landroid/graphics/Matrix;Lcom/google/android/material/shadow/ShadowRenderer;ILandroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.shape.ShapePath$1) self).val$operations;
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.shape.ShapePath$ShadowCompatOperation.class);
                    o1 = ((api.com.google.android.material.shape.ShapePath$1) self).val$transformCopy;
                    ((api.com.google.android.material.shape.ShapePath$ShadowCompatOperation) o0).draw(o1, arg2, arg3, arg4);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
