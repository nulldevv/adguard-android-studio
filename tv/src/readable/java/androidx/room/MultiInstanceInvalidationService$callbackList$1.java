package androidx.room;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import kotlin.jvm.internal.p;

/** MultiInstanceInvalidationService.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"},
    d2 = {"androidx/room/MultiInstanceInvalidationService$callbackList$1", "Landroid/os/RemoteCallbackList;", "Landroidx/room/IMultiInstanceInvalidationCallback;", "callback", "", "cookie", "Lm6/E;", "onCallbackDied", "(Landroidx/room/IMultiInstanceInvalidationCallback;Ljava/lang/Object;)V", "room-runtime_release"},
    k = 1,
    mv = {1, 7, 1}
)
public final class MultiInstanceInvalidationService$callbackList$1 extends RemoteCallbackList {
    final MultiInstanceInvalidationService this$0;

    public MultiInstanceInvalidationService$callbackList$1(MultiInstanceInvalidationService this$0) {
        this.this$0 = this$0;
    }

    public void onCallbackDied(IInterface iInterface, Object value) {
        this.onCallbackDied((IMultiInstanceInvalidationCallback)iInterface, value);
    }

    public void onCallbackDied(IMultiInstanceInvalidationCallback callback, Object cookie) {
        p.f(callback, "callback");
        p.f(cookie, "cookie");
        this.this$0.getClientNames$room_runtime_release().remove((Integer)cookie);
    }
}
