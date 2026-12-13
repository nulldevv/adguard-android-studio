package p036D5;

import android.os.Debug;
import android.os.Environment;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.IOException;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p397l4.InterfaceC9496e;
import p530x5.DateStringProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D5.c, reason: use source file name */
/* JADX INFO: compiled from: HprofDumper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u00152\u00020\u0001:\u0001\u000bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"LD5/c;", "", "LD5/a;", "dumpDirectoryPathProvider", "LD5/d;", "fileRotator", "Lx5/g;", "dateStringProvider", "<init>", "(LD5/a;LD5/d;Lx5/g;)V", "Le7/E;", "a", "()V", "", "dumpDirectorPath", "b", "(Ljava/lang/String;)Ljava/lang/String;", "LD5/a;", "LD5/d;", "c", "Lx5/g;", DateTokenConverter.CONVERTER_KEY, "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HprofDumper {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f1114e = LoggerFactory.f756a.m1215b(Reflection.m34216b(HprofDumper.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HprofDumpDirectoryPathProvider dumpDirectoryPathProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final HprofFileRotator fileRotator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DateStringProvider dateStringProvider;

    public HprofDumper(HprofDumpDirectoryPathProvider dumpDirectoryPathProvider, HprofFileRotator fileRotator, DateStringProvider dateStringProvider) {
        Intrinsics3.m34267g(dumpDirectoryPathProvider, "dumpDirectoryPathProvider");
        Intrinsics3.m34267g(fileRotator, "fileRotator");
        Intrinsics3.m34267g(dateStringProvider, "dateStringProvider");
        this.dumpDirectoryPathProvider = dumpDirectoryPathProvider;
        this.fileRotator = fileRotator;
        this.dateStringProvider = dateStringProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m1810a() {
        if (!Intrinsics3.m34262b(Environment.getExternalStorageState(), "mounted")) {
            f1114e.warn("The external storage isn't available. Hprof data won't be dumped!");
            return;
        }
        InterfaceC9496e interfaceC9496eMo1809a = this.dumpDirectoryPathProvider.mo1809a();
        if (interfaceC9496eMo1809a == null) {
            f1114e.warn("External cache dir is not available. Hprof data won't be dumped!");
            return;
        }
        try {
            this.fileRotator.mo1812a(interfaceC9496eMo1809a);
            String strM1811b = m1811b(interfaceC9496eMo1809a.mo34366a());
            f1114e.info("Dumping hprof data to " + strM1811b);
            Debug.dumpHprofData(strM1811b);
        } catch (IOException e10) {
            f1114e.error("Failed to dump hprof data.", e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m1811b(String dumpDirectorPath) {
        return dumpDirectorPath + "/adguard_dump_" + this.dateStringProvider.mo39888a("ddMM_HHmmss") + ".hprof";
    }
}
