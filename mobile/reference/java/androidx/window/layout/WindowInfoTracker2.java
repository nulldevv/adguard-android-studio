package androidx.window.layout;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.window.layout.EmptyDecorator, reason: use source file name */
/* JADX INFO: compiled from: WindowInfoTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, m34209d2 = {"Landroidx/window/layout/EmptyDecorator;", "Landroidx/window/layout/WindowInfoTrackerDecorator;", "()V", "decorate", "Landroidx/window/layout/WindowInfoTracker;", "tracker", "window_release"}, m34210k = 1, m34211mv = {1, 6, 0}, m34213xi = 48)
final class WindowInfoTracker2 implements WindowInfoTracker3 {
    public static final WindowInfoTracker2 INSTANCE = new WindowInfoTracker2();

    private WindowInfoTracker2() {
    }

    @Override // androidx.window.layout.WindowInfoTracker3
    public WindowInfoTracker decorate(WindowInfoTracker tracker) {
        Intrinsics3.m34267g(tracker, "tracker");
        return tracker;
    }
}
