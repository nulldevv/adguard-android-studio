package lowered.androidx.constraintlayout.widget;

/** ConstraintSet.java (androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) */
public final class ConstraintSet$WriteXmlEngine {
    public static final String SPACE = "\n       ";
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
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).unknownCount = iA1;
        arg1 = "\'left\'";
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).LEFT = arg1;
        arg1 = "\'right\'";
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).RIGHT = arg1;
        arg1 = "\'baseline\'";
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).BASELINE = arg1;
        arg1 = "\'bottom\'";
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).BOTTOM = arg1;
        arg1 = "\'top\'";
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).TOP = arg1;
        arg1 = "\'start\'";
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).START = arg1;
        arg1 = "\'end\'";
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).END = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).idMap = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer = arg2;
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).layout = arg3;
        arg1 = ((api.android.view.View) arg3).getContext();
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).context = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).flags = arg4;
        return;
    }

    /** writeBaseDimension(Ljava/lang/String;II)V */
    public static void writeBaseDimension(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == arg3) { block = 6; continue; }
                case 1:
                    arg3 = -2;
                    o0 = "\n       ";
                    if (arg2 != arg3) { block = 3; continue; }
                case 2:
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = "=\"wrap_content\"";
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.io.Writer) oA2).write(arg1);
                    block = 6; continue;
                case 3:
                    arg3 = -1;
                    if (arg2 != arg3) { block = 5; continue; }
                case 4:
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = "=\"match_parent\"";
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.io.Writer) oA2).write(arg1);
                    block = 6; continue;
                case 5:
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "=\"";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg1 = "dp\"";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.Writer) oA3).write(arg1);
                case 6:
                    return;
            }
        }
    }

    /** writeBoolen(Ljava/lang/String;ZZ)V */
    public static void writeBoolen(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == arg3) { block = 2; continue; }
                case 1:
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "\n       ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "=\"";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$3(arg2);
                    arg1 = "dp\"";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) oA3).write(arg1);
                case 2:
                    return;
            }
        }
    }

    /** writeDimension(Ljava/lang/String;II)V */
    public static void writeDimension(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == arg3) { block = 2; continue; }
                case 1:
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "\n       ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "=\"";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg1 = "dp\"";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) oA3).write(arg1);
                case 2:
                    return;
            }
        }
    }

    /** writeEnum(Ljava/lang/String;I[Ljava/lang/String;I)V */
    public static void writeEnum(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == arg4) { block = 2; continue; }
                case 1:
                    oA4 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "\n       ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "=\"";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((Object[]) arg3)[arg2];
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "\"";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) oA4).write(arg1);
                case 2:
                    return;
            }
        }
    }

    /** getName(I)Ljava/lang/String; */
    public static Object getName(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).idMap;
                    o1 = api.java.lang.Integer.valueOf(arg1);
                    i0 = ((api.java.util.HashMap) o0).containsKey(o1);
                    o1 = "";
                    o2 = "@+id/";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).idMap;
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
                    oA1 = "parent";
                    return oA1;
                case 4:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).lookup(arg1);
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).idMap;
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.java.util.HashMap) o3).put(oA1, o0);
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    ((api.java.lang.StringBuilder) oA1).append(o2);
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
                        o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).context;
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
                        i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).unknownCount;
                        i0 = i0 + 1;
                        ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).unknownCount = i0;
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
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).unknownCount;
                    i0 = i0 + 1;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).unknownCount = i0;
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
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o1 = "circle";
                    ((api.java.io.Writer) o0).write(o1);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o1 = ":[";
                    ((api.java.io.Writer) o0).write(o1);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).getName(arg1);
                    ((api.java.io.Writer) o0).write(oA1);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(bits2));
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) oA1).write(oA2);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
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
                    oA5 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "\n       ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) oA5).write(arg1);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    oA5 = ":[";
                    ((api.java.io.Writer) arg1).write(oA5);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).getName(arg2);
                    ((api.java.io.Writer) arg1).write(oA2);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    oA2 = " , ";
                    ((api.java.io.Writer) arg1).write(oA2);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    ((api.java.io.Writer) arg1).write(arg3);
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(oA2);
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    oA2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.io.Writer) arg1).write(oA2);
                case 4:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    oA2 = "],\n";
                    ((api.java.io.Writer) arg1).write(oA2);
                    return;
            }
        }
    }

    /** writeLayout()V */
    public static void writeLayout(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writer;
                    o2 = "\n<ConstraintSet>\n";
                    ((api.java.io.Writer) o1).write(o2);
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).this$0;
                    o1 = api.androidx.constraintlayout.widget.ConstraintSet.access$1300(o1);
                    o1 = ((api.java.util.HashMap) o1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).this$0;
                    o3 = api.androidx.constraintlayout.widget.ConstraintSet.access$1300(o3);
                    o3 = ((api.java.util.HashMap) o3).get(o2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.widget.ConstraintSet$Constraint.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).getName(i2);
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writer;
                    o5 = "  <Constraint";
                    ((api.java.io.Writer) o4).write(o5);
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writer;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "\n       android:id=\"";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = "\"";
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.io.Writer) o4).write(o2);
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) o3).layout;
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).mWidth;
                    o4 = "android:layout_width";
                    i5 = -5;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeBaseDimension(o4, i3, i5);
                    o3 = "android:layout_height";
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).mHeight;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeBaseDimension(o3, i4, i5);
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).guideBegin;
                    i3 = Float.floatToRawIntBits((float) i3);
                    o4 = "app:layout_constraintGuide_begin";
                    i5 = -1082130432;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o4, Float.intBitsToFloat(i3), Float.intBitsToFloat(i5));
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).guideEnd;
                    i3 = Float.floatToRawIntBits((float) i3);
                    o4 = "app:layout_constraintGuide_end";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o4, Float.intBitsToFloat(i3), Float.intBitsToFloat(i5));
                    o3 = "app:layout_constraintGuide_percent";
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).guidePercent);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    o3 = "app:layout_constraintHorizontal_bias";
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).horizontalBias);
                    i6 = 0x3f000000;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i6));
                    o3 = "app:layout_constraintVertical_bias";
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).verticalBias);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i6));
                    o3 = "app:layout_constraintDimensionRatio";
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).dimensionRatio;
                    i6 = 0;
                    o6 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o3, o4, o6);
                    o3 = "app:layout_constraintCircle";
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).circleConstraint;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeXmlConstraint(o3, i4);
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).circleRadius;
                    i3 = Float.floatToRawIntBits((float) i3);
                    o4 = "app:layout_constraintCircleRadius";
                    i7 = 0;
                    o7 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o4, Float.intBitsToFloat(i3), Float.intBitsToFloat(i7));
                    o3 = "app:layout_constraintCircleAngle";
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).circleAngle);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i7));
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).orientation;
                    i3 = Float.floatToRawIntBits((float) i3);
                    o4 = "android:orientation";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o4, Float.intBitsToFloat(i3), Float.intBitsToFloat(i5));
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).verticalWeight);
                    o4 = "app:layout_constraintVertical_weight";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o4, Float.intBitsToFloat(i3), Float.intBitsToFloat(i5));
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).horizontalWeight);
                    o8 = "app:layout_constraintHorizontal_weight";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o8, Float.intBitsToFloat(i3), Float.intBitsToFloat(i5));
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).horizontalChainStyle;
                    i3 = Float.floatToRawIntBits((float) i3);
                    o9 = "app:layout_constraintHorizontal_chainStyle";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o9, Float.intBitsToFloat(i3), Float.intBitsToFloat(i7));
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).verticalChainStyle;
                    i3 = Float.floatToRawIntBits((float) i3);
                    o10 = "app:layout_constraintVertical_chainStyle";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o10, Float.intBitsToFloat(i3), Float.intBitsToFloat(i7));
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).mBarrierDirection;
                    i3 = Float.floatToRawIntBits((float) i3);
                    o11 = "app:barrierDirection";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o11, Float.intBitsToFloat(i3), Float.intBitsToFloat(i5));
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).mBarrierMargin;
                    i3 = Float.floatToRawIntBits((float) i3);
                    o12 = "app:barrierMargin";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o12, Float.intBitsToFloat(i3), Float.intBitsToFloat(i7));
                    o3 = "app:layout_marginLeft";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).leftMargin;
                    i13 = 0;
                    o13 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o3, i12, i13);
                    o3 = "app:layout_goneMarginLeft";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).goneLeftMargin;
                    i14 = -2147483648;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o3, i12, i14);
                    o3 = "app:layout_marginRight";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).rightMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o3, i12, i13);
                    o3 = "app:layout_goneMarginRight";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).goneRightMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o3, i12, i14);
                    o3 = "app:layout_marginStart";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).startMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o3, i12, i13);
                    o3 = "app:layout_goneMarginStart";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).goneStartMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o3, i12, i14);
                    o3 = "app:layout_marginEnd";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).endMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o3, i12, i13);
                    o3 = "app:layout_goneMarginEnd";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).goneEndMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o3, i12, i14);
                    o3 = "app:layout_marginTop";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).topMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o3, i12, i13);
                    o3 = "app:layout_goneMarginTop";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).goneTopMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o3, i12, i14);
                    o3 = "app:layout_marginBottom";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).bottomMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o3, i12, i13);
                    o3 = "app:layout_goneMarginBottom";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).goneBottomMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o3, i12, i14);
                    o3 = "app:goneBaselineMargin";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).goneBaselineMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o3, i12, i14);
                    o3 = "app:baselineMargin";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).baselineMargin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o3, i12, i13);
                    o3 = "app:layout_constrainedWidth";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).constrainedWidth;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeBoolen(o3, i12, i13);
                    o3 = "app:layout_constrainedHeight";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).constrainedHeight;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeBoolen(o3, i12, i13);
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).mBarrierAllowsGoneWidgets;
                    i12 = 1;
                    o14 = "app:barrierAllowsGoneWidgets";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeBoolen(o14, i3, i12);
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).mWrapBehavior;
                    i3 = Float.floatToRawIntBits((float) i3);
                    o12 = "app:layout_wrapBehaviorInParent";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o12, Float.intBitsToFloat(i3), Float.intBitsToFloat(i7));
                    o3 = "app:baselineToBaseline";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).baselineToBaseline;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeXmlConstraint(o3, i7);
                    o3 = "app:baselineToBottom";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).baselineToBottom;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeXmlConstraint(o3, i7);
                    o3 = "app:baselineToTop";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).baselineToTop;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeXmlConstraint(o3, i7);
                    o3 = "app:layout_constraintBottom_toBottomOf";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).bottomToBottom;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeXmlConstraint(o3, i7);
                    o3 = "app:layout_constraintBottom_toTopOf";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).bottomToTop;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeXmlConstraint(o3, i7);
                    o3 = "app:layout_constraintEnd_toEndOf";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).endToEnd;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeXmlConstraint(o3, i7);
                    o3 = "app:layout_constraintEnd_toStartOf";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).endToStart;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeXmlConstraint(o3, i7);
                    o3 = "app:layout_constraintLeft_toLeftOf";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).leftToLeft;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeXmlConstraint(o3, i7);
                    o3 = "app:layout_constraintLeft_toRightOf";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).leftToRight;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeXmlConstraint(o3, i7);
                    o3 = "app:layout_constraintRight_toLeftOf";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).rightToLeft;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeXmlConstraint(o3, i7);
                    o3 = "app:layout_constraintRight_toRightOf";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).rightToRight;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeXmlConstraint(o3, i7);
                    o3 = "app:layout_constraintStart_toEndOf";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).startToEnd;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeXmlConstraint(o3, i7);
                    o3 = "app:layout_constraintStart_toStartOf";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).startToStart;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeXmlConstraint(o3, i7);
                    o3 = "app:layout_constraintTop_toBottomOf";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).topToBottom;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeXmlConstraint(o3, i7);
                    o3 = "app:layout_constraintTop_toTopOf";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).topToTop;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeXmlConstraint(o3, i7);
                    o3 = "wrap";
                    o7 = "percent";
                    o12 = "spread";
                    o3 = new api.java.lang.String[] {(api.java.lang.String) o12, (api.java.lang.String) o3, (api.java.lang.String) o7};
                    o7 = "app:layout_constraintHeight_default";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).heightDefault;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeEnum(o7, i12, o3, i13);
                    o7 = "app:layout_constraintHeight_percent";
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).heightPercent);
                    i14 = 0x3f800000;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o7, Float.intBitsToFloat(i12), Float.intBitsToFloat(i14));
                    o7 = "app:layout_constraintHeight_min";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).heightMin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o7, i12, i13);
                    o7 = "app:layout_constraintHeight_max";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).heightMax;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o7, i12, i13);
                    o7 = "android:layout_constrainedHeight";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).constrainedHeight;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeBoolen(o7, i12, i13);
                    o7 = "app:layout_constraintWidth_default";
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).widthDefault;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeEnum(o7, i12, o3, i13);
                    o3 = "app:layout_constraintWidth_percent";
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).widthPercent);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o3, Float.intBitsToFloat(i7), Float.intBitsToFloat(i14));
                    o3 = "app:layout_constraintWidth_min";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).widthMin;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o3, i7, i13);
                    o3 = "app:layout_constraintWidth_max";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).widthMax;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeDimension(o3, i7, i13);
                    o3 = "android:layout_constrainedWidth";
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).constrainedWidth;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeBoolen(o3, i7, i13);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).verticalWeight);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o4, Float.intBitsToFloat(i3), Float.intBitsToFloat(i5));
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).horizontalWeight);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o8, Float.intBitsToFloat(i3), Float.intBitsToFloat(i5));
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).horizontalChainStyle;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o9, i3);
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).verticalChainStyle;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o10, i3);
                    o16 = "start";
                    o17 = "end";
                    o12 = "left";
                    o13 = "right";
                    o14 = "top";
                    o15 = "bottom";
                    o3 = new api.java.lang.String[] {(api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17};
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).mBarrierDirection;
                    i5 = -1;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeEnum(o11, i4, o3, i5);
                    o3 = "app:layout_constraintTag";
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).mConstraintTag;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o3, o4, o6);
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o2).mReferenceIds;
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o3 = "\'ReferenceIds\'";
                    ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writeVariable(o3, o2);
                case 4:
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writer;
                    o3 = " />\n";
                    ((api.java.io.Writer) o2).write(o3);
                    block = 1; continue;
                case 5:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) o0).writer;
                    o2 = "</ConstraintSet>\n";
                    ((api.java.io.Writer) o1).write(o2);
                    return;
            }
        }
    }

    /** writeVariable(Ljava/lang/String;FF)V */
    public static void writeVariable(Object self, Object arg1, float arg2, float arg3) throws Throwable {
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
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "\n       ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) oA3).write(arg1);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "=\"";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(Float.intBitsToFloat(bits2));
                    oA2 = "\"";
                    ((api.java.lang.StringBuilder) oA3).append(oA2);
                    oA2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.io.Writer) arg1).write(oA2);
                    return;
            }
        }
    }

    /** writeVariable(Ljava/lang/String;I)V */
    public static void writeVariable$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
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
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "\n       ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "=\"";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg1 = "\"\n";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.Writer) o0).write(arg1);
                case 4:
                    return;
            }
        }
    }

    /** writeVariable(Ljava/lang/String;Ljava/lang/String;)V */
    public static void writeVariable$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    ((api.java.io.Writer) o0).write(arg1);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o0 = ":";
                    ((api.java.io.Writer) arg1).write(o0);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) arg1).write(arg2);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    arg2 = "\n";
                    ((api.java.io.Writer) arg1).write(arg2);
                    return;
            }
        }
    }

    /** writeVariable(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void writeVariable$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    iA3 = ((api.java.lang.String) arg2).$equals(arg3);
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg3 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "\n       ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) arg3).write(arg1);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "=\"";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = "\"";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.io.Writer) arg1).write(arg2);
                case 4:
                    return;
            }
        }
    }

    /** writeVariable(Ljava/lang/String;[I)V */
    public static void writeVariable$5(Object self, Object arg1, Object arg2) throws Throwable {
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
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "\n       ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.Writer) o0).write(arg1);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o0 = ":";
                    ((api.java.io.Writer) arg1).write(o0);
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (iA1 >= i0) { block = 8; continue; }
                case 4:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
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
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).getName(i2);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.Writer) o0).write(o1);
                    iA1 = iA1 + 1;
                    block = 3; continue;
                case 8:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    arg2 = "],\n";
                    ((api.java.io.Writer) arg1).write(arg2);
                    return;
            }
        }
    }

    /** writeXmlConstraint(Ljava/lang/String;I)V */
    public static void writeXmlConstraint(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "\n       ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.Writer) o0).write(arg1);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).writer;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "=\"";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintSet$WriteXmlEngine) self).getName(arg2);
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    oA2 = "\"";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.Writer) arg1).write(oA2);
                    return;
            }
        }
    }
}
