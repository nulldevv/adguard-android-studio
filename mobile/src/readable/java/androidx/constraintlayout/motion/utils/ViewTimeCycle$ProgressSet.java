package androidx.constraintlayout.motion.utils;

import android.view.View;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.motion.widget.MotionLayout;
import io.sentry.android.core.w0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/** ViewTimeCycle.java */
class ViewTimeCycle$ProgressSet extends ViewTimeCycle {
    boolean mNoMethod = false;

    public ViewTimeCycle$ProgressSet() {
    }

    public boolean setProperty(View view, float amount, long number, KeyCache keyCache) {
        if (view instanceof MotionLayout) {
            ((MotionLayout)view).setProgress(this.get(amount, number, view, keyCache));
        } else {
            if (this.mNoMethod) {
                return false;
            }

            Method method;
            try {
                method = view.getClass().getMethod("setProgress", float.class);
            } catch (NoSuchMethodException noSuchMethodException) {
                this.mNoMethod = true;
                method = null;
            }

            if (method != null) {
                try {
                    method.invoke(view, this.get(amount, number, view, keyCache));
                } catch (IllegalAccessException illegalAccessException) {
                    w0.e("ViewTimeCycle", "unable to setProgress", illegalAccessException);
                } catch (InvocationTargetException invocationTargetException) {
                    w0.e("ViewTimeCycle", "unable to setProgress", invocationTargetException);
                }
            }
        }

        return super.mContinue;
    }
}
