package p557N4;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: N4.Z, reason: use source file name */
/* JADX INFO: compiled from: SwipeHandlers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m34209d2 = {"LN4/Z;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Both", "Left", "Right", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum SwipeHandlers2 {
    Both(12),
    Left(4),
    Right(8);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    private final int value;

    SwipeHandlers2(int i10) {
        this.value = i10;
    }

    public static EnumEntries<SwipeHandlers2> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
