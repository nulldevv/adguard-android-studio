package p478w8;

import androidx.p516lifecycle.C2833e;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: w8.a, reason: use source file name */
/* JADX INFO: compiled from: ZoneRulesInitializer.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ZoneRulesInitializer {

    /* JADX INFO: renamed from: a */
    public static final ZoneRulesInitializer f21317a = new a();

    /* JADX INFO: renamed from: b */
    public static final AtomicBoolean f21318b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public static final AtomicReference<ZoneRulesInitializer> f21319c = new AtomicReference<>();

    /* JADX INFO: renamed from: w8.a$a */
    /* JADX INFO: compiled from: ZoneRulesInitializer.java */
    public static class a extends ZoneRulesInitializer {
    }

    /* JADX INFO: renamed from: a */
    public static void m25697a(ZoneRulesInitializer zoneRulesInitializer) {
        if (f21318b.get()) {
            throw new IllegalStateException("Already initialized");
        }
        if (!C2833e.m9462a(f21319c, null, zoneRulesInitializer)) {
            throw new IllegalStateException("Initializer was already set, possibly with a default during initialization");
        }
    }
}
