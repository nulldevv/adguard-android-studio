package p476s6;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import p490t9.ZoneRulesInitializer;

/* JADX INFO: renamed from: s6.a, reason: use source file name */
/* JADX INFO: compiled from: AndroidThreeTen.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidThreeTen {

    /* JADX INFO: renamed from: a */
    public static final AtomicBoolean f39799a = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    public static void m37980a(Context context) {
        m37981b(context, "org/threeten/bp/TZDB.dat");
    }

    /* JADX INFO: renamed from: b */
    public static void m37981b(Context context, String str) {
        if (f39799a.getAndSet(true)) {
            return;
        }
        ZoneRulesInitializer.m38241a(new AssetsZoneRulesInitializer(context, str));
    }
}
