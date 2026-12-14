package lowered.com.google.android.material.search;

/** com.google.android.material.search.SearchViewAnimationHelper$3 */
public final class SearchViewAnimationHelper$3 {
    /** Lcom/google/android/material/search/SearchViewAnimationHelper; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/search/SearchViewAnimationHelper;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchViewAnimationHelper$3) self).this$0 = arg1;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.search.SearchViewAnimationHelper$3) self).this$0;
                    arg1 = api.com.google.android.material.search.SearchViewAnimationHelper.access$000(arg1);
                    iA1 = ((api.com.google.android.material.search.SearchView) arg1).isAdjustNothingSoftInputMode();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.search.SearchViewAnimationHelper$3) self).this$0;
                    arg1 = api.com.google.android.material.search.SearchViewAnimationHelper.access$000(arg1);
                    ((api.com.google.android.material.search.SearchView) arg1).requestFocusAndShowKeyboardIfNeeded();
                case 2:
                    arg1 = ((api.com.google.android.material.search.SearchViewAnimationHelper$3) self).this$0;
                    arg1 = api.com.google.android.material.search.SearchViewAnimationHelper.access$000(arg1);
                    o0 = api.com.google.android.material.search.SearchView$TransitionState.SHOWN;
                    ((api.com.google.android.material.search.SearchView) arg1).setTransitionState(o0);
                    return;
            }
        }
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.com.google.android.material.search.SearchViewAnimationHelper$3) self).this$0;
        arg1 = api.com.google.android.material.search.SearchViewAnimationHelper.access$100(arg1);
        i0 = 0;
        o0 = null;
        ((api.android.view.View) arg1).setVisibility(i0);
        arg1 = ((api.com.google.android.material.search.SearchViewAnimationHelper$3) self).this$0;
        arg1 = api.com.google.android.material.search.SearchViewAnimationHelper.access$000(arg1);
        o0 = api.com.google.android.material.search.SearchView$TransitionState.SHOWING;
        ((api.com.google.android.material.search.SearchView) arg1).setTransitionState(o0);
        return;
    }
}
