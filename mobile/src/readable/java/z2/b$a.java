package z2;

import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback;

/** SerialSnackHandler.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"},
    d2 = {"z2/b$a", "Lcom/google/android/material/snackbar/BaseTransientBottomBar$BaseCallback;", "Lcom/google/android/material/snackbar/Snackbar;", "transientBottomBar", "", "event", "Le7/E;", "onDismissed", "(Lcom/google/android/material/snackbar/Snackbar;I)V", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class b$a extends BaseTransientBottomBar$BaseCallback {
    public final b a;

    public b$a(b value) {
        this.a = value;
    }

    public void onDismissed(Snackbar snackbar, int number) {
        super.onDismissed(snackbar, number);
        if (number == 0) {
            a value = b.a(this.a);
            if (value != null) {
                t7.a value2 = value.b();
                if (value2 != null) {
                    value2.invoke();
                }
            }
        }
    }

    public void onDismissed(Object value, int number) {
        this.onDismissed((Snackbar)value, number);
    }
}
