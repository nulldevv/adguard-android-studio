package androidx.core.view;

import android.view.WindowInsets;
import androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat;
import java.util.List;

/** WindowInsetsAnimationCompat.java */
public abstract class WindowInsetsAnimationCompat$Callback {
    public static final int DISPATCH_MODE_CONTINUE_ON_SUBTREE = 1;
    public static final int DISPATCH_MODE_STOP = 0;
    WindowInsets mDispachedInsets;
    private final int mDispatchMode;

    public WindowInsetsAnimationCompat$Callback(int mDispatchMode) {
        this.mDispatchMode = mDispatchMode;
    }

    public final int getDispatchMode() {
        return this.mDispatchMode;
    }

    public void onEnd(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
    }

    public void onPrepare(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
    }

    public abstract WindowInsetsCompat onProgress(WindowInsetsCompat windowInsetsCompat, List list);

    public WindowInsetsAnimationCompat$BoundsCompat onStart(WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsAnimationCompat$BoundsCompat boundsCompat) {
        return boundsCompat;
    }
}
