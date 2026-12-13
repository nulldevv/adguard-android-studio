package androidx.core.os;

import android.p271os.OutcomeReceiver;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.widget.ConstraintLayout;
import p378j7.Continuation;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.os.OutcomeReceiverKt, reason: use source file name */
/* JADX INFO: compiled from: OutcomeReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT)
@Metadata(m34208d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"R", "", "E", "Lj7/d;", "Landroid/os/OutcomeReceiver;", "asOutcomeReceiver", "(Lj7/d;)Landroid/os/OutcomeReceiver;", "core-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class OutcomeReceiver3 {
    @RequiresApi(ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT)
    public static final <R, E extends Throwable> OutcomeReceiver asOutcomeReceiver(Continuation<? super R> continuation) {
        return C3191b.m14933a(new ContinuationOutcomeReceiver(continuation));
    }
}
