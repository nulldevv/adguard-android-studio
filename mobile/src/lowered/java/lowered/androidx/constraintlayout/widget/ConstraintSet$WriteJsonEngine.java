package lowered.androidx.constraintlayout.widget;

/** ConstraintSet.java (androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) */
public final class ConstraintSet$WriteJsonEngine {
    public static final String SPACE = "       ";
    public String BASELINE;
    public String BOTTOM;
    public String END;
    public String LEFT;
    public String RIGHT;
    public String START;
    public String TOP;
    /** Landroid/content/Context; */
    public Object context;
    public int flags;
    /** Ljava/util/HashMap; */
    public Object idMap;
    /** Landroidx/constraintlayout/widget/ConstraintLayout; */
    public Object layout;
    /** Landroidx/constraintlayout/widget/ConstraintSet; */
    public Object this$0;
    public int unknownCount;
    /** Ljava/io/Writer; */
    public Object writer;

    /** <init>(Landroidx/constraintlayout/widget/ConstraintSet;Ljava/io/Writer;Landroidx/constraintlayout/widget/ConstraintLayout;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int iA1 = 0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).unknownCount = iA1;
        arg1 = "\'left\'";
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).LEFT = arg1;
        arg1 = "\'right\'";
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).RIGHT = arg1;
        arg1 = "\'baseline\'";
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).BASELINE = arg1;
        arg1 = "\'bottom\'";
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).BOTTOM = arg1;
        arg1 = "\'top\'";
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).TOP = arg1;
        arg1 = "\'start\'";
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).START = arg1;
        arg1 = "\'end\'";
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).END = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).idMap = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer = arg2;
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).layout = arg3;
        arg1 = ((api.android.view.View) arg3).getContext();
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).context = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).flags = arg4;
        return;
    }

    /** writeDimension(Ljava/lang/String;IIFIIZ)V */
    public static void writeDimension(Object self, Object arg1, int arg2, int arg3, float arg4, int arg5, int arg6, int arg7) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o2 = null, oA2 = null, oA3 = null, oA4 = null, oA7 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg7 = -1;
                    o0 = "       ";
                    if (arg2 != 0) { block = 17; continue; }
                case 1:
                    arg2 = 2;
                    i1 = 1;
                    if (arg6 != arg7) { block = 9; continue; }
                case 2:
                    if (arg5 == arg7) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    if (arg3 == i1) { block = 8; continue; }
                case 5:
                    if (arg3 == arg2) { block = 7; continue; }
                case 6:
                    block = 22; continue;
                case 7:
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ": \'";
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    ((api.java.lang.StringBuilder) oA3).append(Float.intBitsToFloat(bits4));
                    arg1 = "%\',\n";
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.io.Writer) oA2).write(arg1);
                    return;
                case 8:
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ": \'???????????\',\n";
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.io.Writer) oA2).write(arg1);
                    return;
                case 9:
                    oA7 = "}\n";
                    o2 = ", ";
                    if (arg3 == 0) { block = 15; continue; }
                case 10:
                    if (arg3 == i1) { block = 14; continue; }
                case 11:
                    if (arg3 == arg2) { block = 13; continue; }
                case 12:
                    block = 16; continue;
                case 13:
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ": {\'";
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    ((api.java.lang.StringBuilder) oA3).append(Float.intBitsToFloat(bits4));
                    arg1 = "\'% ,";
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    ((api.java.lang.StringBuilder) oA3).append(arg5);
                    ((api.java.lang.StringBuilder) oA3).append(o2);
                    ((api.java.lang.StringBuilder) oA3).append(arg6);
                    ((api.java.lang.StringBuilder) oA3).append(oA7);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.io.Writer) oA2).write(arg1);
                    return;
                case 14:
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ": {\'wrap\' ,";
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    ((api.java.lang.StringBuilder) oA3).append(arg5);
                    ((api.java.lang.StringBuilder) oA3).append(o2);
                    ((api.java.lang.StringBuilder) oA3).append(arg6);
                    ((api.java.lang.StringBuilder) oA3).append(oA7);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.io.Writer) oA2).write(arg1);
                    return;
                case 15:
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ": {\'spread\' ,";
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    ((api.java.lang.StringBuilder) oA3).append(arg5);
                    ((api.java.lang.StringBuilder) oA3).append(o2);
                    ((api.java.lang.StringBuilder) oA3).append(arg6);
                    ((api.java.lang.StringBuilder) oA3).append(oA7);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.io.Writer) oA2).write(arg1);
                case 16:
                    return;
                case 17:
                    arg3 = -2;
                    if (arg2 != arg3) { block = 19; continue; }
                case 18:
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ": \'wrap\'\n";
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.io.Writer) oA2).write(arg1);
                    block = 22; continue;
                case 19:
                    if (arg2 != arg7) { block = 21; continue; }
                case 20:
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ": \'parent\'\n";
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.io.Writer) oA2).write(arg1);
                    block = 22; continue;
                case 21:
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA4).$init();
                    ((api.java.lang.StringBuilder) oA4).append(o0);
                    ((api.java.lang.StringBuilder) oA4).append(arg1);
                    arg1 = ": ";
                    ((api.java.lang.StringBuilder) oA4).append(arg1);
                    ((api.java.lang.StringBuilder) oA4).append(arg2);
                    arg1 = ",\n";
                    ((api.java.lang.StringBuilder) oA4).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA4).$toString();
                    ((api.java.io.Writer) oA3).write(arg1);
                case 22:
                    return;
            }
        }
    }

    /** writeGuideline(IIIF)V */
    public static void writeGuideline(Object self, int arg1, int arg2, int arg3, float arg4) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        return;
    }

    /** getName(I)Ljava/lang/String; */
    public static Object getName(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).idMap;
                    o1 = api.java.lang.Integer.valueOf(arg1);
                    i0 = ((api.java.util.HashMap) o0).containsKey(o1);
                    o1 = "\'";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).idMap;
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.HashMap) o2).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return oA1;
                case 2:
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    oA1 = "\'parent\'";
                    return oA1;
                case 4:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).lookup(arg1);
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).idMap;
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.java.util.HashMap) o2).put(oA1, o0);
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    ((api.java.lang.StringBuilder) oA1).append(o1);
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    ((api.java.lang.StringBuilder) oA1).append(o1);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    return oA1;
            }
        }
    }

    /** lookup(I)Ljava/lang/String; */
    public static Object lookup(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    o1 = "unknown";
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    try {
                        o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).context;
                        o0 = ((api.android.content.Context) o0).getResources();
                        oA1 = ((api.android.content.res.Resources) o0).getResourceEntryName(arg1);
                        return oA1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        oA1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) oA1).$init();
                        ((api.java.lang.StringBuilder) oA1).append(o1);
                        i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).unknownCount;
                        i0 = i0 + 1;
                        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).unknownCount = i0;
                        ((api.java.lang.StringBuilder) oA1).append(i0);
                        oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return oA1;
                case 4:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    ((api.java.lang.StringBuilder) oA1).append(o1);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).unknownCount;
                    i0 = i0 + 1;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).unknownCount = i0;
                    ((api.java.lang.StringBuilder) oA1).append(i0);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    return oA1;
            }
        }
    }

    /** writeCircle(IFI)V */
    public static void writeCircle(Object self, int arg1, float arg2, int arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o1 = "       circle";
                    ((api.java.io.Writer) o0).write(o1);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o1 = ":[";
                    ((api.java.io.Writer) o0).write(o1);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).getName(arg1);
                    ((api.java.io.Writer) o0).write(oA1);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(bits2));
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) oA1).write(oA2);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(arg3);
                    oA3 = "]";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.io.Writer) oA1).write(oA2);
                    return;
            }
        }
    }

    /** writeConstraint(Ljava/lang/String;ILjava/lang/String;II)V */
    public static void writeConstraint(Object self, Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = -1;
                    if (arg2 != arg5) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA5 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "       ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) oA5).write(arg1);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA5 = ":[";
                    ((api.java.io.Writer) arg1).write(oA5);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).getName(arg2);
                    ((api.java.io.Writer) arg1).write(oA2);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA2 = " , ";
                    ((api.java.io.Writer) arg1).write(oA2);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    ((api.java.io.Writer) arg1).write(arg3);
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(oA2);
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    oA2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.io.Writer) arg1).write(oA2);
                case 4:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA2 = "],\n";
                    ((api.java.io.Writer) arg1).write(oA2);
                    return;
            }
        }
    }

    /** writeLayout()V */
    public static void writeLayout(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o1 = "\n\'ConstraintSet\':{\n";
                    ((api.java.io.Writer) o0).write(o1);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).this$0;
                    o0 = api.androidx.constraintlayout.widget.ConstraintSet.access$1300(o0);
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o8 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) o8).hasNext();
                    o9 = "}\n";
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) o8).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).this$0;
                    o1 = api.androidx.constraintlayout.widget.ConstraintSet.access$1300(o1);
                    o1 = ((api.java.util.HashMap) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.widget.ConstraintSet$Constraint.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).getName(i0);
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ":{\n";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.io.Writer) o2).write(o0);
                    o10 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) o1).layout;
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).mHeight;
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).heightDefault;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).heightPercent);
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).heightMin;
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).heightMax;
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).constrainedHeight;
                    o1 = "height";
                    o0 = self;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeDimension(o1, i2, i3, Float.intBitsToFloat(i4), i5, i6, i7);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).mWidth;
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).widthDefault;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).widthPercent);
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).widthMin;
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).widthMax;
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).constrainedWidth;
                    o1 = "width";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeDimension(o1, i2, i3, Float.intBitsToFloat(i4), i5, i6, i7);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).leftToLeft;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).leftMargin;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).goneLeftMargin;
                    o1 = "\'left\'";
                    o3 = "\'left\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeConstraint(o1, i2, o3, i4, i5);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).leftToRight;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).leftMargin;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).goneLeftMargin;
                    o1 = "\'left\'";
                    o3 = "\'right\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeConstraint(o1, i2, o3, i4, i5);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).rightToLeft;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).rightMargin;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).goneRightMargin;
                    o1 = "\'right\'";
                    o3 = "\'left\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeConstraint(o1, i2, o3, i4, i5);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).rightToRight;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).rightMargin;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).goneRightMargin;
                    o1 = "\'right\'";
                    o3 = "\'right\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeConstraint(o1, i2, o3, i4, i5);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).baselineToBaseline;
                    i4 = -1;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).goneBaselineMargin;
                    o1 = "\'baseline\'";
                    o3 = "\'baseline\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeConstraint(o1, i2, o3, i4, i5);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).baselineToTop;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).goneBaselineMargin;
                    o1 = "\'baseline\'";
                    o3 = "\'top\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeConstraint(o1, i2, o3, i4, i5);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).baselineToBottom;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).goneBaselineMargin;
                    o1 = "\'baseline\'";
                    o3 = "\'bottom\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeConstraint(o1, i2, o3, i4, i5);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).topToBottom;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).topMargin;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).goneTopMargin;
                    o1 = "\'top\'";
                    o3 = "\'bottom\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeConstraint(o1, i2, o3, i4, i5);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).topToTop;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).topMargin;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).goneTopMargin;
                    o1 = "\'top\'";
                    o3 = "\'top\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeConstraint(o1, i2, o3, i4, i5);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).bottomToBottom;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).bottomMargin;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).goneBottomMargin;
                    o1 = "\'bottom\'";
                    o3 = "\'bottom\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeConstraint(o1, i2, o3, i4, i5);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).bottomToTop;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).bottomMargin;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).goneBottomMargin;
                    o1 = "\'bottom\'";
                    o3 = "\'top\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeConstraint(o1, i2, o3, i4, i5);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).startToStart;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).startMargin;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).goneStartMargin;
                    o1 = "\'start\'";
                    o3 = "\'start\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeConstraint(o1, i2, o3, i4, i5);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).startToEnd;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).startMargin;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).goneStartMargin;
                    o1 = "\'start\'";
                    o3 = "\'end\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeConstraint(o1, i2, o3, i4, i5);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).endToStart;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).endMargin;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).goneEndMargin;
                    o1 = "\'end\'";
                    o3 = "\'start\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeConstraint(o1, i2, o3, i4, i5);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).endToEnd;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).endMargin;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).goneEndMargin;
                    o1 = "\'end\'";
                    o3 = "\'end\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) o0).writeConstraint(o1, i2, o3, i4, i5);
                    o0 = "\'horizontalBias\'";
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).horizontalBias);
                    i2 = 0x3f000000;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writeVariable(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    o0 = "\'verticalBias\'";
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).verticalBias);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writeVariable(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).circleConstraint;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).circleAngle);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).circleRadius;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writeCircle(i0, Float.intBitsToFloat(i1), i2);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).orientation;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).guideBegin;
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).guideEnd;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).guidePercent);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writeGuideline(i0, i1, i2, Float.intBitsToFloat(i3));
                    o0 = "\'dimensionRatio\'";
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).dimensionRatio;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writeVariable(o0, o1);
                    o0 = "\'barrierMargin\'";
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).mBarrierMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writeVariable(o0, i1);
                    o0 = "\'type\'";
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).mHelperType;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writeVariable(o0, i1);
                    o0 = "\'ReferenceId\'";
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).mReferenceIdString;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writeVariable(o0, o1);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).mBarrierAllowsGoneWidgets;
                    i1 = 1;
                    o2 = "\'mBarrierAllowsGoneWidgets\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writeVariable(o2, i0, i1);
                    o0 = "\'WrapBehavior\'";
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).mWrapBehavior;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writeVariable(o0, i1);
                    o0 = "\'verticalWeight\'";
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).verticalWeight);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writeVariable(o0, Float.intBitsToFloat(i1));
                    o0 = "\'horizontalWeight\'";
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).horizontalWeight);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writeVariable(o0, Float.intBitsToFloat(i1));
                    o0 = "\'horizontalChainStyle\'";
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).horizontalChainStyle;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writeVariable(o0, i1);
                    o0 = "\'verticalChainStyle\'";
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).verticalChainStyle;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writeVariable(o0, i1);
                    o0 = "\'barrierDirection\'";
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).mBarrierDirection;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writeVariable(o0, i1);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o10).mReferenceIds;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "\'ReferenceIds\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writeVariable$2(o1, o0);
                case 4:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    ((api.java.io.Writer) o0).write(o9);
                    block = 1; continue;
                case 5:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    ((api.java.io.Writer) o0).write(o9);
                    return;
            }
        }
    }

    /** writeVariable(Ljava/lang/String;F)V */
    public static void writeVariable(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1082130432;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "       ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.Writer) o0).write(arg1);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ": ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(bits2));
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) arg1).write(oA2);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA2 = ",\n";
                    ((api.java.io.Writer) arg1).write(oA2);
                    return;
            }
        }
    }

    /** writeVariable(Ljava/lang/String;FF)V */
    public static void writeVariable$2(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits3 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    if (bits3 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "       ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) oA3).write(arg1);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = ": ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(Float.intBitsToFloat(bits2));
                    oA2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.io.Writer) arg1).write(oA2);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA2 = ",\n";
                    ((api.java.io.Writer) arg1).write(oA2);
                    return;
            }
        }
    }

    /** writeVariable(Ljava/lang/String;I)V */
    public static void writeVariable$3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 4; continue; }
                case 1:
                    i0 = -1;
                    if (arg2 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "       ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.Writer) o0).write(arg1);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o0 = ":";
                    ((api.java.io.Writer) arg1).write(o0);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) arg1).write(oA2);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA2 = "\n";
                    ((api.java.io.Writer) arg1).write(oA2);
                case 4:
                    return;
            }
        }
    }

    /** writeVariable(Ljava/lang/String;Ljava/lang/String;)V */
    public static void writeVariable$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "       ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.Writer) o0).write(arg1);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o0 = ":";
                    ((api.java.io.Writer) arg1).write(o0);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) arg1).write(arg2);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    arg2 = "\n";
                    ((api.java.io.Writer) arg1).write(arg2);
                    return;
            }
        }
    }

    /** writeVariable(Ljava/lang/String;Z)V */
    public static void writeVariable$5(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "       ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.Writer) o0).write(arg1);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ": ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) arg1).write(oA2);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA2 = ",\n";
                    ((api.java.io.Writer) arg1).write(oA2);
                    return;
            }
        }
    }

    /** writeVariable(Ljava/lang/String;ZZ)V */
    public static void writeVariable$6(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != arg3) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "       ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) oA3).write(arg1);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = ": ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append$2(arg2);
                    oA2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.io.Writer) arg1).write(oA2);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    oA2 = ",\n";
                    ((api.java.io.Writer) arg1).write(oA2);
                    return;
            }
        }
    }

    /** writeVariable(Ljava/lang/String;[I)V */
    public static void writeVariable$7(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "       ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.Writer) o0).write(arg1);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o0 = ": ";
                    ((api.java.io.Writer) arg1).write(o0);
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (iA1 >= i0) { block = 8; continue; }
                case 4:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    o2 = "[";
                    block = 7; continue;
                case 6:
                    o2 = ", ";
                case 7:
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((int[]) arg2)[iA1];
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).getName(i2);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.Writer) o0).write(o1);
                    iA1 = iA1 + 1;
                    block = 3; continue;
                case 8:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine) self).writer;
                    arg2 = "],\n";
                    ((api.java.io.Writer) arg1).write(arg2);
                    return;
            }
        }
    }
}
