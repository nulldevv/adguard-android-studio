package p446p9;

import java.util.Queue;
import p435o9.Logger4;
import p435o9.Marker2;
import p457q9.SubstituteLogger;

/* JADX INFO: renamed from: p9.a, reason: use source file name */
/* JADX INFO: compiled from: EventRecodingLogger.java */
/* JADX INFO: loaded from: classes3.dex */
public class EventRecodingLogger implements Logger4 {

    /* JADX INFO: renamed from: e */
    public String f39151e;

    /* JADX INFO: renamed from: i */
    public SubstituteLogger f39152i;

    /* JADX INFO: renamed from: j */
    public Queue<SubstituteLoggingEvent> f39153j;

    public EventRecodingLogger(SubstituteLogger substituteLogger, Queue<SubstituteLoggingEvent> queue) {
        this.f39152i = substituteLogger;
        this.f39151e = substituteLogger.getName();
        this.f39153j = queue;
    }

    /* JADX INFO: renamed from: a */
    public final void m37300a(Level2 level2, Marker2 marker2, String str, Object[] objArr, Throwable th) {
        SubstituteLoggingEvent substituteLoggingEvent = new SubstituteLoggingEvent();
        substituteLoggingEvent.m37312j(System.currentTimeMillis());
        substituteLoggingEvent.m37305c(level2);
        substituteLoggingEvent.m37306d(this.f39152i);
        substituteLoggingEvent.m37307e(this.f39151e);
        substituteLoggingEvent.m37308f(marker2);
        substituteLoggingEvent.m37309g(str);
        substituteLoggingEvent.m37310h(Thread.currentThread().getName());
        substituteLoggingEvent.m37304b(objArr);
        substituteLoggingEvent.m37311i(th);
        this.f39153j.add(substituteLoggingEvent);
    }

    /* JADX INFO: renamed from: b */
    public final void m37301b(Level2 level2, Marker2 marker2, String str, Throwable th) {
        m37300a(level2, marker2, str, null, th);
    }

    /* JADX INFO: renamed from: c */
    public final void m37302c(Level2 level2, Marker2 marker2, String str, Object obj) {
        m37300a(level2, marker2, str, new Object[]{obj}, null);
    }

    @Override // p435o9.Logger4
    public void debug(String str) {
        m37301b(Level2.DEBUG, null, str, null);
    }

    @Override // p435o9.Logger4
    public void error(String str) {
        m37301b(Level2.ERROR, null, str, null);
    }

    @Override // p435o9.Logger4
    public String getName() {
        return this.f39151e;
    }

    @Override // p435o9.Logger4
    public void info(String str) {
        m37301b(Level2.INFO, null, str, null);
    }

    @Override // p435o9.Logger4
    public void trace(String str) {
        m37301b(Level2.TRACE, null, str, null);
    }

    @Override // p435o9.Logger4
    public void warn(String str) {
        m37301b(Level2.WARN, null, str, null);
    }

    @Override // p435o9.Logger4
    public void debug(String str, Object obj) {
        m37302c(Level2.DEBUG, null, str, obj);
    }

    @Override // p435o9.Logger4
    public void error(String str, Throwable th) {
        m37301b(Level2.ERROR, null, str, th);
    }
}
