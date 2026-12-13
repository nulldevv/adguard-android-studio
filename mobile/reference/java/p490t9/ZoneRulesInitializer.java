package p490t9;

import androidx.p562lifecycle.C3554e;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: t9.a, reason: use source file name */
/* JADX INFO: compiled from: ZoneRulesInitializer.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ZoneRulesInitializer {

    /* JADX INFO: renamed from: a */
    public static final ZoneRulesInitializer f40074a = new a();

    /* JADX INFO: renamed from: b */
    public static final AtomicBoolean f40075b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public static final AtomicReference<ZoneRulesInitializer> f40076c = new AtomicReference<>();

    /* JADX INFO: renamed from: t9.a$a */
    /* JADX INFO: compiled from: ZoneRulesInitializer.java */
    public static class a extends ZoneRulesInitializer {
    }

    /* JADX INFO: renamed from: a */
    public static void m38241a(ZoneRulesInitializer zoneRulesInitializer) {
        if (f40075b.get()) {
            throw new IllegalStateException("Already initialized");
        }
        if (!C3554e.m15112a(f40076c, null, zoneRulesInitializer)) {
            throw new IllegalStateException("Initializer was already set, possibly with a default during initialization");
        }
    }
}
