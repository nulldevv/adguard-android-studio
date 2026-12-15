package androidx.activity;

import android.text.TextUtils;

/** ComponentActivity.java */
class ComponentActivity$5 implements Runnable {
    final ComponentActivity this$0;

    public ComponentActivity$5(ComponentActivity this$0) {
        this.this$0 = this$0;
    }

    public void run() {
        try {
            ComponentActivity.access$001(this.this$0);
        } catch (IllegalStateException illegalStateException) {
            if (!TextUtils.equals(illegalStateException.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw illegalStateException;
            }
        } catch (NullPointerException nullPointerException) {
            if (!TextUtils.equals(
                nullPointerException.getMessage(),
                "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference"
            )) {
                throw nullPointerException;
            }
        }
    }
}
