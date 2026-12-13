package p159P8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p209U8.Symbol;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.v0 */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006\"\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006\"\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006\"\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0012¨\u0006\u0015"}, m34209d2 = {"", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "h", "LU8/F;", "a", "LU8/F;", "COMPLETING_ALREADY", "b", "COMPLETING_WAITING_CHILDREN", "c", "COMPLETING_RETRY", DateTokenConverter.CONVERTER_KEY, "TOO_LATE_TO_CANCEL", "e", "SEALED", "LP8/W;", "f", "LP8/W;", "EMPTY_NEW", "EMPTY_ACTIVE", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class C1779v0 {

    /* JADX INFO: renamed from: a */
    public static final Symbol f8547a = new Symbol("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b */
    public static final Symbol f8548b = new Symbol("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c */
    public static final Symbol f8549c = new Symbol("COMPLETING_RETRY");

    /* JADX INFO: renamed from: d */
    public static final Symbol f8550d = new Symbol("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e */
    public static final Symbol f8551e = new Symbol("SEALED");

    /* JADX INFO: renamed from: f */
    public static final C1732W f8552f = new C1732W(false);

    /* JADX INFO: renamed from: g */
    public static final C1732W f8553g = new C1732W(true);

    /* JADX INFO: renamed from: g */
    public static final Object m10099g(Object obj) {
        return obj instanceof InterfaceC1753i0 ? new C1755j0((InterfaceC1753i0) obj) : obj;
    }

    /* JADX INFO: renamed from: h */
    public static final Object m10100h(Object obj) {
        InterfaceC1753i0 interfaceC1753i0;
        C1755j0 c1755j0 = obj instanceof C1755j0 ? (C1755j0) obj : null;
        return (c1755j0 == null || (interfaceC1753i0 = c1755j0.state) == null) ? obj : interfaceC1753i0;
    }
}
