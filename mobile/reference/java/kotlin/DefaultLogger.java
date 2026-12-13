package kotlin;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C3.b, reason: use source file name */
/* JADX INFO: compiled from: DefaultLogger.kt */
/* JADX INFO: loaded from: classes2.dex */
@p568kotlin.Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\nJ!\u0010\r\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\nJ!\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"LC3/b;", "LC3/u;", "", "label", "<init>", "(Ljava/lang/String;)V", "message", "callerThreadName", "Le7/E;", "p", "(Ljava/lang/String;Ljava/lang/String;)V", "h", "q", IntegerTokenConverter.CONVERTER_KEY, "l", "a", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "logging_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DefaultLogger implements ThreadNameAwareLogger {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String label;

    public DefaultLogger(String label) {
        Intrinsics3.m34267g(label, "label");
        this.label = label;
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: a */
    public void mo1120a(String str) {
        ThreadNameAwareLogger.a.m1247f(this, str);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: b */
    public void mo1121b(String str, Throwable th) {
        ThreadNameAwareLogger.a.m1248g(this, str, th);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: c */
    public boolean mo1122c() {
        return ThreadNameAwareLogger.a.m1255n(this);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: d */
    public void mo1123d(InterfaceC10177a<String> interfaceC10177a) {
        ThreadNameAwareLogger.a.m1244c(this, interfaceC10177a);
    }

    @Override // kotlin.Logger2
    public void debug(String str) {
        ThreadNameAwareLogger.a.m1242a(this, str);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: e */
    public void mo1124e(InterfaceC10177a<String> interfaceC10177a) {
        ThreadNameAwareLogger.a.m1249h(this, interfaceC10177a);
    }

    @Override // kotlin.Logger2
    public void error(String str) {
        ThreadNameAwareLogger.a.m1245d(this, str);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: f, reason: from getter */
    public String getLabel() {
        return this.label;
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: g */
    public void mo1126g(Throwable th, InterfaceC10177a<String> interfaceC10177a) {
        ThreadNameAwareLogger.a.m1253l(this, th, interfaceC10177a);
    }

    @Override // kotlin.ThreadNameAwareLogger
    /* JADX INFO: renamed from: h */
    public void mo1146h(String message, String callerThreadName) {
        Intrinsics3.m34267g(message, "message");
        LoggerManager.f758a.m1231p(getLabel(), message, callerThreadName);
    }

    @Override // kotlin.ThreadNameAwareLogger
    /* JADX INFO: renamed from: i */
    public void mo1147i(String message, String callerThreadName) {
        Intrinsics3.m34267g(message, "message");
        LoggerManager.f758a.m1220e(getLabel(), message, callerThreadName);
    }

    @Override // kotlin.Logger2
    public void info(String str) {
        ThreadNameAwareLogger.a.m1250i(this, str);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: j */
    public void mo1127j(String str) {
        ThreadNameAwareLogger.a.m1252k(this, str);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: k */
    public void mo1128k(InterfaceC10177a<String> interfaceC10177a) {
        ThreadNameAwareLogger.a.m1266y(this, interfaceC10177a);
    }

    @Override // kotlin.ThreadNameAwareLogger
    /* JADX INFO: renamed from: l */
    public void mo1148l(String message, String callerThreadName) {
        Intrinsics3.m34267g(message, "message");
        LoggerManager.f758a.m1230o(getLabel(), message, callerThreadName);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: m */
    public void mo1129m(String str, Throwable th) {
        ThreadNameAwareLogger.a.m1265x(this, str, th);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: n */
    public void mo1130n(String str) {
        ThreadNameAwareLogger.a.m1264w(this, str);
    }

    @Override // kotlin.Logger2
    /* JADX INFO: renamed from: o */
    public void mo1131o(InterfaceC10177a<String> interfaceC10177a) {
        ThreadNameAwareLogger.a.m1254m(this, interfaceC10177a);
    }

    @Override // kotlin.ThreadNameAwareLogger
    /* JADX INFO: renamed from: p */
    public void mo1149p(String message, String callerThreadName) {
        Intrinsics3.m34267g(message, "message");
        LoggerManager.f758a.m1222g(getLabel(), message, callerThreadName);
    }

    @Override // kotlin.ThreadNameAwareLogger
    /* JADX INFO: renamed from: q */
    public void mo1150q(String message, String callerThreadName) {
        Intrinsics3.m34267g(message, "message");
        LoggerManager.f758a.m1221f(getLabel(), message, callerThreadName);
    }

    @Override // kotlin.Logger2
    public void trace(String str) {
        ThreadNameAwareLogger.a.m1261t(this, str);
    }

    @Override // kotlin.Logger2
    public void warn(String str) {
        ThreadNameAwareLogger.a.m1262u(this, str);
    }

    @Override // kotlin.Logger2
    public void debug(String str, Throwable th) {
        ThreadNameAwareLogger.a.m1243b(this, str, th);
    }

    @Override // kotlin.Logger2
    public void error(String str, Throwable th) {
        ThreadNameAwareLogger.a.m1246e(this, str, th);
    }

    @Override // kotlin.Logger2
    public void info(String str, Throwable th) {
        ThreadNameAwareLogger.a.m1251j(this, str, th);
    }

    @Override // kotlin.Logger2
    public void warn(String str, Throwable th) {
        ThreadNameAwareLogger.a.m1263v(this, str, th);
    }
}
