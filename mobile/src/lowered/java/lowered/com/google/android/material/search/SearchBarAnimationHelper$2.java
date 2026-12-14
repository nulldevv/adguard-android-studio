package lowered.com.google.android.material.search;

/** com.google.android.material.search.SearchBarAnimationHelper$2 */
public final class SearchBarAnimationHelper$2 {
    /** Lcom/google/android/material/search/SearchBarAnimationHelper; */
    public Object this$0;
    /** Landroid/view/View; */
    public Object val$centerView;
    /** Landroid/animation/Animator; */
    public Object val$secondaryViewAnimator;

    /** <init>(Lcom/google/android/material/search/SearchBarAnimationHelper;Landroid/view/View;Landroid/animation/Animator;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.google.android.material.search.SearchBarAnimationHelper$2) self).this$0 = arg1;
        ((api.com.google.android.material.search.SearchBarAnimationHelper$2) self).val$centerView = arg2;
        ((api.com.google.android.material.search.SearchBarAnimationHelper$2) self).val$secondaryViewAnimator = arg3;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        arg1 = ((api.com.google.android.material.search.SearchBarAnimationHelper$2) self).val$centerView;
        i0 = 8;
        ((api.android.view.View) arg1).setVisibility(i0);
        arg1 = ((api.com.google.android.material.search.SearchBarAnimationHelper$2) self).val$secondaryViewAnimator;
        ((api.android.animation.Animator) arg1).start();
        return;
    }
}
