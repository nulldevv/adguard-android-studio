package p229Z3;

import android.os.Handler;
import android.os.Looper;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: Z3.b, reason: use source file name */
/* JADX INFO: compiled from: HandlerStoryPlaybackScheduler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m19802d2 = {"LZ3/b;", "LZ3/j;", "<init>", "()V", "Lm6/E;", "cancel", "Landroid/os/Handler;", "a", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "b", "Ljava/lang/Runnable;", "pending", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class HandlerStoryPlaybackScheduler implements StoryPlaybackScheduler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Runnable pending;

    @Override // p229Z3.StoryPlaybackScheduler
    public void cancel() {
        Runnable runnable = this.pending;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        this.pending = null;
    }
}
