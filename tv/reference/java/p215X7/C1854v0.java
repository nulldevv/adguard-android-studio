package p215X7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p267c8.Symbol;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.v0 */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006\"\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006\"\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006\"\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0012¨\u0006\u0015"}, m19802d2 = {"", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "h", "Lc8/F;", "a", "Lc8/F;", "COMPLETING_ALREADY", "b", "COMPLETING_WAITING_CHILDREN", "c", "COMPLETING_RETRY", DateTokenConverter.CONVERTER_KEY, "TOO_LATE_TO_CANCEL", "e", "SEALED", "LX7/W;", "f", "LX7/W;", "EMPTY_NEW", "EMPTY_ACTIVE", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class C1854v0 {

    /* JADX INFO: renamed from: a */
    public static final Symbol f6494a = new Symbol("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b */
    public static final Symbol f6495b = new Symbol("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c */
    public static final Symbol f6496c = new Symbol("COMPLETING_RETRY");

    /* JADX INFO: renamed from: d */
    public static final Symbol f6497d = new Symbol("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e */
    public static final Symbol f6498e = new Symbol("SEALED");

    /* JADX INFO: renamed from: f */
    public static final C1807W f6499f = new C1807W(false);

    /* JADX INFO: renamed from: g */
    public static final C1807W f6500g = new C1807W(true);

    /* JADX INFO: renamed from: g */
    public static final Object m8088g(Object obj) {
        return obj instanceof InterfaceC1828i0 ? new C1830j0((InterfaceC1828i0) obj) : obj;
    }

    /* JADX INFO: renamed from: h */
    public static final Object m8089h(Object obj) {
        InterfaceC1828i0 interfaceC1828i0;
        C1830j0 c1830j0 = obj instanceof C1830j0 ? (C1830j0) obj : null;
        return (c1830j0 == null || (interfaceC1828i0 = c1830j0.state) == null) ? obj : interfaceC1828i0;
    }
}
