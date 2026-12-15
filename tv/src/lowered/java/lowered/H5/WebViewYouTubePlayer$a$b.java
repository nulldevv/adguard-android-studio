package lowered.H5;

/** WebViewYouTubePlayer.kt (H5.c$a$b) */
public final class WebViewYouTubePlayer$a$b {
    /** LH5/c; */
    public Object e;

    /** <init>(LH5/c;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.H5.WebViewYouTubePlayer$a$b) self).e = arg1;
        ((api.android.widget.FrameLayout) self).$init(arg2);
        return;
    }

    /** dispatchWindowFocusChanged(Z)V */
    public static void dispatchWindowFocusChanged(Object self, int hasFocus) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H5.WebViewYouTubePlayer$a$b) self).e;
                    i0 = ((api.H5.WebViewYouTubePlayer$c) o0).isBackgroundPlaybackEnabled();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    if (hasFocus != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    ((api.android.view.View) self).$parent$dispatchWindowFocusChanged(hasFocus);
                    return;
            }
        }
    }

    /** dispatchWindowVisibilityChanged(I)V */
    public static void dispatchWindowVisibilityChanged(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H5.WebViewYouTubePlayer$a$b) self).e;
                    i0 = ((api.H5.WebViewYouTubePlayer$c) o0).isBackgroundPlaybackEnabled();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = 8;
                    if (visibility == i0) { block = 3; continue; }
                case 2:
                    i0 = 4;
                    if (visibility != i0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.android.view.View) self).$parent$dispatchWindowVisibilityChanged(visibility);
                    return;
            }
        }
    }
}
