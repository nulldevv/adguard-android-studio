package p438s8;

import p428r8.Marker2;
import p448t8.SubstituteLogger;

/* JADX INFO: renamed from: s8.d, reason: use source file name */
/* JADX INFO: compiled from: SubstituteLoggingEvent.java */
/* JADX INFO: loaded from: classes3.dex */
public class SubstituteLoggingEvent implements LoggingEvent2 {

    /* JADX INFO: renamed from: a */
    public Level2 f20378a;

    /* JADX INFO: renamed from: b */
    public Marker2 f20379b;

    /* JADX INFO: renamed from: c */
    public String f20380c;

    /* JADX INFO: renamed from: d */
    public SubstituteLogger f20381d;

    /* JADX INFO: renamed from: e */
    public String f20382e;

    /* JADX INFO: renamed from: f */
    public String f20383f;

    /* JADX INFO: renamed from: g */
    public Object[] f20384g;

    /* JADX INFO: renamed from: h */
    public long f20385h;

    /* JADX INFO: renamed from: i */
    public Throwable f20386i;

    /* JADX INFO: renamed from: a */
    public SubstituteLogger m24247a() {
        return this.f20381d;
    }

    /* JADX INFO: renamed from: b */
    public void m24248b(Object[] objArr) {
        this.f20384g = objArr;
    }

    /* JADX INFO: renamed from: c */
    public void m24249c(Level2 level2) {
        this.f20378a = level2;
    }

    /* JADX INFO: renamed from: d */
    public void m24250d(SubstituteLogger substituteLogger) {
        this.f20381d = substituteLogger;
    }

    /* JADX INFO: renamed from: e */
    public void m24251e(String str) {
        this.f20380c = str;
    }

    /* JADX INFO: renamed from: f */
    public void m24252f(Marker2 marker2) {
        this.f20379b = marker2;
    }

    /* JADX INFO: renamed from: g */
    public void m24253g(String str) {
        this.f20383f = str;
    }

    @Override // p438s8.LoggingEvent2
    public Object[] getArgumentArray() {
        return this.f20384g;
    }

    @Override // p438s8.LoggingEvent2
    public Level2 getLevel() {
        return this.f20378a;
    }

    @Override // p438s8.LoggingEvent2
    public Marker2 getMarker() {
        return this.f20379b;
    }

    @Override // p438s8.LoggingEvent2
    public String getMessage() {
        return this.f20383f;
    }

    @Override // p438s8.LoggingEvent2
    public Throwable getThrowable() {
        return this.f20386i;
    }

    /* JADX INFO: renamed from: h */
    public void m24254h(String str) {
        this.f20382e = str;
    }

    /* JADX INFO: renamed from: i */
    public void m24255i(Throwable th) {
        this.f20386i = th;
    }

    /* JADX INFO: renamed from: j */
    public void m24256j(long j9) {
        this.f20385h = j9;
    }
}
