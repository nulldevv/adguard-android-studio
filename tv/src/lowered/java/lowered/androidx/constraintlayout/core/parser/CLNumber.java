package lowered.androidx.constraintlayout.core.parser;

/** androidx.constraintlayout.core.parser.CLNumber */
public final class CLNumber {
    public float value;

    /** <init>(F)V */
    public static void initialize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.parser.CLElement) self).$init(o0);
        ((api.androidx.constraintlayout.core.parser.CLNumber) self).value = Float.intBitsToFloat(bits1);
        return;
    }

    /** <init>([C)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.constraintlayout.core.parser.CLElement) self).$init(arg1);
        iA1 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.parser.CLNumber) self).value = Float.intBitsToFloat(iA1);
        return;
    }

    /** allocate([C)Landroidx/constraintlayout/core/parser/CLElement; */
    public static Object allocate(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.parser.CLNumber.$allocate();
        ((api.androidx.constraintlayout.core.parser.CLNumber) o0).$init(arg1);
        return o0;
    }

    /** getFloat()F */
    public static float getFloat(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLNumber) self).value);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLElement) self).content();
                    i0 = Float.floatToRawIntBits(api.java.lang.Float.parseFloat(o0));
                    ((api.androidx.constraintlayout.core.parser.CLNumber) self).value = Float.intBitsToFloat(i0);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLNumber) self).value);
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getInt()I */
    public static int getInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLNumber) self).value);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLElement) self).content();
                    i0 = api.java.lang.Integer.parseInt(o0);
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.androidx.constraintlayout.core.parser.CLNumber) self).value = Float.intBitsToFloat(i0);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLNumber) self).value);
                    i0 = (int) Float.intBitsToFloat(i0);
                    return i0;
            }
        }
    }

    /** isInt()Z */
    public static int isInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLNumber) self).getFloat());
                    i1 = (int) Float.intBitsToFloat(i0);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** putValue(F)V */
    public static void putValue(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.parser.CLNumber) self).value = Float.intBitsToFloat(bits1);
        return;
    }

    /** toFormattedJSON(II)Ljava/lang/String; */
    public static Object toFormattedJSON(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.androidx.constraintlayout.core.parser.CLElement) self).addIndent(oA2, arg1);
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLNumber) self).getFloat());
                    i0 = (int) Float.intBitsToFloat(arg1);
                    i1 = Float.floatToRawIntBits((float) i0);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(arg1));
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuilder) oA2).append(i0);
                    block = 3; continue;
                case 2:
                    ((api.java.lang.StringBuilder) oA2).append(Float.intBitsToFloat(arg1));
                case 3:
                    oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    return oA1;
            }
        }
    }

    /** toJSON()Ljava/lang/String; */
    public static Object toJSON(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLNumber) self).getFloat());
                    i1 = (int) Float.intBitsToFloat(i0);
                    i2 = Float.floatToRawIntBits((float) i1);
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                    o3 = "";
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i0));
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }
}
