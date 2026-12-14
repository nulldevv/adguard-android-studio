package lowered.androidx.constraintlayout.motion.utils;

/** androidx.constraintlayout.motion.utils.ViewSpline */
public abstract class ViewSpline {
    public static final String TAG = "ViewSpline";

    /** setProperty(Landroid/view/View;F)V */
    public abstract void setProperty(Object arg1, float arg2);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).$init();
        return;
    }

    /** makeCustomSpline(Ljava/lang/String;Landroid/util/SparseArray;)Landroidx/constraintlayout/motion/utils/ViewSpline; */
    public static Object makeCustomSpline(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.motion.utils.ViewSpline$CustomSet.$allocate();
        ((api.androidx.constraintlayout.motion.utils.ViewSpline$CustomSet) o0).$init(arg1, arg2);
        return o0;
    }

    /** makeSpline(Ljava/lang/String;)Landroidx/constraintlayout/motion/utils/ViewSpline; */
    public static Object makeSpline(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.String) arg1).$hashCode();
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = -1;
                    switch (i0) {
                        case -1249320806: block = 47; continue;
                        case -1249320805: block = 44; continue;
                        case -1225497657: block = 41; continue;
                        case -1225497656: block = 38; continue;
                        case -1225497655: block = 35; continue;
                        case -1001078227: block = 32; continue;
                        case -908189618: block = 29; continue;
                        case -908189617: block = 26; continue;
                        case -797520672: block = 23; continue;
                        case -760884510: block = 20; continue;
                        case -760884509: block = 17; continue;
                        case -40300674: block = 14; continue;
                        case -4379043: block = 11; continue;
                        case 37232917: block = 8; continue;
                        case 92909918: block = 5; continue;
                        case 156108012: block = 2; continue;
                    }
                case 1:
                    block = 50; continue;
                case 2:
                    o0 = "waveOffset";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    block = 50; continue;
                case 4:
                    i1 = 15;
                    block = 50; continue;
                case 5:
                    o0 = "alpha";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 7; continue; }
                case 6:
                    block = 50; continue;
                case 7:
                    i1 = 14;
                    block = 50; continue;
                case 8:
                    o0 = "transitionPathRotate";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 10; continue; }
                case 9:
                    block = 50; continue;
                case 10:
                    i1 = 13;
                    block = 50; continue;
                case 11:
                    o0 = "elevation";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 13; continue; }
                case 12:
                    block = 50; continue;
                case 13:
                    i1 = 12;
                    block = 50; continue;
                case 14:
                    o0 = "rotation";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 16; continue; }
                case 15:
                    block = 50; continue;
                case 16:
                    i1 = 11;
                    block = 50; continue;
                case 17:
                    o0 = "transformPivotY";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 19; continue; }
                case 18:
                    block = 50; continue;
                case 19:
                    i1 = 10;
                    block = 50; continue;
                case 20:
                    o0 = "transformPivotX";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 22; continue; }
                case 21:
                    block = 50; continue;
                case 22:
                    i1 = 9;
                    block = 50; continue;
                case 23:
                    o0 = "waveVariesBy";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 25; continue; }
                case 24:
                    block = 50; continue;
                case 25:
                    i1 = 8;
                    block = 50; continue;
                case 26:
                    o0 = "scaleY";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 28; continue; }
                case 27:
                    block = 50; continue;
                case 28:
                    i1 = 7;
                    block = 50; continue;
                case 29:
                    o0 = "scaleX";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 31; continue; }
                case 30:
                    block = 50; continue;
                case 31:
                    i1 = 6;
                    block = 50; continue;
                case 32:
                    o0 = "progress";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 34; continue; }
                case 33:
                    block = 50; continue;
                case 34:
                    i1 = 5;
                    block = 50; continue;
                case 35:
                    o0 = "translationZ";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 37; continue; }
                case 36:
                    block = 50; continue;
                case 37:
                    i1 = 4;
                    block = 50; continue;
                case 38:
                    o0 = "translationY";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 40; continue; }
                case 39:
                    block = 50; continue;
                case 40:
                    i1 = 3;
                    block = 50; continue;
                case 41:
                    o0 = "translationX";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 43; continue; }
                case 42:
                    block = 50; continue;
                case 43:
                    i1 = 2;
                    block = 50; continue;
                case 44:
                    o0 = "rotationY";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 46; continue; }
                case 45:
                    block = 50; continue;
                case 46:
                    i1 = 1;
                    block = 50; continue;
                case 47:
                    o0 = "rotationX";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 49; continue; }
                case 48:
                    block = 50; continue;
                case 49:
                    i1 = 0;
                    o1 = null;
                case 50:
                    switch (i1) {
                        case 0: block = 67; continue;
                        case 1: block = 66; continue;
                        case 2: block = 65; continue;
                        case 3: block = 64; continue;
                        case 4: block = 63; continue;
                        case 5: block = 62; continue;
                        case 6: block = 61; continue;
                        case 7: block = 60; continue;
                        case 8: block = 59; continue;
                        case 9: block = 58; continue;
                        case 10: block = 57; continue;
                        case 11: block = 56; continue;
                        case 12: block = 55; continue;
                        case 13: block = 54; continue;
                        case 14: block = 53; continue;
                        case 15: block = 52; continue;
                    }
                case 51:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 52:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewSpline$AlphaSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$AlphaSet) arg1).$init();
                    return arg1;
                case 53:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewSpline$AlphaSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$AlphaSet) arg1).$init();
                    return arg1;
                case 54:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewSpline$PathRotate.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$PathRotate) arg1).$init();
                    return arg1;
                case 55:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewSpline$ElevationSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$ElevationSet) arg1).$init();
                    return arg1;
                case 56:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewSpline$RotationSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$RotationSet) arg1).$init();
                    return arg1;
                case 57:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewSpline$PivotYset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$PivotYset) arg1).$init();
                    return arg1;
                case 58:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewSpline$PivotXset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$PivotXset) arg1).$init();
                    return arg1;
                case 59:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewSpline$AlphaSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$AlphaSet) arg1).$init();
                    return arg1;
                case 60:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewSpline$ScaleYset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$ScaleYset) arg1).$init();
                    return arg1;
                case 61:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewSpline$ScaleXset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$ScaleXset) arg1).$init();
                    return arg1;
                case 62:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewSpline$ProgressSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$ProgressSet) arg1).$init();
                    return arg1;
                case 63:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewSpline$TranslationZset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$TranslationZset) arg1).$init();
                    return arg1;
                case 64:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewSpline$TranslationYset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$TranslationYset) arg1).$init();
                    return arg1;
                case 65:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewSpline$TranslationXset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$TranslationXset) arg1).$init();
                    return arg1;
                case 66:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewSpline$RotationYset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$RotationYset) arg1).$init();
                    return arg1;
                case 67:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewSpline$RotationXset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$RotationXset) arg1).$init();
                    return arg1;
            }
        }
    }
}
