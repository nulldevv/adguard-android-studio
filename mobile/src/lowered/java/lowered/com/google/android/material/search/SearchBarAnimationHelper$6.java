package lowered.com.google.android.material.search;

/** com.google.android.material.search.SearchBarAnimationHelper$6 */
public final class SearchBarAnimationHelper$6 {
    /** Lcom/google/android/material/search/SearchBarAnimationHelper; */
    public Object this$0;
    /** Lcom/google/android/material/search/SearchBar; */
    public Object val$searchBar;

    /** <init>(Lcom/google/android/material/search/SearchBarAnimationHelper;Lcom/google/android/material/search/SearchBar;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.search.SearchBarAnimationHelper$6) self).this$0 = arg1;
        ((api.com.google.android.material.search.SearchBarAnimationHelper$6) self).val$searchBar = arg2;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.com.google.android.material.search.SearchBarAnimationHelper$6) self).val$searchBar;
        i0 = 0;
        o0 = null;
        ((api.android.view.View) arg1).setVisibility(i0);
        arg1 = ((api.com.google.android.material.search.SearchBarAnimationHelper$6) self).this$0;
        api.com.google.android.material.search.SearchBarAnimationHelper.access$302(arg1, i0);
        return;
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.search.SearchBarAnimationHelper$6) self).val$searchBar;
        ((api.com.google.android.material.search.SearchBar) arg1).stopOnLoadAnimation();
        return;
    }
}
