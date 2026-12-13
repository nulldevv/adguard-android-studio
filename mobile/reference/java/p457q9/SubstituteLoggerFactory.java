package p457q9;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import p435o9.ILoggerFactory;
import p435o9.Logger4;
import p446p9.SubstituteLoggingEvent;

/* JADX INFO: renamed from: q9.k, reason: use source file name */
/* JADX INFO: compiled from: SubstituteLoggerFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class SubstituteLoggerFactory implements ILoggerFactory {

    /* JADX INFO: renamed from: e */
    public boolean f39497e = false;

    /* JADX INFO: renamed from: i */
    public final Map<String, SubstituteLogger> f39498i = new HashMap();

    /* JADX INFO: renamed from: j */
    public final LinkedBlockingQueue<SubstituteLoggingEvent> f39499j = new LinkedBlockingQueue<>();

    /* JADX INFO: renamed from: a */
    public void m37684a() {
        this.f39498i.clear();
        this.f39499j.clear();
    }

    /* JADX INFO: renamed from: b */
    public LinkedBlockingQueue<SubstituteLoggingEvent> m37685b() {
        return this.f39499j;
    }

    /* JADX INFO: renamed from: c */
    public List<SubstituteLogger> m37686c() {
        return new ArrayList(this.f39498i.values());
    }

    /* JADX INFO: renamed from: d */
    public void m37687d() {
        this.f39497e = true;
    }

    @Override // p435o9.ILoggerFactory
    public synchronized Logger4 getLogger(String str) {
        SubstituteLogger substituteLogger;
        substituteLogger = this.f39498i.get(str);
        if (substituteLogger == null) {
            substituteLogger = new SubstituteLogger(str, this.f39499j, this.f39497e);
            this.f39498i.put(str, substituteLogger);
        }
        return substituteLogger;
    }
}
