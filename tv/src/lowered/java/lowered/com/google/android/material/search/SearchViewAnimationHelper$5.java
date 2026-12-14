package lowered.com.google.android.material.search;

/** com.google.android.material.search.SearchViewAnimationHelper$5 */
public final class SearchViewAnimationHelper$5 {
    /** Lcom/google/android/material/search/SearchViewAnimationHelper; */
    public Object this$0;
    public boolean val$show;

    /** <init>(Lcom/google/android/material/search/SearchViewAnimationHelper;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.search.SearchViewAnimationHelper$5) self).this$0 = arg1;
        ((api.com.google.android.material.search.SearchViewAnimationHelper$5) self).val$show = arg2;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.search.SearchViewAnimationHelper$5) self).this$0;
                    i0 = ((api.com.google.android.material.search.SearchViewAnimationHelper$5) self).val$show;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0x3f800000;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.com.google.android.material.search.SearchViewAnimationHelper.access$200(arg1, Float.intBitsToFloat(i0));
                    iA1 = ((api.com.google.android.material.search.SearchViewAnimationHelper$5) self).val$show;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.google.android.material.search.SearchViewAnimationHelper$5) self).this$0;
                    arg1 = api.com.google.android.material.search.SearchViewAnimationHelper.access$100(arg1);
                    ((api.com.google.android.material.internal.ClippableRoundedCornerLayout) arg1).resetClipBoundsAndCornerRadius();
                case 5:
                    return;
            }
        }
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.search.SearchViewAnimationHelper$5) self).this$0;
                    i0 = ((api.com.google.android.material.search.SearchViewAnimationHelper$5) self).val$show;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = 0x3f800000;
                case 3:
                    api.com.google.android.material.search.SearchViewAnimationHelper.access$200(arg1, Float.intBitsToFloat(i0));
                    return;
            }
        }
    }
}
