package io.sentry.android.core.internal.util;

import io.sentry.util.FileUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.f, reason: use source file name */
/* JADX INFO: compiled from: CpuInfoUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CpuInfoUtils {

    /* JADX INFO: renamed from: b */
    public static final CpuInfoUtils f34570b = new CpuInfoUtils();

    /* JADX INFO: renamed from: a */
    public final List<Integer> f34571a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public static CpuInfoUtils m30998a() {
        return f34570b;
    }

    /* JADX INFO: renamed from: b */
    public String m30999b() {
        return "/sys/devices/system/cpu";
    }

    /* JADX INFO: renamed from: c */
    public synchronized List<Integer> m31000c() {
        if (!this.f34571a.isEmpty()) {
            return this.f34571a;
        }
        File[] fileArrListFiles = new File(m30999b()).listFiles();
        if (fileArrListFiles == null) {
            return new ArrayList();
        }
        for (File file : fileArrListFiles) {
            if (file.getName().matches("cpu[0-9]+")) {
                File file2 = new File(file, "cpufreq/cpuinfo_max_freq");
                if (file2.exists() && file2.canRead()) {
                    try {
                        String strM32716c = FileUtils.m32716c(file2);
                        if (strM32716c != null) {
                            this.f34571a.add(Integer.valueOf((int) (Long.parseLong(strM32716c.trim()) / 1000)));
                        }
                    } catch (IOException | NumberFormatException unused) {
                    }
                }
            }
        }
        return this.f34571a;
    }
}
