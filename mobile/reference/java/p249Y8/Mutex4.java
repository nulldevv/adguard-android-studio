package p249Y8;

import p209U8.Symbol;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Y8.c, reason: use source file name */
/* JADX INFO: compiled from: Mutex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\n"}, m34209d2 = {"", "locked", "LY8/a;", "a", "(Z)LY8/a;", "LU8/F;", "LU8/F;", "NO_OWNER", "b", "ON_LOCK_ALREADY_LOCKED_BY_OWNER", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Mutex4 {

    /* JADX INFO: renamed from: a */
    public static final Symbol f12516a = new Symbol("NO_OWNER");

    /* JADX INFO: renamed from: b */
    public static final Symbol f12517b = new Symbol("ALREADY_LOCKED_BY_OWNER");

    /* JADX INFO: renamed from: a */
    public static final Mutex2 m13921a(boolean z9) {
        return new Mutex3(z9);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Mutex2 m13922b(boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = false;
        }
        return m13921a(z9);
    }
}
