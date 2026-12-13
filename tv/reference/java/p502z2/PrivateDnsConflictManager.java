package p502z2;

import p522kotlin.Metadata;

/* JADX INFO: renamed from: z2.f, reason: use source file name */
/* JADX INFO: compiled from: PrivateDnsConflictManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"Lz2/f;", "", "", "ignoreAppState", "Lz2/c;", "a", "(Z)Lz2/c;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface PrivateDnsConflictManager {

    /* JADX INFO: renamed from: z2.f$a */
    /* JADX INFO: compiled from: PrivateDnsConflictManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ PrivateDnsConflict m26322a(PrivateDnsConflictManager privateDnsConflictManager, boolean z9, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: currentConflict");
            }
            if ((i9 & 1) != 0) {
                z9 = true;
            }
            return privateDnsConflictManager.mo26321a(z9);
        }
    }

    /* JADX INFO: renamed from: a */
    PrivateDnsConflict mo26321a(boolean ignoreAppState);
}
