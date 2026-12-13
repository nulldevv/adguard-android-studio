package p036D5;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.StringsJVM;
import p334f7._Collections;
import p367i7.Comparisons;
import p397l4.InterfaceC9496e;
import p441p4.ProcessFileSystemAdapter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D5.e, reason: use source file name */
/* JADX INFO: compiled from: HprofFileRotatorImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\r"}, m34209d2 = {"LD5/e;", "LD5/d;", "Lp4/d;", "fsAdapter", "<init>", "(Lp4/d;)V", "Ll4/e;", "dumpDir", "Le7/E;", "a", "(Ll4/e;)V", "Lp4/d;", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HprofFileRotatorImpl implements HprofFileRotator {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f1119c = LoggerFactory.f756a.m1215b(Reflection.m34216b(HprofFileRotatorImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ProcessFileSystemAdapter fsAdapter;

    /* JADX INFO: renamed from: D5.e$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(Long.valueOf(new File(((InterfaceC9496e) t10).mo34366a()).lastModified()), Long.valueOf(new File(((InterfaceC9496e) t11).mo34366a()).lastModified()));
        }
    }

    public HprofFileRotatorImpl(ProcessFileSystemAdapter fsAdapter) {
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        this.fsAdapter = fsAdapter;
    }

    @Override // p036D5.HprofFileRotator
    /* JADX INFO: renamed from: a */
    public void mo1812a(InterfaceC9496e dumpDir) {
        Intrinsics3.m34267g(dumpDir, "dumpDir");
        if (!this.fsAdapter.mo9418o(dumpDir) || !this.fsAdapter.mo9412i(dumpDir)) {
            f1119c.warn("Dump directory does not exist or is not a directory: " + dumpDir.mo34366a());
            return;
        }
        List<InterfaceC9496e> listMo9421r = this.fsAdapter.mo9421r(dumpDir);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo9421r) {
            String strMo34368c = ((InterfaceC9496e) obj).mo34368c();
            if (StringsJVM.m8988K(strMo34368c, "adguard_dump", false, 2, null) && StringsJVM.m8995w(strMo34368c, ".hprof", false, 2, null)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() <= 2) {
            return;
        }
        List listM28185S0 = _Collections.m28185S0(arrayList, new b());
        for (InterfaceC9496e interfaceC9496e : _Collections.m28187U0(listM28185S0, listM28185S0.size() - 2)) {
            if (this.fsAdapter.mo9416m(interfaceC9496e)) {
                f1119c.info("Deleted old hprof file: " + interfaceC9496e.mo34366a());
            } else {
                f1119c.warn("Failed to delete hprof file: " + interfaceC9496e.mo34366a());
            }
        }
    }
}
