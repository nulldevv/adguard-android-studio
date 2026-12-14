package androidx.activity;

/** OnBackPressedDispatcher.kt */
final class OnBackPressedDispatcher$OnBackPressedCancellable implements androidx.activity.Cancellable {
    private final androidx.activity.OnBackPressedCallback onBackPressedCallback;
    final androidx.activity.OnBackPressedDispatcher this$0;

    public OnBackPressedDispatcher$OnBackPressedCancellable(androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher, androidx.activity.OnBackPressedCallback onBackPressedCallback) {
        kotlin.jvm.internal.p.g((Object) onBackPressedCallback, "onBackPressedCallback");
        this.this$0 = onBackPressedDispatcher;
        this.onBackPressedCallback = onBackPressedCallback;
    }

    public void cancel() {
        androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher = this.this$0;
        f7.h item = androidx.activity.OnBackPressedDispatcher.access$getOnBackPressedCallbacks$p(onBackPressedDispatcher);
        androidx.activity.OnBackPressedCallback onBackPressedCallback2 = this.onBackPressedCallback;
        item.remove((Object) onBackPressedCallback2);
        androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher2 = this.this$0;
        androidx.activity.OnBackPressedCallback onBackPressedCallback3 = androidx.activity.OnBackPressedDispatcher.access$getInProgressCallback$p(onBackPressedDispatcher2);
        androidx.activity.OnBackPressedCallback onBackPressedCallback4 = this.onBackPressedCallback;
        boolean flag = kotlin.jvm.internal.p.b((Object) onBackPressedCallback3, (Object) onBackPressedCallback4);
        if (!flag) {
            androidx.activity.OnBackPressedCallback onBackPressedCallback5 = this.onBackPressedCallback;
            onBackPressedCallback5.removeCancellable((androidx.activity.Cancellable) this);
            androidx.activity.OnBackPressedCallback onBackPressedCallback6 = this.onBackPressedCallback;
            t7.a item2 = onBackPressedCallback6.getEnabledChangedCallback$activity_release();
            if (item2 == null) {
                androidx.activity.OnBackPressedCallback onBackPressedCallback7 = this.onBackPressedCallback;
                onBackPressedCallback7.setEnabledChangedCallback$activity_release((t7.a) null);
                return;
            }
            item2.invoke();
            androidx.activity.OnBackPressedCallback onBackPressedCallback8 = this.onBackPressedCallback;
            onBackPressedCallback8.setEnabledChangedCallback$activity_release((t7.a) null);
            return;
        }
        androidx.activity.OnBackPressedCallback onBackPressedCallback9 = this.onBackPressedCallback;
        onBackPressedCallback9.handleOnBackCancelled();
        androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher3 = this.this$0;
        androidx.activity.OnBackPressedDispatcher.access$setInProgressCallback$p(onBackPressedDispatcher3, (androidx.activity.OnBackPressedCallback) null);
        androidx.activity.OnBackPressedCallback onBackPressedCallback10 = this.onBackPressedCallback;
        onBackPressedCallback10.removeCancellable((androidx.activity.Cancellable) this);
        androidx.activity.OnBackPressedCallback onBackPressedCallback11 = this.onBackPressedCallback;
        t7.a item3 = onBackPressedCallback11.getEnabledChangedCallback$activity_release();
        if (item3 == null) {
            androidx.activity.OnBackPressedCallback onBackPressedCallback12 = this.onBackPressedCallback;
            onBackPressedCallback12.setEnabledChangedCallback$activity_release((t7.a) null);
            return;
        }
        item3.invoke();
        androidx.activity.OnBackPressedCallback onBackPressedCallback13 = this.onBackPressedCallback;
        onBackPressedCallback13.setEnabledChangedCallback$activity_release((t7.a) null);
    }
}
