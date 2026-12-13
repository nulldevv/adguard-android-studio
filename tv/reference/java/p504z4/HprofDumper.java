package p504z4;

import android.os.Debug;
import android.os.Environment;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.IOException;
import p393o3.InterfaceC6792c;
import p444t4.DateStringProvider;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: z4.c, reason: use source file name */
/* JADX INFO: compiled from: HprofDumper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u00152\u00020\u0001:\u0001\u000bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"Lz4/c;", "", "Lz4/a;", "dumpDirectoryPathProvider", "Lz4/d;", "fileRotator", "Lt4/g;", "dateStringProvider", "<init>", "(Lz4/a;Lz4/d;Lt4/g;)V", "Lm6/E;", "a", "()V", "", "dumpDirectorPath", "b", "(Ljava/lang/String;)Ljava/lang/String;", "Lz4/a;", "Lz4/d;", "c", "Lt4/g;", DateTokenConverter.CONVERTER_KEY, "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class HprofDumper {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f21972e = LoggerFactory.f1319a.m1582b(Reflection.m19809b(HprofDumper.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HprofDumpDirectoryPathProvider dumpDirectoryPathProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final HprofFileRotator fileRotator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DateStringProvider dateStringProvider;

    public HprofDumper(HprofDumpDirectoryPathProvider dumpDirectoryPathProvider, HprofFileRotator fileRotator, DateStringProvider dateStringProvider) {
        Intrinsics.m19859f(dumpDirectoryPathProvider, "dumpDirectoryPathProvider");
        Intrinsics.m19859f(fileRotator, "fileRotator");
        Intrinsics.m19859f(dateStringProvider, "dateStringProvider");
        this.dumpDirectoryPathProvider = dumpDirectoryPathProvider;
        this.fileRotator = fileRotator;
        this.dateStringProvider = dateStringProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m26368a() {
        if (!Intrinsics.m19854a(Environment.getExternalStorageState(), "mounted")) {
            f21972e.warn("The external storage isn't available. Hprof data won't be dumped!");
            return;
        }
        InterfaceC6792c interfaceC6792cMo26367a = this.dumpDirectoryPathProvider.mo26367a();
        if (interfaceC6792cMo26367a == null) {
            f21972e.warn("External cache dir is not available. Hprof data won't be dumped!");
            return;
        }
        try {
            this.fileRotator.mo26370a(interfaceC6792cMo26367a);
            String strM26369b = m26369b(interfaceC6792cMo26367a.mo22545a());
            f21972e.info("Dumping hprof data to " + strM26369b);
            Debug.dumpHprofData(strM26369b);
        } catch (IOException e9) {
            f21972e.error("Failed to dump hprof data.", e9);
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m26369b(String dumpDirectorPath) {
        return dumpDirectorPath + "/adguard_dump_" + this.dateStringProvider.mo24712a("ddMM_HHmmss") + ".hprof";
    }
}
