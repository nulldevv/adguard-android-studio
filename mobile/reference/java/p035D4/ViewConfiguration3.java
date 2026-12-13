package p035D4;

import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D4.s, reason: use source file name */
/* JADX INFO: compiled from: ViewConfiguration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\fR\"\u0010\u001c\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u0017\u0010\u001b¨\u0006\u001d"}, m34209d2 = {"LD4/s;", "Ly4/d;", "D", "", "", "layoutId", "<init>", "(I)V", "LD4/i;", "listener", "Le7/E;", "a", "(LD4/i;)V", "LD4/r;", "b", "()LD4/r;", "I", "LD4/i;", "getConfigViewListener", "()LD4/i;", "setConfigViewListener", "configViewListener", "", "c", "Z", "getScrollable", "()Z", "(Z)V", "scrollable", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ViewConfiguration3<D extends DialogInterface<D>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int layoutId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ViewConfiguration<D> configViewListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean scrollable;

    public ViewConfiguration3(int i10) {
        this.layoutId = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m1806a(ViewConfiguration<D> listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.configViewListener = listener;
    }

    /* JADX INFO: renamed from: b */
    public final ViewConfiguration2<D> m1807b() {
        return new ViewConfiguration2<>(this.layoutId, this.configViewListener, this.scrollable);
    }

    /* JADX INFO: renamed from: c */
    public final void m1808c(boolean z9) {
        this.scrollable = z9;
    }
}
