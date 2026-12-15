package androidx.concurrent.futures;

import androidx.concurrent.futures.CallbackToFutureAdapter$Completer;
import androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture;

/** CallbackToFutureAdapter.java */
class CallbackToFutureAdapter$SafeFuture$1 extends AbstractResolvableFuture {
    final CallbackToFutureAdapter$SafeFuture this$0;

    public CallbackToFutureAdapter$SafeFuture$1(CallbackToFutureAdapter$SafeFuture this$0) {
        this.this$0 = this$0;
    }

    public String pendingToString() {
        CallbackToFutureAdapter$Completer completer = (CallbackToFutureAdapter$Completer)this.this$0.completerWeakReference.get();
        if (completer == null) {
            return "Completer object has been garbage collected, future will fail soon";
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("tag=[");
            builder.append(completer.tag);
            builder.append("]");
            return builder.toString();
        }
    }
}
