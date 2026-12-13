package p438s8;

import java.util.Queue;
import p428r8.Logger4;
import p428r8.Marker2;
import p448t8.SubstituteLogger;

/* JADX INFO: renamed from: s8.a, reason: use source file name */
/* JADX INFO: compiled from: EventRecodingLogger.java */
/* JADX INFO: loaded from: classes3.dex */
public class EventRecodingLogger implements Logger4 {

    /* JADX INFO: renamed from: e */
    public String f20375e;

    /* JADX INFO: renamed from: i */
    public SubstituteLogger f20376i;

    /* JADX INFO: renamed from: j */
    public Queue<SubstituteLoggingEvent> f20377j;

    public EventRecodingLogger(SubstituteLogger substituteLogger, Queue<SubstituteLoggingEvent> queue) {
        this.f20376i = substituteLogger;
        this.f20375e = substituteLogger.getName();
        this.f20377j = queue;
    }

    /* JADX INFO: renamed from: a */
    public final void m24244a(Level2 level2, Marker2 marker2, String str, Object[] objArr, Throwable th) {
        SubstituteLoggingEvent substituteLoggingEvent = new SubstituteLoggingEvent();
        substituteLoggingEvent.m24256j(System.currentTimeMillis());
        substituteLoggingEvent.m24249c(level2);
        substituteLoggingEvent.m24250d(this.f20376i);
        substituteLoggingEvent.m24251e(this.f20375e);
        substituteLoggingEvent.m24252f(marker2);
        substituteLoggingEvent.m24253g(str);
        substituteLoggingEvent.m24254h(Thread.currentThread().getName());
        substituteLoggingEvent.m24248b(objArr);
        substituteLoggingEvent.m24255i(th);
        this.f20377j.add(substituteLoggingEvent);
    }

    /* JADX INFO: renamed from: b */
    public final void m24245b(Level2 level2, Marker2 marker2, String str, Throwable th) {
        m24244a(level2, marker2, str, null, th);
    }

    /* JADX INFO: renamed from: c */
    public final void m24246c(Level2 level2, Marker2 marker2, String str, Object obj) {
        m24244a(level2, marker2, str, new Object[]{obj}, null);
    }

    @Override // p428r8.Logger4
    public void debug(String str) {
        m24245b(Level2.DEBUG, null, str, null);
    }

    @Override // p428r8.Logger4
    public void error(String str) {
        m24245b(Level2.ERROR, null, str, null);
    }

    @Override // p428r8.Logger4
    public String getName() {
        return this.f20375e;
    }

    @Override // p428r8.Logger4
    public void info(String str) {
        m24245b(Level2.INFO, null, str, null);
    }

    @Override // p428r8.Logger4
    public void trace(String str) {
        m24245b(Level2.TRACE, null, str, null);
    }

    @Override // p428r8.Logger4
    public void warn(String str) {
        m24245b(Level2.WARN, null, str, null);
    }

    @Override // p428r8.Logger4
    public void debug(String str, Object obj) {
        m24246c(Level2.DEBUG, null, str, obj);
    }

    @Override // p428r8.Logger4
    public void error(String str, Throwable th) {
        m24245b(Level2.ERROR, null, str, th);
    }
}
