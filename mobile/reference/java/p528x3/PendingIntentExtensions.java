package p528x3;

import androidx.core.view.accessibility.AccessibilityEventCompat;
import p385k3.AndroidVersion;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: x3.t, reason: use source file name */
/* JADX INFO: compiled from: PendingIntentExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"", "a", "(I)I", "", "b", "(I)Z", "flag", "c", "(II)Z", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class PendingIntentExtensions {
    /* JADX INFO: renamed from: a */
    public static final int m39833a(int i10) {
        return !m39834b(i10) ? i10 | AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : i10;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m39834b(int i10) {
        if (AndroidVersion.f36465a.m33751h()) {
            return m39835c(i10, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) || m39835c(i10, 33554432);
        }
        return m39835c(i10, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m39835c(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
