package p472s2;

import p315e.C7996l;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: s2.x, reason: use source file name */
/* JADX INFO: compiled from: UnlockButtonVariant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m34209d2 = {"Ls2/x;", "", "", "titleRes", "<init>", "(Ljava/lang/String;II)V", "I", "getTitleRes", "()I", "Trial", "Buy", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum UnlockButtonVariant {
    Trial(C7996l.f30074kB),
    Buy(C7996l.f30031jB);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    private final int titleRes;

    UnlockButtonVariant(int i10) {
        this.titleRes = i10;
    }

    public static EnumEntries<UnlockButtonVariant> getEntries() {
        return $ENTRIES;
    }

    public final int getTitleRes() {
        return this.titleRes;
    }
}
