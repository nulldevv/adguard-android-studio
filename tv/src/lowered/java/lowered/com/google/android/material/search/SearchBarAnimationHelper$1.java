package lowered.com.google.android.material.search;

/** com.google.android.material.search.SearchBarAnimationHelper$1 */
public final class SearchBarAnimationHelper$1 {
    /** Lcom/google/android/material/search/SearchBarAnimationHelper; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/search/SearchBarAnimationHelper;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchBarAnimationHelper$1) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.com.google.android.material.search.SearchBarAnimationHelper$1) self).this$0;
        o0 = api.com.google.android.material.search.h.$allocate();
        ((api.com.google.android.material.search.h) o0).$init();
        api.com.google.android.material.search.SearchBarAnimationHelper.access$000(arg1, o0);
        return;
    }
}
