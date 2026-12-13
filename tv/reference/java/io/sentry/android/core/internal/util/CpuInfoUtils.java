package io.sentry.android.core.internal.util;

import io.sentry.util.FileUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.f, reason: use source file name */
/* JADX INFO: compiled from: CpuInfoUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class CpuInfoUtils {

    /* JADX INFO: renamed from: b */
    public static final CpuInfoUtils f14718b = new CpuInfoUtils();

    /* JADX INFO: renamed from: a */
    public final List<Integer> f14719a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public static CpuInfoUtils m16818a() {
        return f14718b;
    }

    /* JADX INFO: renamed from: b */
    public String m16819b() {
        return "/sys/devices/system/cpu";
    }

    /* JADX INFO: renamed from: c */
    public synchronized List<Integer> m16820c() {
        if (!this.f14719a.isEmpty()) {
            return this.f14719a;
        }
        File[] fileArrListFiles = new File(m16819b()).listFiles();
        if (fileArrListFiles == null) {
            return new ArrayList();
        }
        for (File file : fileArrListFiles) {
            if (file.getName().matches("cpu[0-9]+")) {
                File file2 = new File(file, "cpufreq/cpuinfo_max_freq");
                if (file2.exists() && file2.canRead()) {
                    try {
                        String strM18536c = FileUtils.m18536c(file2);
                        if (strM18536c != null) {
                            this.f14719a.add(Integer.valueOf((int) (Long.parseLong(strM18536c.trim()) / 1000)));
                        }
                    } catch (IOException | NumberFormatException unused) {
                    }
                }
            }
        }
        return this.f14719a;
    }
}
