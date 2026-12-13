package p211X3;

import androidx.core.app.NotificationCompat;
import com.google.android.material.snackbar.Snackbar;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X3.f, reason: use source file name */
/* JADX INFO: compiled from: DismissCallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LX3/f;", "Lcom/google/android/material/snackbar/Snackbar$Callback;", "Lkotlin/Function0;", "Lm6/E;", "payload", "<init>", "(LB6/a;)V", "Lcom/google/android/material/snackbar/Snackbar;", "transientBottomBar", "", NotificationCompat.CATEGORY_EVENT, "onDismissed", "(Lcom/google/android/material/snackbar/Snackbar;I)V", "a", "LB6/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DismissCallback extends Snackbar.Callback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC0107a<Unit> payload;

    public DismissCallback(InterfaceC0107a<Unit> payload) {
        Intrinsics.m19859f(payload, "payload");
        this.payload = payload;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.material.snackbar.Snackbar.Callback, com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
    public void onDismissed(Snackbar transientBottomBar, int event) {
        super.onDismissed(transientBottomBar, event);
        this.payload.invoke();
    }
}
