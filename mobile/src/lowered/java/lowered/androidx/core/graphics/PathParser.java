package lowered.androidx.core.graphics;

/** PathParser.java (androidx.core.graphics.PathParser) */
public final class PathParser {
    public static final String LOGTAG = "PathParser";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** addNode(Ljava/util/ArrayList;C[F)V */
    public static void addNode(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.graphics.PathParser$PathDataNode.$allocate();
        ((api.androidx.core.graphics.PathParser$PathDataNode) o0).$init(arg2, arg3);
        ((api.java.util.ArrayList) arg1).add(o0);
        return;
    }

    /** canMorph([Landroidx/core/graphics/PathParser$PathDataNode;[Landroidx/core/graphics/PathParser$PathDataNode;)Z */
    public static int canMorph(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 13; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 13; continue;
                case 3:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 == i2) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    i1 = i0;
                case 6:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 12; continue; }
                case 7:
                    o2 = ((Object[]) arg1)[i1];
                    i2 = api.androidx.core.graphics.PathParser$PathDataNode.access$000(o2);
                    o3 = ((Object[]) arg2)[i1];
                    i3 = api.androidx.core.graphics.PathParser$PathDataNode.access$000(o3);
                    if (i2 != i3) { block = 11; continue; }
                case 8:
                    o2 = ((Object[]) arg1)[i1];
                    o2 = api.androidx.core.graphics.PathParser$PathDataNode.access$100(o2);
                    i2 = java.lang.reflect.Array.getLength(o2);
                    o3 = ((Object[]) arg2)[i1];
                    o3 = api.androidx.core.graphics.PathParser$PathDataNode.access$100(o3);
                    i3 = java.lang.reflect.Array.getLength(o3);
                    if (i2 == i3) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = i1 + 1;
                    block = 6; continue;
                case 11:
                    return i0;
                case 12:
                    iA0 = 1;
                    return iA0;
                case 13:
                    return i0;
            }
        }
    }

    /** copyOfRange([FII)[F */
    public static Object copyOfRange(Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 > arg3) { block = 5; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < 0) { block = 4; continue; }
                case 2:
                    if (arg2 > i0) { block = 4; continue; }
                case 3:
                    arg3 = arg3 - arg2;
                    i0 = i0 - arg2;
                    i0 = api.java.lang.Math.min(arg3, i0);
                    oA2 = new float[arg3];
                    i1 = 0;
                    o1 = null;
                    api.java.lang.System.arraycopy(arg1, arg2, oA2, i1, i0);
                    return oA2;
                case 4:
                    arg1 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    ((api.java.lang.ArrayIndexOutOfBoundsException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** createNodesFromPathData(Ljava/lang/String;)[Landroidx/core/graphics/PathParser$PathDataNode; */
    public static Object createNodesFromPathData(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i4 = i1;
                    i3 = i2;
                case 1:
                    i5 = ((api.java.lang.String) arg1).length();
                    if (i3 >= i5) { block = 5; continue; }
                case 2:
                    i3 = api.androidx.core.graphics.PathParser.nextStart(arg1, i3);
                    o4 = ((api.java.lang.String) arg1).substring(i4, i3);
                    o4 = ((api.java.lang.String) o4).trim();
                    i5 = ((api.java.lang.String) o4).isEmpty();
                    if (i5 != 0) { block = 4; continue; }
                case 3:
                    o5 = api.androidx.core.graphics.PathParser.getFloats(o4);
                    i4 = ((api.java.lang.String) o4).charAt(i1);
                    api.androidx.core.graphics.PathParser.addNode(o0, i4, o5);
                case 4:
                    i4 = i3 + 1;
                    i6 = i4;
                    i4 = i3;
                    i3 = i6;
                    block = 1; continue;
                case 5:
                    i3 = i3 - i4;
                    if (i3 != i2) { block = 8; continue; }
                case 6:
                    i2 = ((api.java.lang.String) arg1).length();
                    if (i4 >= i2) { block = 8; continue; }
                case 7:
                    iA0 = ((api.java.lang.String) arg1).charAt(i4);
                    o2 = new float[i1];
                    api.androidx.core.graphics.PathParser.addNode(o0, iA0, o2);
                case 8:
                    arg1 = new api.androidx.core.graphics.PathParser$PathDataNode[i1];
                    arg1 = ((api.java.util.ArrayList) o0).toArray(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.graphics.PathParser$PathDataNode[].class);
                    return arg1;
            }
        }
    }

    /** createPathFromPathData(Ljava/lang/String;)Landroid/graphics/Path; */
    public static Object createPathFromPathData(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init();
                    o1 = api.androidx.core.graphics.PathParser.createNodesFromPathData(arg1);
                case 1:
                    try {
                        api.androidx.core.graphics.PathParser$PathDataNode.nodesToPath(o1, o0);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Error in parsing ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(arg1, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** deepCopyNodes([Landroidx/core/graphics/PathParser$PathDataNode;)[Landroidx/core/graphics/PathParser$PathDataNode; */
    public static Object deepCopyNodes(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new api.androidx.core.graphics.PathParser$PathDataNode[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = api.androidx.core.graphics.PathParser$PathDataNode.$allocate();
                    o3 = ((Object[]) arg1)[i1];
                    ((api.androidx.core.graphics.PathParser$PathDataNode) o2).$init(o3);
                    ((Object[]) o0)[i1] = o2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** extract(Ljava/lang/String;ILandroidx/core/graphics/PathParser$ExtractFloatResult;)V */
    public static void extract(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.graphics.PathParser$ExtractFloatResult) arg3).mEndWithNegOrDot = i0;
                    i1 = arg2;
                    i2 = i0;
                    i3 = i2;
                    i4 = i3;
                case 1:
                    i5 = ((api.java.lang.String) arg1).length();
                    if (i1 >= i5) { block = 19; continue; }
                case 2:
                    i5 = ((api.java.lang.String) arg1).charAt(i1);
                    i6 = 32;
                    i7 = 1;
                    if (i5 == i6) { block = 10; continue; }
                case 3:
                    i6 = 69;
                    if (i5 == i6) { block = 15; continue; }
                case 4:
                    i6 = 101;
                    if (i5 == i6) { block = 15; continue; }
                case 5:
                    switch (i5) {
                        case 44: block = 10; continue;
                        case 45: block = 11; continue;
                        case 46: block = 7; continue;
                    }
                case 6:
                    block = 14; continue;
                case 7:
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    i2 = i0;
                    i3 = i7;
                    block = 16; continue;
                case 9:
                    ((api.androidx.core.graphics.PathParser$ExtractFloatResult) arg3).mEndWithNegOrDot = i7;
                case 10:
                    i2 = i0;
                    i4 = i7;
                    block = 16; continue;
                case 11:
                    if (i1 == arg2) { block = 14; continue; }
                case 12:
                    if (i2 != 0) { block = 14; continue; }
                case 13:
                    ((api.androidx.core.graphics.PathParser$ExtractFloatResult) arg3).mEndWithNegOrDot = i7;
                    block = 10; continue;
                case 14:
                    i2 = i0;
                    block = 16; continue;
                case 15:
                    i2 = i7;
                case 16:
                    if (i4 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 19:
                    ((api.androidx.core.graphics.PathParser$ExtractFloatResult) arg3).mEndPosition = i1;
                    return;
            }
        }
    }

    /** getFloats(Ljava/lang/String;)[F */
    public static Object getFloats(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = ((api.java.lang.String) arg1).charAt(i0);
                    i2 = 122;
                    if (i1 == i2) { block = 14; continue; }
                case 1:
                    i1 = ((api.java.lang.String) arg1).charAt(i0);
                    i2 = 90;
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    try {
                        i1 = ((api.java.lang.String) arg1).length();
                        o1 = new float[i1];
                        o2 = api.androidx.core.graphics.PathParser$ExtractFloatResult.$allocate();
                        ((api.androidx.core.graphics.PathParser$ExtractFloatResult) o2).$init();
                        i3 = ((api.java.lang.String) arg1).length();
                        i4 = 1;
                        i5 = i0;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        if (i4 >= i3) { block = 11; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        api.androidx.core.graphics.PathParser.extract(arg1, i4, o2);
                        i6 = ((api.androidx.core.graphics.PathParser$ExtractFloatResult) o2).mEndPosition;
                        if (i4 >= i6) { block = 8; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        i7 = i5 + 1;
                        o4 = ((api.java.lang.String) arg1).substring(i4, i6);
                        i4 = Float.floatToRawIntBits(api.java.lang.Float.parseFloat(o4));
                        ((float[]) o1)[i5] = Float.intBitsToFloat(i4);
                        i5 = i7;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = caughtError;
                        block = 13; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        i4 = ((api.androidx.core.graphics.PathParser$ExtractFloatResult) o2).mEndWithNegOrDot;
                        if (i4 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        i4 = i6;
                        block = 4; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        i4 = i6 + 1;
                        block = 4; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        arg1 = api.androidx.core.graphics.PathParser.copyOfRange(o1, i0, i5);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    return arg1;
                case 13:
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "error in parsing \"";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "\"";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(arg1, o0);
                    throw (Throwable) o1;
                case 14:
                    arg1 = new float[i0];
                    return arg1;
            }
        }
    }

    /** interpolatePathDataNodes([Landroidx/core/graphics/PathParser$PathDataNode;F[Landroidx/core/graphics/PathParser$PathDataNode;[Landroidx/core/graphics/PathParser$PathDataNode;)V */
    public static void interpolatePathDataNodes(Object arg1, float arg2, Object arg3, Object arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = api.androidx.core.graphics.PathParser.interpolatePathDataNodes(arg1, arg3, arg4, Float.intBitsToFloat(bits1));
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "Can\'t interpolate between two incompatible pathData";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** interpolatePathDataNodes([Landroidx/core/graphics/PathParser$PathDataNode;[Landroidx/core/graphics/PathParser$PathDataNode;[Landroidx/core/graphics/PathParser$PathDataNode;F)Z */
    public static int interpolatePathDataNodes$2(Object arg1, Object arg2, Object arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 != i1) { block = 7; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = java.lang.reflect.Array.getLength(arg3);
                    if (i0 != i1) { block = 7; continue; }
                case 2:
                    i0 = api.androidx.core.graphics.PathParser.canMorph(arg2, arg3);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i0) { block = 6; continue; }
                case 5:
                    o0 = ((Object[]) arg1)[i1];
                    o2 = ((Object[]) arg2)[i1];
                    o3 = ((Object[]) arg3)[i1];
                    ((api.androidx.core.graphics.PathParser$PathDataNode) o0).interpolatePathDataNode(o2, o3, Float.intBitsToFloat(bits3));
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    iA0 = 1;
                    return iA0;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "The nodes to be interpolated and resulting nodes must have the same length";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** nextStart(Ljava/lang/String;I)I */
    public static int nextStart(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (arg2 >= i0) { block = 7; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).charAt(arg2);
                    i1 = i0 + -65;
                    i2 = i0 + -90;
                    i1 = i1 * i2;
                    if (i1 <= 0) { block = 3; continue; }
                case 2:
                    i1 = i0 + -97;
                    i2 = i0 + -122;
                    i1 = i1 * i2;
                    if (i1 > 0) { block = 6; continue; }
                case 3:
                    i1 = 101;
                    if (i0 == i1) { block = 6; continue; }
                case 4:
                    i1 = 69;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    return arg2;
                case 6:
                    arg2 = arg2 + 1;
                    block = 0; continue;
                case 7:
                    return arg2;
            }
        }
    }

    /** nodesToPath([Landroidx/core/graphics/PathParser$PathDataNode;Landroid/graphics/Path;)V */
    public static void nodesToPath(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 6;
                    o0 = new float[i0];
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 109;
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i1) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i3];
                    i5 = api.androidx.core.graphics.PathParser$PathDataNode.access$000(o4);
                    o6 = api.androidx.core.graphics.PathParser$PathDataNode.access$100(o4);
                    api.androidx.core.graphics.PathParser$PathDataNode.access$200(arg2, o0, i2, i5, o6);
                    i2 = api.androidx.core.graphics.PathParser$PathDataNode.access$000(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** updateNodes([Landroidx/core/graphics/PathParser$PathDataNode;[Landroidx/core/graphics/PathParser$PathDataNode;)V */
    public static void updateNodes(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 >= i2) { block = 6; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((Object[]) arg2)[i1];
                    i3 = api.androidx.core.graphics.PathParser$PathDataNode.access$000(o3);
                    api.androidx.core.graphics.PathParser$PathDataNode.access$002(o2, i3);
                    i2 = i0;
                case 3:
                    o3 = ((Object[]) arg2)[i1];
                    o3 = api.androidx.core.graphics.PathParser$PathDataNode.access$100(o3);
                    i3 = java.lang.reflect.Array.getLength(o3);
                    if (i2 >= i3) { block = 5; continue; }
                case 4:
                    o3 = ((Object[]) arg1)[i1];
                    o3 = api.androidx.core.graphics.PathParser$PathDataNode.access$100(o3);
                    o4 = ((Object[]) arg2)[i1];
                    o4 = api.androidx.core.graphics.PathParser$PathDataNode.access$100(o4);
                    i4 = Float.floatToRawIntBits(((float[]) o4)[i2]);
                    ((float[]) o3)[i2] = Float.intBitsToFloat(i4);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }
}
