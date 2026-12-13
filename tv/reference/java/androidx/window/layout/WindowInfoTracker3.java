package androidx.window.layout;

import androidx.annotation.RestrictTo;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: androidx.window.layout.WindowInfoTrackerDecorator, reason: use source file name */
/* JADX INFO: compiled from: WindowInfoTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H'¨\u0006\u0005"}, m19802d2 = {"Landroidx/window/layout/WindowInfoTrackerDecorator;", "", "decorate", "Landroidx/window/layout/WindowInfoTracker;", "tracker", "window_release"}, m19803k = 1, m19804mv = {1, 6, 0}, m19806xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface WindowInfoTracker3 {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    WindowInfoTracker decorate(WindowInfoTracker tracker);
}
