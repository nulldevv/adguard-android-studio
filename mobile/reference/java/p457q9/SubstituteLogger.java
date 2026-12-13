package p457q9;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;
import p435o9.Logger4;
import p446p9.EventRecodingLogger;
import p446p9.LoggingEvent2;
import p446p9.SubstituteLoggingEvent;

/* JADX INFO: renamed from: q9.j, reason: use source file name */
/* JADX INFO: compiled from: SubstituteLogger.java */
/* JADX INFO: loaded from: classes3.dex */
public class SubstituteLogger implements Logger4 {

    /* JADX INFO: renamed from: e */
    public final String f39490e;

    /* JADX INFO: renamed from: i */
    public volatile Logger4 f39491i;

    /* JADX INFO: renamed from: j */
    public Boolean f39492j;

    /* JADX INFO: renamed from: k */
    public Method f39493k;

    /* JADX INFO: renamed from: l */
    public EventRecodingLogger f39494l;

    /* JADX INFO: renamed from: m */
    public Queue<SubstituteLoggingEvent> f39495m;

    /* JADX INFO: renamed from: n */
    public final boolean f39496n;

    public SubstituteLogger(String str, Queue<SubstituteLoggingEvent> queue, boolean z9) {
        this.f39490e = str;
        this.f39495m = queue;
        this.f39496n = z9;
    }

    /* JADX INFO: renamed from: a */
    public Logger4 m37677a() {
        if (this.f39491i != null) {
            return this.f39491i;
        }
        return this.f39496n ? NOPLogger.f39488i : m37678b();
    }

    /* JADX INFO: renamed from: b */
    public final Logger4 m37678b() {
        if (this.f39494l == null) {
            this.f39494l = new EventRecodingLogger(this, this.f39495m);
        }
        return this.f39494l;
    }

    /* JADX INFO: renamed from: c */
    public boolean m37679c() {
        Boolean bool = this.f39492j;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f39493k = this.f39491i.getClass().getMethod("log", LoggingEvent2.class);
            this.f39492j = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f39492j = Boolean.FALSE;
        }
        return this.f39492j.booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public boolean m37680d() {
        return this.f39491i instanceof NOPLogger;
    }

    @Override // p435o9.Logger4
    public void debug(String str) {
        m37677a().debug(str);
    }

    /* JADX INFO: renamed from: e */
    public boolean m37681e() {
        return this.f39491i == null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f39490e.equals(((SubstituteLogger) obj).f39490e);
    }

    @Override // p435o9.Logger4
    public void error(String str) {
        m37677a().error(str);
    }

    /* JADX INFO: renamed from: f */
    public void m37682f(LoggingEvent2 loggingEvent2) {
        if (m37679c()) {
            try {
                this.f39493k.invoke(this.f39491i, loggingEvent2);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m37683g(Logger4 logger4) {
        this.f39491i = logger4;
    }

    @Override // p435o9.Logger4
    public String getName() {
        return this.f39490e;
    }

    public int hashCode() {
        return this.f39490e.hashCode();
    }

    @Override // p435o9.Logger4
    public void info(String str) {
        m37677a().info(str);
    }

    @Override // p435o9.Logger4
    public void trace(String str) {
        m37677a().trace(str);
    }

    @Override // p435o9.Logger4
    public void warn(String str) {
        m37677a().warn(str);
    }

    @Override // p435o9.Logger4
    public void debug(String str, Object obj) {
        m37677a().debug(str, obj);
    }

    @Override // p435o9.Logger4
    public void error(String str, Throwable th) {
        m37677a().error(str, th);
    }
}
