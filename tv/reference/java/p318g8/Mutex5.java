package p318g8;

import p267c8.Symbol;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: g8.c, reason: use source file name */
/* JADX INFO: compiled from: Mutex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\n"}, m19802d2 = {"", "locked", "Lg8/a;", "a", "(Z)Lg8/a;", "Lc8/F;", "Lc8/F;", "NO_OWNER", "b", "ON_LOCK_ALREADY_LOCKED_BY_OWNER", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Mutex5 {

    /* JADX INFO: renamed from: a */
    public static final Symbol f13606a = new Symbol("NO_OWNER");

    /* JADX INFO: renamed from: b */
    public static final Symbol f13607b = new Symbol("ALREADY_LOCKED_BY_OWNER");

    /* JADX INFO: renamed from: a */
    public static final Mutex3 m15225a(boolean z9) {
        return new Mutex4(z9);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Mutex3 m15226b(boolean z9, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            z9 = false;
        }
        return m15225a(z9);
    }
}
