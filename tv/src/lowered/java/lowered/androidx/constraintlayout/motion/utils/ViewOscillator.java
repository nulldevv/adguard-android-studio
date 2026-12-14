package lowered.androidx.constraintlayout.motion.utils;

/** androidx.constraintlayout.motion.utils.ViewOscillator */
public abstract class ViewOscillator {
    public static final String TAG = "ViewOscillator";

    /** setProperty(Landroid/view/View;F)V */
    public abstract void setProperty(Object arg1, float arg2);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) self).$init();
        return;
    }

    /** makeSpline(Ljava/lang/String;)Landroidx/constraintlayout/motion/utils/ViewOscillator; */
    public static Object makeSpline(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "CUSTOM";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewOscillator$CustomSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$CustomSet) arg1).$init();
                    return arg1;
                case 2:
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = -1;
                    switch (i0) {
                        case -1249320806: block = 43; continue;
                        case -1249320805: block = 40; continue;
                        case -1225497657: block = 37; continue;
                        case -1225497656: block = 34; continue;
                        case -1225497655: block = 31; continue;
                        case -1001078227: block = 28; continue;
                        case -908189618: block = 25; continue;
                        case -908189617: block = 22; continue;
                        case -797520672: block = 19; continue;
                        case -40300674: block = 16; continue;
                        case -4379043: block = 13; continue;
                        case 37232917: block = 10; continue;
                        case 92909918: block = 7; continue;
                        case 156108012: block = 4; continue;
                    }
                case 3:
                    block = 46; continue;
                case 4:
                    o0 = "waveOffset";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 6; continue; }
                case 5:
                    block = 46; continue;
                case 6:
                    i1 = 13;
                    block = 46; continue;
                case 7:
                    o0 = "alpha";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 9; continue; }
                case 8:
                    block = 46; continue;
                case 9:
                    i1 = 12;
                    block = 46; continue;
                case 10:
                    o0 = "transitionPathRotate";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 12; continue; }
                case 11:
                    block = 46; continue;
                case 12:
                    i1 = 11;
                    block = 46; continue;
                case 13:
                    o0 = "elevation";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 15; continue; }
                case 14:
                    block = 46; continue;
                case 15:
                    i1 = 10;
                    block = 46; continue;
                case 16:
                    o0 = "rotation";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 18; continue; }
                case 17:
                    block = 46; continue;
                case 18:
                    i1 = 9;
                    block = 46; continue;
                case 19:
                    o0 = "waveVariesBy";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 21; continue; }
                case 20:
                    block = 46; continue;
                case 21:
                    i1 = 8;
                    block = 46; continue;
                case 22:
                    o0 = "scaleY";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 24; continue; }
                case 23:
                    block = 46; continue;
                case 24:
                    i1 = 7;
                    block = 46; continue;
                case 25:
                    o0 = "scaleX";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 27; continue; }
                case 26:
                    block = 46; continue;
                case 27:
                    i1 = 6;
                    block = 46; continue;
                case 28:
                    o0 = "progress";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 30; continue; }
                case 29:
                    block = 46; continue;
                case 30:
                    i1 = 5;
                    block = 46; continue;
                case 31:
                    o0 = "translationZ";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 33; continue; }
                case 32:
                    block = 46; continue;
                case 33:
                    i1 = 4;
                    block = 46; continue;
                case 34:
                    o0 = "translationY";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 36; continue; }
                case 35:
                    block = 46; continue;
                case 36:
                    i1 = 3;
                    block = 46; continue;
                case 37:
                    o0 = "translationX";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 39; continue; }
                case 38:
                    block = 46; continue;
                case 39:
                    i1 = 2;
                    block = 46; continue;
                case 40:
                    o0 = "rotationY";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 42; continue; }
                case 41:
                    block = 46; continue;
                case 42:
                    i1 = 1;
                    block = 46; continue;
                case 43:
                    o0 = "rotationX";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 != 0) { block = 45; continue; }
                case 44:
                    block = 46; continue;
                case 45:
                    i1 = 0;
                    o1 = null;
                case 46:
                    switch (i1) {
                        case 0: block = 61; continue;
                        case 1: block = 60; continue;
                        case 2: block = 59; continue;
                        case 3: block = 58; continue;
                        case 4: block = 57; continue;
                        case 5: block = 56; continue;
                        case 6: block = 55; continue;
                        case 7: block = 54; continue;
                        case 8: block = 53; continue;
                        case 9: block = 52; continue;
                        case 10: block = 51; continue;
                        case 11: block = 50; continue;
                        case 12: block = 49; continue;
                        case 13: block = 48; continue;
                    }
                case 47:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 48:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewOscillator$AlphaSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$AlphaSet) arg1).$init();
                    return arg1;
                case 49:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewOscillator$AlphaSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$AlphaSet) arg1).$init();
                    return arg1;
                case 50:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewOscillator$PathRotateSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$PathRotateSet) arg1).$init();
                    return arg1;
                case 51:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewOscillator$ElevationSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$ElevationSet) arg1).$init();
                    return arg1;
                case 52:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewOscillator$RotationSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$RotationSet) arg1).$init();
                    return arg1;
                case 53:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewOscillator$AlphaSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$AlphaSet) arg1).$init();
                    return arg1;
                case 54:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewOscillator$ScaleYset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$ScaleYset) arg1).$init();
                    return arg1;
                case 55:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewOscillator$ScaleXset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$ScaleXset) arg1).$init();
                    return arg1;
                case 56:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewOscillator$ProgressSet.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$ProgressSet) arg1).$init();
                    return arg1;
                case 57:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewOscillator$TranslationZset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$TranslationZset) arg1).$init();
                    return arg1;
                case 58:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewOscillator$TranslationYset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$TranslationYset) arg1).$init();
                    return arg1;
                case 59:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewOscillator$TranslationXset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$TranslationXset) arg1).$init();
                    return arg1;
                case 60:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewOscillator$RotationYset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$RotationYset) arg1).$init();
                    return arg1;
                case 61:
                    arg1 = api.androidx.constraintlayout.motion.utils.ViewOscillator$RotationXset.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$RotationXset) arg1).$init();
                    return arg1;
            }
        }
    }
}
