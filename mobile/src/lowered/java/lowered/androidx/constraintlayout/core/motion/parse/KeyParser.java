package lowered.androidx.constraintlayout.core.motion.parse;

/** KeyParser.java (androidx.constraintlayout.core.motion.parse.KeyParser) */
public final class KeyParser {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** main([Ljava/lang/String;)V */
    public static void main(Object arg1) throws Throwable {
        arg1 = "{frame:22,\ntarget:\'widget1\',\neasing:\'easeIn\',\ncurveFit:\'spline\',\nprogress:0.3,\nalpha:0.2,\nelevation:0.7,\nrotationZ:23,\nrotationX:25.0,\nrotationY:27.0,\npivotX:15,\npivotY:17,\npivotTarget:\'32\',\npathRotate:23,\nscaleX:0.5,\nscaleY:0.7,\ntranslationX:5,\ntranslationY:7,\ntranslationZ:11,\n}";
        api.androidx.constraintlayout.core.motion.parse.KeyParser.parseAttributes(arg1);
        return;
    }

    /** parse(Ljava/lang/String;Landroidx/constraintlayout/core/motion/parse/KeyParser$Ids;Landroidx/constraintlayout/core/motion/parse/KeyParser$DataType;)Landroidx/constraintlayout/core/motion/utils/TypedBundle; */
    public static Object parse(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.motion.utils.TypedBundle.$allocate();
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) o0).$init();
                case 1:
                    try {
                        arg1 = api.androidx.constraintlayout.core.parser.CLParser.parse(arg1);
                        i1 = ((api.androidx.constraintlayout.core.parser.CLContainer) arg1).size();
                        i2 = 0;
                        o2 = null;
                    } catch (caught.api.androidx.constraintlayout.core.parser.CLParsingException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        if (i2 >= i1) { block = 18; continue; }
                    } catch (caught.api.androidx.constraintlayout.core.parser.CLParsingException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.androidx.constraintlayout.core.parser.CLContainer) arg1).get(i2);
                        o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.parser.CLKey.class);
                        o4 = ((api.androidx.constraintlayout.core.parser.CLElement) o3).content();
                        o3 = ((api.androidx.constraintlayout.core.parser.CLKey) o3).getValue();
                        i5 = ((api.androidx.constraintlayout.core.motion.parse.KeyParser$Ids) arg2).get(o4);
                        i6 = -1;
                        if (i5 != i6) { block = 6; continue; }
                    } catch (caught.api.androidx.constraintlayout.core.parser.CLParsingException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o3 = api.java.lang.System.err;
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "unknown type ";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o4);
                        o4 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.java.io.PrintStream) o3).println(o4);
                        block = 16; continue;
                    } catch (caught.api.androidx.constraintlayout.core.parser.CLParsingException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 17; continue;
                    } catch (caught.api.androidx.constraintlayout.core.parser.CLParsingException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i6 = ((api.androidx.constraintlayout.core.motion.parse.KeyParser$DataType) arg3).get(i5);
                    } catch (caught.api.androidx.constraintlayout.core.parser.CLParsingException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    i7 = 1;
                    if (i6 == i7) { block = 15; continue; }
                case 8:
                    i7 = 2;
                    o8 = "parse ";
                    if (i6 == i7) { block = 14; continue; }
                case 9:
                    i7 = 4;
                    if (i6 == i7) { block = 13; continue; }
                case 10:
                    i7 = 8;
                    if (i6 == i7) { block = 12; continue; }
                case 11:
                    block = 16; continue;
                case 12:
                    try {
                        o6 = ((api.androidx.constraintlayout.core.parser.CLElement) o3).content();
                        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) o0).add(i5, o6);
                        o5 = api.java.lang.System.out;
                        o6 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o6).$init();
                        ((api.java.lang.StringBuilder) o6).append(o8);
                        ((api.java.lang.StringBuilder) o6).append(o4);
                        o4 = " STRING_MASK > ";
                        ((api.java.lang.StringBuilder) o6).append(o4);
                        o3 = ((api.androidx.constraintlayout.core.parser.CLElement) o3).content();
                        ((api.java.lang.StringBuilder) o6).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o6).$toString();
                        ((api.java.io.PrintStream) o5).println(o3);
                        block = 16; continue;
                    } catch (caught.api.androidx.constraintlayout.core.parser.CLParsingException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) o3).getFloat());
                        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) o0).add(i5, Float.intBitsToFloat(i6));
                        o5 = api.java.lang.System.out;
                        o6 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o6).$init();
                        ((api.java.lang.StringBuilder) o6).append(o8);
                        ((api.java.lang.StringBuilder) o6).append(o4);
                        o4 = " FLOAT_MASK > ";
                        ((api.java.lang.StringBuilder) o6).append(o4);
                        i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) o3).getFloat());
                        ((api.java.lang.StringBuilder) o6).append(Float.intBitsToFloat(i3));
                        o3 = ((api.java.lang.StringBuilder) o6).$toString();
                        ((api.java.io.PrintStream) o5).println(o3);
                        block = 16; continue;
                    } catch (caught.api.androidx.constraintlayout.core.parser.CLParsingException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        i6 = ((api.androidx.constraintlayout.core.parser.CLElement) o3).getInt();
                        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) o0).add(i5, i6);
                        o5 = api.java.lang.System.out;
                        o6 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o6).$init();
                        ((api.java.lang.StringBuilder) o6).append(o8);
                        ((api.java.lang.StringBuilder) o6).append(o4);
                        o4 = " INT_MASK > ";
                        ((api.java.lang.StringBuilder) o6).append(o4);
                        i3 = ((api.androidx.constraintlayout.core.parser.CLElement) o3).getInt();
                        ((api.java.lang.StringBuilder) o6).append(i3);
                        o3 = ((api.java.lang.StringBuilder) o6).$toString();
                        ((api.java.io.PrintStream) o5).println(o3);
                        block = 16; continue;
                    } catch (caught.api.androidx.constraintlayout.core.parser.CLParsingException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        i3 = ((api.androidx.constraintlayout.core.parser.CLContainer) arg1).getBoolean(i2);
                        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) o0).add$2(i5, i3);
                    } catch (caught.api.androidx.constraintlayout.core.parser.CLParsingException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 17:
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                case 18:
                    return o0;
            }
        }
    }

    /** parseAttributes(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/TypedBundle; */
    public static Object parseAttributes(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.constraintlayout.core.motion.parse.a.$allocate();
        ((api.androidx.constraintlayout.core.motion.parse.a) o0).$init();
        o1 = api.androidx.constraintlayout.core.motion.parse.b.$allocate();
        ((api.androidx.constraintlayout.core.motion.parse.b) o1).$init();
        arg1 = api.androidx.constraintlayout.core.motion.parse.KeyParser.parse(arg1, o0, o1);
        return arg1;
    }
}
