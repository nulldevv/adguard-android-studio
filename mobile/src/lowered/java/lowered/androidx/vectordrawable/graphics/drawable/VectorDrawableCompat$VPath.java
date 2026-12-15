package lowered.androidx.vectordrawable.graphics.drawable;

/** VectorDrawableCompat.java (androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) */
public final class VectorDrawableCompat$VPath {
    public static int FILL_TYPE_WINDING;
    public int mChangingConfigurations;
    public int mFillRule;
    /** [Landroidx/core/graphics/PathParser$PathDataNode; */
    public Object[] mNodes;
    public String mPathName;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject) self).$init(o0);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mNodes = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mFillRule = i0;
        return;
    }

    /** <init>(Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat$VPath;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject) self).$init(o0);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mNodes = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mFillRule = i0;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) arg1).mPathName;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mPathName = o0;
        i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) arg1).mChangingConfigurations;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mChangingConfigurations = i0;
        arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) arg1).mNodes;
        arg1 = api.androidx.core.graphics.PathParser.deepCopyNodes(arg1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mNodes = arg1;
        return;
    }

    /** applyTheme(Landroid/content/res/Resources$Theme;)V */
    public static void applyTheme(Object self, Object arg1) throws Throwable {
        return;
    }

    /** canApplyTheme()Z */
    public static int canApplyTheme(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getPathData()[Landroidx/core/graphics/PathParser$PathDataNode; */
    public static Object getPathData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mNodes;
        return o0;
    }

    /** getPathName()Ljava/lang/String; */
    public static Object getPathName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mPathName;
        return o0;
    }

    /** isClipPath()Z */
    public static int isClipPath(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** nodesToString([Landroidx/core/graphics/PathParser$PathDataNode;)Ljava/lang/String; */
    public static Object nodesToString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = " ";
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 >= i3) { block = 6; continue; }
                case 2:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((Object[]) arg1)[i2];
                    i0 = ((api.androidx.core.graphics.PathParser$PathDataNode) o0).mType;
                    ((api.java.lang.StringBuilder) o3).append$3(i0);
                    o0 = ":";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = ((Object[]) arg1)[i2];
                    o3 = ((api.androidx.core.graphics.PathParser$PathDataNode) o3).mParams;
                    i4 = i1;
                case 3:
                    i5 = java.lang.reflect.Array.getLength(o3);
                    if (i4 >= i5) { block = 5; continue; }
                case 4:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    i0 = Float.floatToRawIntBits(((float[]) o3)[i4]);
                    ((api.java.lang.StringBuilder) o5).append(Float.intBitsToFloat(i0));
                    o0 = ",";
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    i4 = i4 + 1;
                    block = 3; continue;
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** printVPath(I)V */
    public static void printVPath(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "";
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= arg1) { block = 3; continue; }
                case 2:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = "    ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    o0 = "current path is :";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mPathName;
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    o0 = " pathData is ";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mNodes;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).nodesToString(o0);
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    o0 = "VectorDrawableCompat";
                    api.android.util.Log.v(o0, oA1);
                    return;
            }
        }
    }

    /** setPathData([Landroidx/core/graphics/PathParser$PathDataNode;)V */
    public static void setPathData(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mNodes;
                    i0 = api.androidx.core.graphics.PathParser.canMorph(o0, arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.graphics.PathParser.deepCopyNodes(arg1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mNodes = arg1;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mNodes;
                    api.androidx.core.graphics.PathParser.updateNodes(o0, arg1);
                case 3:
                    return;
            }
        }
    }

    /** toPath(Landroid/graphics/Path;)V */
    public static void toPath(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.Path) arg1).reset();
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mNodes;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.PathParser$PathDataNode.nodesToPath(o0, arg1);
                case 2:
                    return;
            }
        }
    }
}
