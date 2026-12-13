package p448t8;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;
import p428r8.Logger4;
import p438s8.EventRecodingLogger;
import p438s8.LoggingEvent2;
import p438s8.SubstituteLoggingEvent;

/* JADX INFO: renamed from: t8.j, reason: use source file name */
/* JADX INFO: compiled from: SubstituteLogger.java */
/* JADX INFO: loaded from: classes3.dex */
public class SubstituteLogger implements Logger4 {

    /* JADX INFO: renamed from: e */
    public final String f20918e;

    /* JADX INFO: renamed from: i */
    public volatile Logger4 f20919i;

    /* JADX INFO: renamed from: j */
    public Boolean f20920j;

    /* JADX INFO: renamed from: k */
    public Method f20921k;

    /* JADX INFO: renamed from: l */
    public EventRecodingLogger f20922l;

    /* JADX INFO: renamed from: m */
    public Queue<SubstituteLoggingEvent> f20923m;

    /* JADX INFO: renamed from: n */
    public final boolean f20924n;

    public SubstituteLogger(String str, Queue<SubstituteLoggingEvent> queue, boolean z9) {
        this.f20918e = str;
        this.f20923m = queue;
        this.f20924n = z9;
    }

    /* JADX INFO: renamed from: a */
    public Logger4 m25073a() {
        if (this.f20919i != null) {
            return this.f20919i;
        }
        return this.f20924n ? NOPLogger.f20916i : m25074b();
    }

    /* JADX INFO: renamed from: b */
    public final Logger4 m25074b() {
        if (this.f20922l == null) {
            this.f20922l = new EventRecodingLogger(this, this.f20923m);
        }
        return this.f20922l;
    }

    /* JADX INFO: renamed from: c */
    public boolean m25075c() {
        Boolean bool = this.f20920j;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f20921k = this.f20919i.getClass().getMethod("log", LoggingEvent2.class);
            this.f20920j = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f20920j = Boolean.FALSE;
        }
        return this.f20920j.booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public boolean m25076d() {
        return this.f20919i instanceof NOPLogger;
    }

    @Override // p428r8.Logger4
    public void debug(String str) {
        m25073a().debug(str);
    }

    /* JADX INFO: renamed from: e */
    public boolean m25077e() {
        return this.f20919i == null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f20918e.equals(((SubstituteLogger) obj).f20918e);
    }

    @Override // p428r8.Logger4
    public void error(String str) {
        m25073a().error(str);
    }

    /* JADX INFO: renamed from: f */
    public void m25078f(LoggingEvent2 loggingEvent2) {
        if (m25075c()) {
            try {
                this.f20921k.invoke(this.f20919i, loggingEvent2);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m25079g(Logger4 logger4) {
        this.f20919i = logger4;
    }

    @Override // p428r8.Logger4
    public String getName() {
        return this.f20918e;
    }

    public int hashCode() {
        return this.f20918e.hashCode();
    }

    @Override // p428r8.Logger4
    public void info(String str) {
        m25073a().info(str);
    }

    @Override // p428r8.Logger4
    public void trace(String str) {
        m25073a().trace(str);
    }

    @Override // p428r8.Logger4
    public void warn(String str) {
        m25073a().warn(str);
    }

    @Override // p428r8.Logger4
    public void debug(String str, Object obj) {
        m25073a().debug(str, obj);
    }

    @Override // p428r8.Logger4
    public void error(String str, Throwable th) {
        m25073a().error(str, th);
    }
}
