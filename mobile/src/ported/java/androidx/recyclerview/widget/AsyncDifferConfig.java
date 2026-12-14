package androidx.recyclerview.widget;

/** AsyncDifferConfig.java */
public final class AsyncDifferConfig {
    private final java.util.concurrent.Executor mBackgroundThreadExecutor;
    private final androidx.recyclerview.widget.DiffUtil$ItemCallback mDiffCallback;
    private final java.util.concurrent.Executor mMainThreadExecutor;

    public AsyncDifferConfig(java.util.concurrent.Executor executor, java.util.concurrent.Executor executor2, androidx.recyclerview.widget.DiffUtil$ItemCallback itemCallback) {
        this.mMainThreadExecutor = executor;
        this.mBackgroundThreadExecutor = executor2;
        this.mDiffCallback = itemCallback;
    }

    public java.util.concurrent.Executor getBackgroundThreadExecutor() {
        return this.mBackgroundThreadExecutor;
    }

    public androidx.recyclerview.widget.DiffUtil$ItemCallback getDiffCallback() {
        return this.mDiffCallback;
    }

    public java.util.concurrent.Executor getMainThreadExecutor() {
        return this.mMainThreadExecutor;
    }
}
