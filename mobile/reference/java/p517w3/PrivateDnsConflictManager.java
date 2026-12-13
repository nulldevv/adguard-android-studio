package p517w3;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: w3.f, reason: use source file name */
/* JADX INFO: compiled from: PrivateDnsConflictManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lw3/f;", "", "", "ignoreAppState", "Lw3/c;", "a", "(Z)Lw3/c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface PrivateDnsConflictManager {

    /* JADX INFO: renamed from: w3.f$a */
    /* JADX INFO: compiled from: PrivateDnsConflictManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ PrivateDnsConflict m39504a(PrivateDnsConflictManager privateDnsConflictManager, boolean z9, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: currentConflict");
            }
            if ((i10 & 1) != 0) {
                z9 = true;
            }
            return privateDnsConflictManager.mo39503a(z9);
        }
    }

    /* JADX INFO: renamed from: a */
    PrivateDnsConflict mo39503a(boolean ignoreAppState);
}
