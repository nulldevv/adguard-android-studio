package p446p9;

import p435o9.Marker2;
import p457q9.SubstituteLogger;

/* JADX INFO: renamed from: p9.d, reason: use source file name */
/* JADX INFO: compiled from: SubstituteLoggingEvent.java */
/* JADX INFO: loaded from: classes3.dex */
public class SubstituteLoggingEvent implements LoggingEvent2 {

    /* JADX INFO: renamed from: a */
    public Level2 f39154a;

    /* JADX INFO: renamed from: b */
    public Marker2 f39155b;

    /* JADX INFO: renamed from: c */
    public String f39156c;

    /* JADX INFO: renamed from: d */
    public SubstituteLogger f39157d;

    /* JADX INFO: renamed from: e */
    public String f39158e;

    /* JADX INFO: renamed from: f */
    public String f39159f;

    /* JADX INFO: renamed from: g */
    public Object[] f39160g;

    /* JADX INFO: renamed from: h */
    public long f39161h;

    /* JADX INFO: renamed from: i */
    public Throwable f39162i;

    /* JADX INFO: renamed from: a */
    public SubstituteLogger m37303a() {
        return this.f39157d;
    }

    /* JADX INFO: renamed from: b */
    public void m37304b(Object[] objArr) {
        this.f39160g = objArr;
    }

    /* JADX INFO: renamed from: c */
    public void m37305c(Level2 level2) {
        this.f39154a = level2;
    }

    /* JADX INFO: renamed from: d */
    public void m37306d(SubstituteLogger substituteLogger) {
        this.f39157d = substituteLogger;
    }

    /* JADX INFO: renamed from: e */
    public void m37307e(String str) {
        this.f39156c = str;
    }

    /* JADX INFO: renamed from: f */
    public void m37308f(Marker2 marker2) {
        this.f39155b = marker2;
    }

    /* JADX INFO: renamed from: g */
    public void m37309g(String str) {
        this.f39159f = str;
    }

    @Override // p446p9.LoggingEvent2
    public Object[] getArgumentArray() {
        return this.f39160g;
    }

    @Override // p446p9.LoggingEvent2
    public Level2 getLevel() {
        return this.f39154a;
    }

    @Override // p446p9.LoggingEvent2
    public Marker2 getMarker() {
        return this.f39155b;
    }

    @Override // p446p9.LoggingEvent2
    public String getMessage() {
        return this.f39159f;
    }

    @Override // p446p9.LoggingEvent2
    public Throwable getThrowable() {
        return this.f39162i;
    }

    /* JADX INFO: renamed from: h */
    public void m37310h(String str) {
        this.f39158e = str;
    }

    /* JADX INFO: renamed from: i */
    public void m37311i(Throwable th) {
        this.f39162i = th;
    }

    /* JADX INFO: renamed from: j */
    public void m37312j(long j10) {
        this.f39161h = j10;
    }
}
