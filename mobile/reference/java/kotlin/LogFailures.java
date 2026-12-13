package kotlin;

import p407m3.C9583c;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;

/* JADX INFO: renamed from: C3.c, reason: use source file name */
/* JADX INFO: compiled from: LogFailures.kt */
/* JADX INFO: loaded from: classes2.dex */
@p568kotlin.Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0002\u0005\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\u000b"}, m34209d2 = {"LC3/c;", "", "<init>", "()V", "LC3/c$a;", "a", "()LC3/c$a;", "Lm3/c;", "Lm3/c;", "taken", "b", "logging_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LogFailures {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C9583c taken = new C9583c(0);

    /* JADX INFO: renamed from: C3.c$a */
    /* JADX INFO: compiled from: LogFailures.kt */
    @p568kotlin.Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"LC3/c$a;", "", "<init>", "(Ljava/lang/String;I)V", "WRITE", "NOTICE", "NONE", "logging_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a {
        WRITE,
        NOTICE,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m1151a() {
        if (this.taken.m34996a() > 3) {
            return a.NONE;
        }
        int iM34997b = this.taken.m34997b();
        if (iM34997b < 3) {
            return a.WRITE;
        }
        return iM34997b == 3 ? a.NOTICE : a.NONE;
    }
}
