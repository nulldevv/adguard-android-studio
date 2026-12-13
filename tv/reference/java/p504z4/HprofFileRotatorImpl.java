package p504z4;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import p197V7.StringsJVM;
import p386n6._Collections;
import p393o3.InterfaceC6792c;
import p416q6.Comparisons3;
import p433s3.ProcessFileSystemAdapter;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: z4.e, reason: use source file name */
/* JADX INFO: compiled from: HprofFileRotatorImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\r"}, m19802d2 = {"Lz4/e;", "Lz4/d;", "Ls3/d;", "fsAdapter", "<init>", "(Ls3/d;)V", "Lo3/c;", "dumpDir", "Lm6/E;", "a", "(Lo3/c;)V", "Ls3/d;", "b", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class HprofFileRotatorImpl implements HprofFileRotator {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f21977c = LoggerFactory.f1319a.m1582b(Reflection.m19809b(HprofFileRotatorImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ProcessFileSystemAdapter fsAdapter;

    /* JADX INFO: renamed from: z4.e$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return Comparisons3.m23542d(Long.valueOf(new File(((InterfaceC6792c) t9).mo22545a()).lastModified()), Long.valueOf(new File(((InterfaceC6792c) t10).mo22545a()).lastModified()));
        }
    }

    public HprofFileRotatorImpl(ProcessFileSystemAdapter fsAdapter) {
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        this.fsAdapter = fsAdapter;
    }

    @Override // p504z4.HprofFileRotator
    /* JADX INFO: renamed from: a */
    public void mo26370a(InterfaceC6792c dumpDir) {
        Intrinsics.m19859f(dumpDir, "dumpDir");
        if (!this.fsAdapter.mo18833r(dumpDir) || !this.fsAdapter.mo18815t(dumpDir)) {
            f21977c.warn("Dump directory does not exist or is not a directory: " + dumpDir.mo22545a());
            return;
        }
        List<InterfaceC6792c> listMo18808c = this.fsAdapter.mo18808c(dumpDir);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo18808c) {
            String strMo22547c = ((InterfaceC6792c) obj).mo22547c();
            if (StringsJVM.m7134K(strMo22547c, "adguard_dump", false, 2, null) && StringsJVM.m7141w(strMo22547c, ".hprof", false, 2, null)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() <= 2) {
            return;
        }
        List listM21893S0 = _Collections.m21893S0(arrayList, new b());
        for (InterfaceC6792c interfaceC6792c : _Collections.m21895U0(listM21893S0, listM21893S0.size() - 2)) {
            if (this.fsAdapter.mo18828m(interfaceC6792c)) {
                f21977c.info("Deleted old hprof file: " + interfaceC6792c.mo22545a());
            } else {
                f21977c.warn("Failed to delete hprof file: " + interfaceC6792c.mo22545a());
            }
        }
    }
}
