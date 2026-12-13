package p015B5;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import p478w8.ZoneRulesInitializer;

/* JADX INFO: renamed from: B5.a, reason: use source file name */
/* JADX INFO: compiled from: AndroidThreeTen.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidThreeTen {

    /* JADX INFO: renamed from: a */
    public static final AtomicBoolean f286a = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    public static void m380a(Context context) {
        m381b(context, "org/threeten/bp/TZDB.dat");
    }

    /* JADX INFO: renamed from: b */
    public static void m381b(Context context, String str) {
        if (f286a.getAndSet(true)) {
            return;
        }
        ZoneRulesInitializer.m25697a(new AssetsZoneRulesInitializer(context, str));
    }
}
