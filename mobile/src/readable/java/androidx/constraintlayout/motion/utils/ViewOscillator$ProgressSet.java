package androidx.constraintlayout.motion.utils;

import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import io.sentry.android.core.w0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/** ViewOscillator.java */
class ViewOscillator$ProgressSet extends ViewOscillator {
    boolean mNoMethod = false;

    public ViewOscillator$ProgressSet() {
    }

    public void setProperty(View view, float amount) {
        if (view instanceof MotionLayout) {
            ((MotionLayout)view).setProgress(this.get(amount));
        } else {
            if (this.mNoMethod) {
                return;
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
                    method.invoke(view, this.get(amount));
                } catch (IllegalAccessException illegalAccessException) {
                    w0.e("ViewOscillator", "unable to setProgress", illegalAccessException);
                } catch (InvocationTargetException invocationTargetException) {
                    w0.e("ViewOscillator", "unable to setProgress", invocationTargetException);
                }
            }
        }
    }
}
