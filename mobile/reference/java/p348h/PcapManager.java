package p348h;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.StringsJVM;
import p334f7.Iterables2;
import p334f7._Collections;
import p367i7.Comparisons;
import p397l4.InterfaceC9496e;
import p448q0.LogDataManager;
import p452q4.InterfaceC9980a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: h.m, reason: use source file name */
/* JADX INFO: compiled from: PcapManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \n2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lh/m;", "", "Lq4/a;", "fsAdapter", "<init>", "(Lq4/a;)V", "", "a", "()Ljava/lang/String;", "", "b", "()Ljava/util/List;", "Le7/E;", "c", "()V", "Lq4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PcapManager {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f32586c = LoggerFactory.f756a.m1215b(Reflection.m34216b(PcapManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9980a fsAdapter;

    /* JADX INFO: renamed from: h.m$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(Long.valueOf(new File((String) t11).lastModified()), Long.valueOf(new File((String) t10).lastModified()));
        }
    }

    public PcapManager(InterfaceC9980a fsAdapter) {
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        this.fsAdapter = fsAdapter;
    }

    /* JADX INFO: renamed from: a */
    public final String m29433a() {
        m29435c();
        InterfaceC9496e interfaceC9496eM37358e = LogDataManager.INSTANCE.m37358e(this.fsAdapter);
        if (interfaceC9496eM37358e == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        return interfaceC9496eM37358e.mo34366a() + File.separator + jCurrentTimeMillis + ".pcap";
    }

    /* JADX INFO: renamed from: b */
    public final List<String> m29434b() {
        InterfaceC9496e interfaceC9496eM37358e = LogDataManager.INSTANCE.m37358e(this.fsAdapter);
        if (interfaceC9496eM37358e == null) {
            return new ArrayList();
        }
        try {
            List<InterfaceC9496e> listMo9421r = this.fsAdapter.mo9421r(interfaceC9496eM37358e);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo9421r) {
                if (StringsJVM.m8995w(((InterfaceC9496e) obj).mo34368c(), ".pcap", false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((InterfaceC9496e) it.next()).mo34366a());
            }
            return arrayList2;
        } catch (Exception e10) {
            f32586c.error("The error occurred while getting PCAP file names", e10);
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m29435c() {
        List<String> listM28185S0 = _Collections.m28185S0(m29434b(), new b());
        if (listM28185S0.size() >= 5) {
            for (String str : listM28185S0.subList(4, listM28185S0.size())) {
                InterfaceC9980a interfaceC9980a = this.fsAdapter;
                interfaceC9980a.mo9416m(interfaceC9980a.mo9414k(str));
            }
            listM28185S0 = _Collections.m28170D0(listM28185S0, _Collections.m28202d1(listM28185S0.subList(4, listM28185S0.size())));
        }
        long jMo9420q = 0;
        for (String str2 : listM28185S0) {
            InterfaceC9980a interfaceC9980a2 = this.fsAdapter;
            jMo9420q += interfaceC9980a2.mo9420q(interfaceC9980a2.mo9414k(str2));
        }
        int i10 = 0;
        while (jMo9420q > 209715200) {
            InterfaceC9496e interfaceC9496eMo9414k = this.fsAdapter.mo9414k((String) listM28185S0.get(i10));
            jMo9420q -= this.fsAdapter.mo9420q(interfaceC9496eMo9414k);
            this.fsAdapter.mo9416m(interfaceC9496eMo9414k);
            i10++;
        }
    }
}
