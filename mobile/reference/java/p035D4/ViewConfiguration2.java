package p035D4;

import androidx.annotation.LayoutRes;
import p539y4.DialogInterface;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: D4.r, reason: use source file name */
/* JADX INFO: compiled from: ViewConfiguration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003B)\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\f\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LD4/r;", "Ly4/d;", "D", "", "", "layoutId", "LD4/i;", "configViewListener", "", "scrollable", "<init>", "(ILD4/i;Z)V", "a", "I", "b", "()I", "LD4/i;", "()LD4/i;", "c", "Z", "()Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ViewConfiguration2<D extends DialogInterface<D>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int layoutId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ViewConfiguration<D> configViewListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean scrollable;

    public ViewConfiguration2(@LayoutRes int i10, ViewConfiguration<D> viewConfiguration, boolean z9) {
        this.layoutId = i10;
        this.configViewListener = viewConfiguration;
        this.scrollable = z9;
    }

    /* JADX INFO: renamed from: a */
    public final ViewConfiguration<D> m1803a() {
        return this.configViewListener;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getLayoutId() {
        return this.layoutId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getScrollable() {
        return this.scrollable;
    }
}
