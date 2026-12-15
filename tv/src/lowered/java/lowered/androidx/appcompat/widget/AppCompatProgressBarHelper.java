package lowered.androidx.appcompat.widget;

/** AppCompatProgressBarHelper.java (androidx.appcompat.widget.AppCompatProgressBarHelper) */
public final class AppCompatProgressBarHelper {
    /** [I */
    public static int[] TINT_ATTRS;
    /** Landroid/graphics/Bitmap; */
    public Object mSampleTile;
    /** Landroid/widget/ProgressBar; */
    public Object mView;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0x101013b;
        i1 = 0x101013c;
        o0 = new int[] {i0, i1};
        api.androidx.appcompat.widget.AppCompatProgressBarHelper.TINT_ATTRS = o0;
        return;
    }

    /** <init>(Landroid/widget/ProgressBar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) self).mView = arg1;
        return;
    }

    /** getDrawableShape()Landroid/graphics/drawable/shapes/Shape; */
    public static Object getDrawableShape(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        i0 = 8;
        o0 = new float[i0];
        ((float[]) o0)[0] = Float.intBitsToFloat(1084227584);
        ((float[]) o0)[1] = Float.intBitsToFloat(1084227584);
        ((float[]) o0)[2] = Float.intBitsToFloat(1084227584);
        ((float[]) o0)[3] = Float.intBitsToFloat(1084227584);
        ((float[]) o0)[4] = Float.intBitsToFloat(1084227584);
        ((float[]) o0)[5] = Float.intBitsToFloat(1084227584);
        ((float[]) o0)[6] = Float.intBitsToFloat(1084227584);
        ((float[]) o0)[7] = Float.intBitsToFloat(1084227584);
        o1 = api.android.graphics.drawable.shapes.RoundRectShape.$allocate();
        i2 = 0;
        o2 = null;
        ((api.android.graphics.drawable.shapes.RoundRectShape) o1).$init(o0, o2, o2);
        return o1;
    }

    /** tileifyIndeterminate(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable; */
    public static Object tileifyIndeterminate(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.graphics.drawable.AnimationDrawable ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.AnimationDrawable.class);
                    i0 = ((api.android.graphics.drawable.AnimationDrawable) arg1).getNumberOfFrames();
                    o1 = api.android.graphics.drawable.AnimationDrawable.$allocate();
                    ((api.android.graphics.drawable.AnimationDrawable) o1).$init();
                    i2 = ((api.android.graphics.drawable.AnimationDrawable) arg1).isOneShot();
                    ((api.android.graphics.drawable.AnimationDrawable) o1).setOneShot(i2);
                    i2 = 0;
                    o2 = null;
                case 2:
                    i3 = 10000;
                    if (i2 >= i0) { block = 4; continue; }
                case 3:
                    o4 = ((api.android.graphics.drawable.AnimationDrawable) arg1).getFrame(i2);
                    i5 = 1;
                    o4 = ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) self).tileify(o4, i5);
                    ((api.android.graphics.drawable.Drawable) o4).setLevel(i3);
                    i3 = ((api.android.graphics.drawable.AnimationDrawable) arg1).getDuration(i2);
                    ((api.android.graphics.drawable.AnimationDrawable) o1).addFrame(o4, i3);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    ((api.android.graphics.drawable.Drawable) o1).setLevel(i3);
                    arg1 = o1;
                case 5:
                    return arg1;
            }
        }
    }

    /** getSampleTile()Landroid/graphics/Bitmap; */
    public static Object getSampleTile(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) self).mSampleTile;
        return o0;
    }

    /** loadFromAttributes(Landroid/util/AttributeSet;I)V */
    public static void loadFromAttributes(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) self).mView;
                    o0 = ((api.android.view.View) o0).getContext();
                    o1 = api.androidx.appcompat.widget.AppCompatProgressBarHelper.TINT_ATTRS;
                    i2 = 0;
                    o2 = null;
                    arg1 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(o0, arg1, o1, arg2, i2);
                    oA2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDrawableIfKnown(i2);
                    if (oA2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) self).mView;
                    oA2 = ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) self).tileifyIndeterminate(oA2);
                    ((api.android.widget.ProgressBar) o0).setIndeterminateDrawable(oA2);
                case 2:
                    arg2 = 1;
                    oA2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDrawableIfKnown(arg2);
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) self).mView;
                    oA2 = ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) self).tileify(oA2, i2);
                    ((api.android.widget.ProgressBar) o0).setProgressDrawable(oA2);
                case 4:
                    ((api.androidx.appcompat.widget.TintTypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** tileify(Landroid/graphics/drawable/Drawable;Z)Landroid/graphics/drawable/Drawable; */
    public static Object tileify(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.graphics.drawable.WrappedDrawable ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.graphics.drawable.WrappedDrawable.class);
                    o1 = ((api.androidx.core.graphics.drawable.WrappedDrawable) o0).getWrappedDrawable();
                    if (o1 == null) { block = 22; continue; }
                case 2:
                    oA2 = ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) self).tileify(o1, arg2);
                    ((api.androidx.core.graphics.drawable.WrappedDrawable) o0).setWrappedDrawable(oA2);
                    block = 22; continue;
                case 3:
                    i0 = (arg1 instanceof api.android.graphics.drawable.LayerDrawable ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 16; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.LayerDrawable.class);
                    arg2 = ((api.android.graphics.drawable.LayerDrawable) arg1).getNumberOfLayers();
                    o0 = new api.android.graphics.drawable.Drawable[arg2];
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 5:
                    if (i3 >= arg2) { block = 12; continue; }
                case 6:
                    i4 = ((api.android.graphics.drawable.LayerDrawable) arg1).getId(i3);
                    o5 = ((api.android.graphics.drawable.LayerDrawable) arg1).getDrawable(i3);
                    i6 = 0x102000d;
                    if (i4 == i6) { block = 10; continue; }
                case 7:
                    i6 = 0x102000f;
                    if (i4 != i6) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i4 = i2;
                    block = 11; continue;
                case 10:
                    i4 = i1;
                case 11:
                    o4 = ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) self).tileify(o5, i4);
                    ((Object[]) o0)[i3] = o4;
                    i3 = i3 + 1;
                    block = 5; continue;
                case 12:
                    o1 = api.android.graphics.drawable.LayerDrawable.$allocate();
                    ((api.android.graphics.drawable.LayerDrawable) o1).$init(o0);
                case 13:
                    if (i2 >= arg2) { block = 15; continue; }
                case 14:
                    i0 = ((api.android.graphics.drawable.LayerDrawable) arg1).getId(i2);
                    ((api.android.graphics.drawable.LayerDrawable) o1).setId(i2, i0);
                    api.androidx.appcompat.widget.AppCompatProgressBarHelper$Api23Impl.transferLayerProperties(arg1, o1, i2);
                    i2 = i2 + 1;
                    block = 13; continue;
                case 15:
                    return o1;
                case 16:
                    i0 = (arg1 instanceof api.android.graphics.drawable.BitmapDrawable ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 17:
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.BitmapDrawable.class);
                    o0 = ((api.android.graphics.drawable.BitmapDrawable) arg1).getBitmap();
                    o2 = ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) self).mSampleTile;
                    if (o2 != null) { block = 19; continue; }
                case 18:
                    ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) self).mSampleTile = o0;
                case 19:
                    o2 = api.android.graphics.drawable.ShapeDrawable.$allocate();
                    o3 = ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) self).getDrawableShape();
                    ((api.android.graphics.drawable.ShapeDrawable) o2).$init(o3);
                    o3 = api.android.graphics.BitmapShader.$allocate();
                    o4 = api.android.graphics.Shader$TileMode.REPEAT;
                    o5 = api.android.graphics.Shader$TileMode.CLAMP;
                    ((api.android.graphics.BitmapShader) o3).$init(o0, o4, o5);
                    o0 = ((api.android.graphics.drawable.ShapeDrawable) o2).getPaint();
                    ((api.android.graphics.Paint) o0).setShader(o3);
                    o0 = ((api.android.graphics.drawable.ShapeDrawable) o2).getPaint();
                    arg1 = ((api.android.graphics.drawable.BitmapDrawable) arg1).getPaint();
                    arg1 = ((api.android.graphics.Paint) arg1).getColorFilter();
                    ((api.android.graphics.Paint) o0).setColorFilter(arg1);
                    if (arg2 == 0) { block = 21; continue; }
                case 20:
                    arg1 = api.android.graphics.drawable.ClipDrawable.$allocate();
                    arg2 = 3;
                    ((api.android.graphics.drawable.ClipDrawable) arg1).$init(o2, arg2, i1);
                    o2 = arg1;
                case 21:
                    return o2;
                case 22:
                    return arg1;
            }
        }
    }
}
