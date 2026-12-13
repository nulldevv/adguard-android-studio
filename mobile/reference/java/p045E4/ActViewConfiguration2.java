package p045E4;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E4.e, reason: use source file name */
/* JADX INFO: compiled from: ActViewConfiguration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0012\u0010\u0016¨\u0006\u0018"}, m34209d2 = {"LE4/e;", "", "", "layoutId", "<init>", "(I)V", "LE4/f;", "listener", "Le7/E;", "a", "(LE4/f;)V", "LE4/d;", "b", "()LE4/d;", "I", "LE4/f;", "configActViewListener", "", "c", "Z", "getScrollable", "()Z", "(Z)V", "scrollable", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ActViewConfiguration2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int layoutId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ActViewConfiguration3 configActViewListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean scrollable;

    public ActViewConfiguration2(int i10) {
        this.layoutId = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m2894a(ActViewConfiguration3 listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.configActViewListener = listener;
    }

    /* JADX INFO: renamed from: b */
    public final ActViewConfiguration m2895b() {
        return new ActViewConfiguration(this.layoutId, this.configActViewListener, this.scrollable);
    }

    /* JADX INFO: renamed from: c */
    public final void m2896c(boolean z9) {
        this.scrollable = z9;
    }
}
