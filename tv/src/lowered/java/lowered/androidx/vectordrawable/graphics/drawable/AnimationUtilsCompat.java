package lowered.androidx.vectordrawable.graphics.drawable;

/** AnimationUtilsCompat.java (androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat) */
public final class AnimationUtilsCompat {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createInterpolatorFromXml(Landroid/content/Context;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;)Landroid/view/animation/Interpolator; */
    public static Object createInterpolatorFromXml(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.org.xmlpull.v1.XmlPullParser) arg4).getDepth();
                    iA2 = 0;
                    arg3 = null;
                case 1:
                    i0 = ((api.org.xmlpull.v1.XmlPullParser) arg4).next();
                    i1 = 3;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    i1 = ((api.org.xmlpull.v1.XmlPullParser) arg4).getDepth();
                    if (i1 <= iA1) { block = 28; continue; }
                case 3:
                    i1 = 1;
                    if (i0 == i1) { block = 28; continue; }
                case 4:
                    i1 = 2;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    arg3 = api.android.util.Xml.asAttributeSet(arg4);
                    o0 = ((api.org.xmlpull.v1.XmlPullParser) arg4).getName();
                    o1 = "linearInterpolator";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    arg3 = api.android.view.animation.LinearInterpolator.$allocate();
                    ((api.android.view.animation.LinearInterpolator) arg3).$init();
                    block = 1; continue;
                case 8:
                    o1 = "accelerateInterpolator";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o0 = api.android.view.animation.AccelerateInterpolator.$allocate();
                    ((api.android.view.animation.AccelerateInterpolator) o0).$init(arg1, arg3);
                case 10:
                    arg3 = o0;
                    block = 1; continue;
                case 11:
                    o1 = "decelerateInterpolator";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o0 = api.android.view.animation.DecelerateInterpolator.$allocate();
                    ((api.android.view.animation.DecelerateInterpolator) o0).$init(arg1, arg3);
                    block = 10; continue;
                case 13:
                    o1 = "accelerateDecelerateInterpolator";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    arg3 = api.android.view.animation.AccelerateDecelerateInterpolator.$allocate();
                    ((api.android.view.animation.AccelerateDecelerateInterpolator) arg3).$init();
                    block = 1; continue;
                case 15:
                    o1 = "cycleInterpolator";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    o0 = api.android.view.animation.CycleInterpolator.$allocate();
                    ((api.android.view.animation.CycleInterpolator) o0).$init(arg1, arg3);
                    block = 10; continue;
                case 17:
                    o1 = "anticipateInterpolator";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    o0 = api.android.view.animation.AnticipateInterpolator.$allocate();
                    ((api.android.view.animation.AnticipateInterpolator) o0).$init(arg1, arg3);
                    block = 10; continue;
                case 19:
                    o1 = "overshootInterpolator";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    o0 = api.android.view.animation.OvershootInterpolator.$allocate();
                    ((api.android.view.animation.OvershootInterpolator) o0).$init(arg1, arg3);
                    block = 10; continue;
                case 21:
                    o1 = "anticipateOvershootInterpolator";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    o0 = api.android.view.animation.AnticipateOvershootInterpolator.$allocate();
                    ((api.android.view.animation.AnticipateOvershootInterpolator) o0).$init(arg1, arg3);
                    block = 10; continue;
                case 23:
                    o1 = "bounceInterpolator";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 == 0) { block = 25; continue; }
                case 24:
                    arg3 = api.android.view.animation.BounceInterpolator.$allocate();
                    ((api.android.view.animation.BounceInterpolator) arg3).$init();
                    block = 1; continue;
                case 25:
                    o1 = "pathInterpolator";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    o0 = api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat.$allocate();
                    ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) o0).$init(arg1, arg3, arg4);
                    block = 10; continue;
                case 27:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Unknown interpolator name: ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = ((api.org.xmlpull.v1.XmlPullParser) arg4).getName();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.RuntimeException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 28:
                    return arg3;
            }
        }
    }

    /** loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator; */
    public static Object loadInterpolator(Object arg1, int arg2) throws Throwable {
        arg1 = api.android.view.animation.AnimationUtils.loadInterpolator(arg1, arg2);
        return arg1;
    }
}
