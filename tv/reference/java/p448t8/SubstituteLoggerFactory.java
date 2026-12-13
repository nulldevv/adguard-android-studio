package p448t8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import p428r8.ILoggerFactory;
import p428r8.Logger4;
import p438s8.SubstituteLoggingEvent;

/* JADX INFO: renamed from: t8.k, reason: use source file name */
/* JADX INFO: compiled from: SubstituteLoggerFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class SubstituteLoggerFactory implements ILoggerFactory {

    /* JADX INFO: renamed from: e */
    public boolean f20925e = false;

    /* JADX INFO: renamed from: i */
    public final Map<String, SubstituteLogger> f20926i = new HashMap();

    /* JADX INFO: renamed from: j */
    public final LinkedBlockingQueue<SubstituteLoggingEvent> f20927j = new LinkedBlockingQueue<>();

    /* JADX INFO: renamed from: a */
    public void m25080a() {
        this.f20926i.clear();
        this.f20927j.clear();
    }

    /* JADX INFO: renamed from: b */
    public LinkedBlockingQueue<SubstituteLoggingEvent> m25081b() {
        return this.f20927j;
    }

    /* JADX INFO: renamed from: c */
    public List<SubstituteLogger> m25082c() {
        return new ArrayList(this.f20926i.values());
    }

    /* JADX INFO: renamed from: d */
    public void m25083d() {
        this.f20925e = true;
    }

    @Override // p428r8.ILoggerFactory
    public synchronized Logger4 getLogger(String str) {
        SubstituteLogger substituteLogger;
        substituteLogger = this.f20926i.get(str);
        if (substituteLogger == null) {
            substituteLogger = new SubstituteLogger(str, this.f20927j, this.f20925e);
            this.f20926i.put(str, substituteLogger);
        }
        return substituteLogger;
    }
}
