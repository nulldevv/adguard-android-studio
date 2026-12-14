package lowered.androidx.fragment.app;

/** androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation */
public final class FragmentAnim$EndViewTransitionAnimation {
    public boolean mAnimating;
    /** Landroid/view/View; */
    public Object mChild;
    public boolean mEnded;
    /** Landroid/view/ViewGroup; */
    public Object mParent;
    public boolean mTransitionEnded;

    /** <init>(Landroid/view/animation/Animation;Landroid/view/ViewGroup;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.view.animation.AnimationSet) self).$init(i0);
        i0 = 1;
        ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mAnimating = i0;
        ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mParent = arg2;
        ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mChild = arg3;
        ((api.android.view.animation.AnimationSet) self).addAnimation(arg1);
        ((api.android.view.View) arg2).post(self);
        return;
    }

    /** getTransformation(JLandroid/view/animation/Transformation;)Z */
    public static int getTransformation(Object self, long arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mAnimating = i0;
                    i1 = ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mEnded;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mTransitionEnded;
                    iA1 = iA1 ^ i0;
                    return iA1;
                case 2:
                    iA1 = ((api.android.view.animation.AnimationSet) self).$parent$getTransformation(arg1, arg2);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mEnded = i0;
                    oA1 = ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mParent;
                    api.androidx.core.view.OneShotPreDrawListener.add(oA1, self);
                case 4:
                    return i0;
            }
        }
    }

    /** getTransformation(JLandroid/view/animation/Transformation;F)Z */
    public static int getTransformation$2(Object self, long arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object oA1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mAnimating = i0;
                    i1 = ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mEnded;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mTransitionEnded;
                    iA1 = iA1 ^ i0;
                    return iA1;
                case 2:
                    iA1 = ((api.android.view.animation.Animation) self).$parent$getTransformation(arg1, arg2, Float.intBitsToFloat(bits3));
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mEnded = i0;
                    oA1 = ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mParent;
                    api.androidx.core.view.OneShotPreDrawListener.add(oA1, self);
                case 4:
                    return i0;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mEnded;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mAnimating;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mAnimating = i0;
                    o0 = ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mParent;
                    ((api.android.view.View) o0).post(self);
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mParent;
                    o1 = ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mChild;
                    ((api.android.view.ViewGroup) o0).endViewTransition(o1);
                    i0 = 1;
                    ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) self).mTransitionEnded = i0;
                case 4:
                    return;
            }
        }
    }
}
