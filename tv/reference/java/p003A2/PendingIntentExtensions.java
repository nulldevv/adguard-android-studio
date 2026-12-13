package p003A2;

import androidx.core.view.accessibility.AccessibilityEventCompat;
import p382n2.AndroidVersion;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: A2.s, reason: use source file name */
/* JADX INFO: compiled from: PendingIntentExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"", "a", "(I)I", "", "b", "(I)Z", "flag", "c", "(II)Z", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class PendingIntentExtensions {
    /* JADX INFO: renamed from: a */
    public static final int m102a(int i9) {
        return !m103b(i9) ? i9 | AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : i9;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m103b(int i9) {
        if (AndroidVersion.f18740a.m21835h()) {
            return m104c(i9, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) || m104c(i9, 33554432);
        }
        return m104c(i9, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m104c(int i9, int i10) {
        return (i9 & i10) == i10;
    }
}
