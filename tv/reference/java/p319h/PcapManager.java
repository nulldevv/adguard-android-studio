package p319h;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p197V7.StringsJVM;
import p360l0.LogDataManager;
import p386n6.Iterables2;
import p386n6._Collections;
import p393o3.InterfaceC6792c;
import p416q6.Comparisons3;
import p443t3.InterfaceC7168a;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: h.m, reason: use source file name */
/* JADX INFO: compiled from: PcapManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \n2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"Lh/m;", "", "Lt3/a;", "fsAdapter", "<init>", "(Lt3/a;)V", "", "a", "()Ljava/lang/String;", "", "b", "()Ljava/util/List;", "Lm6/E;", "c", "()V", "Lt3/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PcapManager {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f13694c = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PcapManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC7168a fsAdapter;

    /* JADX INFO: renamed from: h.m$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return Comparisons3.m23542d(Long.valueOf(new File((String) t10).lastModified()), Long.valueOf(new File((String) t9).lastModified()));
        }
    }

    public PcapManager(InterfaceC7168a fsAdapter) {
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        this.fsAdapter = fsAdapter;
    }

    /* JADX INFO: renamed from: a */
    public final String m15328a() {
        m15330c();
        InterfaceC6792c interfaceC6792cM19897e = LogDataManager.INSTANCE.m19897e(this.fsAdapter);
        if (interfaceC6792cM19897e == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        return interfaceC6792cM19897e.mo22545a() + File.separator + jCurrentTimeMillis + ".pcap";
    }

    /* JADX INFO: renamed from: b */
    public final List<String> m15329b() {
        InterfaceC6792c interfaceC6792cM19897e = LogDataManager.INSTANCE.m19897e(this.fsAdapter);
        if (interfaceC6792cM19897e == null) {
            return new ArrayList();
        }
        try {
            List<InterfaceC6792c> listMo18808c = this.fsAdapter.mo18808c(interfaceC6792cM19897e);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo18808c) {
                if (StringsJVM.m7141w(((InterfaceC6792c) obj).mo22547c(), ".pcap", false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((InterfaceC6792c) it.next()).mo22545a());
            }
            return arrayList2;
        } catch (Exception e9) {
            f13694c.error("The error occurred while getting PCAP file names", e9);
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m15330c() {
        List<String> listM21893S0 = _Collections.m21893S0(m15329b(), new b());
        if (listM21893S0.size() >= 5) {
            for (String str : listM21893S0.subList(4, listM21893S0.size())) {
                InterfaceC7168a interfaceC7168a = this.fsAdapter;
                interfaceC7168a.mo18828m(interfaceC7168a.mo18826j(str));
            }
            listM21893S0 = _Collections.m21878D0(listM21893S0, _Collections.m21910d1(listM21893S0.subList(4, listM21893S0.size())));
        }
        long jMo18813k = 0;
        for (String str2 : listM21893S0) {
            InterfaceC7168a interfaceC7168a2 = this.fsAdapter;
            jMo18813k += interfaceC7168a2.mo18813k(interfaceC7168a2.mo18826j(str2));
        }
        int i9 = 0;
        while (jMo18813k > 209715200) {
            InterfaceC6792c interfaceC6792cMo18826j = this.fsAdapter.mo18826j((String) listM21893S0.get(i9));
            jMo18813k -= this.fsAdapter.mo18813k(interfaceC6792cMo18826j);
            this.fsAdapter.mo18828m(interfaceC6792cMo18826j);
            i9++;
        }
    }
}
