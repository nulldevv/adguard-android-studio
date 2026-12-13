package p292c5;

import android.os.Handler;
import android.os.Looper;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: c5.c, reason: use source file name */
/* JADX INFO: compiled from: HandlerStoryPlaybackScheduler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0003R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\rR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m34209d2 = {"Lc5/c;", "Lc5/o;", "<init>", "()V", "", "delayMs", "Lkotlin/Function0;", "Le7/E;", "action", "a", "(JLt7/a;)V", "cancel", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "b", "Ljava/lang/Runnable;", "pending", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HandlerStoryPlaybackScheduler implements StoryPlaybackScheduler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Runnable pending;

    /* JADX INFO: renamed from: c */
    public static final void m16172c(HandlerStoryPlaybackScheduler this$0, InterfaceC10177a action) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(action, "$action");
        this$0.pending = null;
        action.invoke();
    }

    @Override // p292c5.StoryPlaybackScheduler
    /* JADX INFO: renamed from: a */
    public void mo16173a(long delayMs, final InterfaceC10177a<Unit> action) {
        Intrinsics3.m34267g(action, "action");
        cancel();
        Runnable runnable = new Runnable() { // from class: c5.b
            @Override // java.lang.Runnable
            public final void run() {
                HandlerStoryPlaybackScheduler.m16172c(this.f14725e, action);
            }
        };
        this.pending = runnable;
        this.handler.postDelayed(runnable, delayMs);
    }

    @Override // p292c5.StoryPlaybackScheduler
    public void cancel() {
        Runnable runnable = this.pending;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        this.pending = null;
    }
}
