package lowered.androidx.appcompat.view;

/** androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1 */
public final class ViewPropertyAnimatorCompatSet$1 {
    public int mProxyEndCount;
    public boolean mProxyStarted;
    /** Landroidx/appcompat/view/ViewPropertyAnimatorCompatSet; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/view/ViewPropertyAnimatorCompatSet;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1) self).this$0 = arg1;
        ((api.androidx.core.view.ViewPropertyAnimatorListenerAdapter) self).$init();
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1) self).mProxyStarted = iA1;
        ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1) self).mProxyEndCount = iA1;
        return;
    }

    /** onAnimationEnd(Landroid/view/View;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1) self).mProxyEndCount;
                    iA1 = iA1 + 1;
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1) self).mProxyEndCount = iA1;
                    o0 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1) self).this$0;
                    o0 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) o0).mAnimators;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (iA1 != i0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1) self).this$0;
                    arg1 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) arg1).mListener;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.view.ViewPropertyAnimatorListener) arg1).onAnimationEnd(o0);
                case 3:
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1) self).onEnd();
                case 4:
                    return;
            }
        }
    }

    /** onAnimationStart(Landroid/view/View;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1) self).mProxyStarted;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA1 = 1;
                    ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1) self).mProxyStarted = iA1;
                    arg1 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1) self).this$0;
                    arg1 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) arg1).mListener;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.view.ViewPropertyAnimatorListener) arg1).onAnimationStart(o0);
                case 4:
                    return;
            }
        }
    }

    /** onEnd()V */
    public static void onEnd(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1) self).mProxyEndCount = i0;
        ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1) self).mProxyStarted = i0;
        o0 = ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1) self).this$0;
        ((api.androidx.appcompat.view.ViewPropertyAnimatorCompatSet) o0).onAnimationsEnded();
        return;
    }
}
