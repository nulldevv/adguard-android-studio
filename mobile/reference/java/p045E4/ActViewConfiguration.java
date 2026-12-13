package p045E4;

import androidx.annotation.LayoutRes;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: E4.d, reason: use source file name */
/* JADX INFO: compiled from: ActViewConfiguration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\n\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"LE4/d;", "", "", "layoutId", "LE4/f;", "configActViewListener", "", "scrollable", "<init>", "(ILE4/f;Z)V", "a", "I", "b", "()I", "LE4/f;", "()LE4/f;", "c", "Z", "()Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ActViewConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int layoutId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ActViewConfiguration3 configActViewListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean scrollable;

    public ActViewConfiguration(@LayoutRes int i10, ActViewConfiguration3 actViewConfiguration3, boolean z9) {
        this.layoutId = i10;
        this.configActViewListener = actViewConfiguration3;
        this.scrollable = z9;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ActViewConfiguration3 getConfigActViewListener() {
        return this.configActViewListener;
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
