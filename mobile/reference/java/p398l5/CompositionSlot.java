package p398l5;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: l5.a, reason: use source file name */
/* JADX INFO: compiled from: CompositionSlot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m34209d2 = {"Ll5/a;", "", "<init>", "(Ljava/lang/String;I)V", "to", "Ll5/d;", "swapTiming", "(Ll5/a;)Ll5/d;", "Default", "Pause", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum CompositionSlot {
    Default,
    Pause;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    public static EnumEntries<CompositionSlot> getEntries() {
        return $ENTRIES;
    }

    public final SwapTiming swapTiming(CompositionSlot to) {
        Intrinsics3.m34267g(to, "to");
        if (this == to) {
            return SwapTiming.None;
        }
        return to != Default ? SwapTiming.Now : SwapTiming.Deferred;
    }
}
