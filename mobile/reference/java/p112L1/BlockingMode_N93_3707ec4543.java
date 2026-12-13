package p112L1;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: L1.b, reason: use source file name */
/* JADX INFO: compiled from: BlockingMode_N93_3707ec4543.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m34209d2 = {"LL1/b;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "REFUSED", "NXDOMAIN", "ADDRESS", "UNSPECIFIED_ADDRESS", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum BlockingMode_N93_3707ec4543 {
    REFUSED(4),
    NXDOMAIN(1),
    ADDRESS(2),
    UNSPECIFIED_ADDRESS(5);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    private final int code;

    BlockingMode_N93_3707ec4543(int i10) {
        this.code = i10;
    }

    public static EnumEntries<BlockingMode_N93_3707ec4543> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
