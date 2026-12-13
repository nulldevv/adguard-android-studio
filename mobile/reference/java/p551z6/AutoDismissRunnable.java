package p551z6;

import com.skydoves.balloon.Balloon;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z6.d, reason: use source file name */
/* JADX INFO: compiled from: AutoDismissRunnable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Lz6/d;", "Ljava/lang/Runnable;", "Lcom/skydoves/balloon/Balloon;", "balloon", "<init>", "(Lcom/skydoves/balloon/Balloon;)V", "Le7/E;", "run", "()V", "e", "Lcom/skydoves/balloon/Balloon;", "getBalloon", "()Lcom/skydoves/balloon/Balloon;", "balloon_release"}, m34210k = 1, m34211mv = {1, 4, 2})
public final class AutoDismissRunnable implements Runnable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Balloon balloon;

    public AutoDismissRunnable(Balloon balloon) {
        Intrinsics3.m34267g(balloon, "balloon");
        this.balloon = balloon;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.balloon.m25984D();
    }
}
