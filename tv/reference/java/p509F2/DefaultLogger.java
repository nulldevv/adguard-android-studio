package p509F2;

import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F2.b, reason: use source file name */
/* JADX INFO: compiled from: DefaultLogger.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\nJ!\u0010\r\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\nJ!\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"LF2/b;", "LF2/u;", "", "label", "<init>", "(Ljava/lang/String;)V", "message", "callerThreadName", "Lm6/E;", "m", "(Ljava/lang/String;Ljava/lang/String;)V", "g", "o", "h", "j", "a", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "logging_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DefaultLogger implements ThreadNameAwareLogger {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String label;

    public DefaultLogger(String label) {
        Intrinsics.m19859f(label, "label");
        this.label = label;
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: a */
    public void mo1489a(String str) {
        ThreadNameAwareLogger.a.m1615g(this, str);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: b */
    public void mo1490b(InterfaceC0107a<String> interfaceC0107a) {
        ThreadNameAwareLogger.a.m1614f(this, interfaceC0107a);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: c */
    public void mo1491c(String str, Throwable th) {
        ThreadNameAwareLogger.a.m1616h(this, str, th);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: d */
    public boolean mo1492d() {
        return ThreadNameAwareLogger.a.m1621m(this);
    }

    @Override // p509F2.Logger2
    public void debug(String str) {
        ThreadNameAwareLogger.a.m1610b(this, str);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: e */
    public void mo1493e(InterfaceC0107a<String> interfaceC0107a) {
        ThreadNameAwareLogger.a.m1609a(this, interfaceC0107a);
    }

    @Override // p509F2.Logger2
    public void error(String str) {
        ThreadNameAwareLogger.a.m1612d(this, str);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: f, reason: from getter */
    public String getLabel() {
        return this.label;
    }

    @Override // p509F2.ThreadNameAwareLogger
    /* JADX INFO: renamed from: g */
    public void mo1514g(String message, String callerThreadName) {
        Intrinsics.m19859f(message, "message");
        LoggerManager.f1321a.m1598p(getLabel(), message, callerThreadName);
    }

    @Override // p509F2.ThreadNameAwareLogger
    /* JADX INFO: renamed from: h */
    public void mo1515h(String message, String callerThreadName) {
        Intrinsics.m19859f(message, "message");
        LoggerManager.f1321a.m1587e(getLabel(), message, callerThreadName);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: i */
    public void mo1495i(String str) {
        ThreadNameAwareLogger.a.m1619k(this, str);
    }

    @Override // p509F2.Logger2
    public void info(String str) {
        ThreadNameAwareLogger.a.m1617i(this, str);
    }

    @Override // p509F2.ThreadNameAwareLogger
    /* JADX INFO: renamed from: j */
    public void mo1516j(String message, String callerThreadName) {
        Intrinsics.m19859f(message, "message");
        LoggerManager.f1321a.m1597o(getLabel(), message, callerThreadName);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: k */
    public void mo1496k(InterfaceC0107a<String> interfaceC0107a) {
        ThreadNameAwareLogger.a.m1630v(this, interfaceC0107a);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: l */
    public void mo1497l(String str) {
        ThreadNameAwareLogger.a.m1631w(this, str);
    }

    @Override // p509F2.ThreadNameAwareLogger
    /* JADX INFO: renamed from: m */
    public void mo1517m(String message, String callerThreadName) {
        Intrinsics.m19859f(message, "message");
        LoggerManager.f1321a.m1589g(getLabel(), message, callerThreadName);
    }

    @Override // p509F2.Logger2
    /* JADX INFO: renamed from: n */
    public void mo1498n(Throwable th, InterfaceC0107a<String> interfaceC0107a) {
        ThreadNameAwareLogger.a.m1620l(this, th, interfaceC0107a);
    }

    @Override // p509F2.ThreadNameAwareLogger
    /* JADX INFO: renamed from: o */
    public void mo1518o(String message, String callerThreadName) {
        Intrinsics.m19859f(message, "message");
        LoggerManager.f1321a.m1588f(getLabel(), message, callerThreadName);
    }

    @Override // p509F2.Logger2
    public void trace(String str) {
        ThreadNameAwareLogger.a.m1627s(this, str);
    }

    @Override // p509F2.Logger2
    public void warn(String str) {
        ThreadNameAwareLogger.a.m1628t(this, str);
    }

    @Override // p509F2.Logger2
    public void debug(String str, Throwable th) {
        ThreadNameAwareLogger.a.m1611c(this, str, th);
    }

    @Override // p509F2.Logger2
    public void error(String str, Throwable th) {
        ThreadNameAwareLogger.a.m1613e(this, str, th);
    }

    @Override // p509F2.Logger2
    public void info(String str, Throwable th) {
        ThreadNameAwareLogger.a.m1618j(this, str, th);
    }

    @Override // p509F2.Logger2
    public void warn(String str, Throwable th) {
        ThreadNameAwareLogger.a.m1629u(this, str, th);
    }
}
