package p509F2;

import p402p2.C6862c;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: F2.c, reason: use source file name */
/* JADX INFO: compiled from: LogFailures.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0002\u0005\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\u000b"}, m19802d2 = {"LF2/c;", "", "<init>", "()V", "LF2/c$a;", "a", "()LF2/c$a;", "Lp2/c;", "Lp2/c;", "taken", "b", "logging_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LogFailures {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C6862c taken = new C6862c(0);

    /* JADX INFO: renamed from: F2.c$a */
    /* JADX INFO: compiled from: LogFailures.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m19802d2 = {"LF2/c$a;", "", "<init>", "(Ljava/lang/String;I)V", "WRITE", "NOTICE", "NONE", "logging_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum a {
        WRITE,
        NOTICE,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m1519a() {
        if (this.taken.m23014a() > 3) {
            return a.NONE;
        }
        int iM23015b = this.taken.m23015b();
        if (iM23015b < 3) {
            return a.WRITE;
        }
        return iM23015b == 3 ? a.NOTICE : a.NONE;
    }
}
