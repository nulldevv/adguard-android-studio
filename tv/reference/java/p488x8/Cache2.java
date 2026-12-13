package p488x8;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: x8.j, reason: use source file name */
/* JADX INFO: compiled from: Cache.java */
/* JADX INFO: loaded from: classes3.dex */
public class Cache2 {

    /* JADX INFO: renamed from: a */
    public a f21598a;

    /* JADX INFO: renamed from: b */
    public int f21599b;

    /* JADX INFO: renamed from: c */
    public int f21600c;

    /* JADX INFO: renamed from: d */
    public int f21601d;

    /* JADX INFO: renamed from: x8.j$a */
    /* JADX INFO: compiled from: Cache.java */
    public static class a extends LinkedHashMap {

        /* JADX INFO: renamed from: e */
        public int f21602e;

        public a(int i9) {
            super(16, 0.75f, true);
            this.f21602e = i9;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry entry) {
            return this.f21602e >= 0 && size() > this.f21602e;
        }
    }

    /* JADX INFO: renamed from: x8.j$b */
    /* JADX INFO: compiled from: Cache.java */
    public static class b extends RRset implements c {

        /* JADX INFO: renamed from: k */
        public int f21603k;

        /* JADX INFO: renamed from: l */
        public int f21604l;

        public b(RRset rRset, int i9, long j9) {
            super(rRset);
            this.f21603k = i9;
            this.f21604l = Cache2.m25940k(rRset.m26045g(), j9);
        }

        @Override // p488x8.Cache2.c
        /* JADX INFO: renamed from: a */
        public final int mo25955a(int i9) {
            return this.f21603k - i9;
        }

        @Override // p488x8.Cache2.c
        /* JADX INFO: renamed from: b */
        public final boolean mo25956b() {
            return ((int) (System.currentTimeMillis() / 1000)) >= this.f21604l;
        }

        @Override // p488x8.RRset
        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(super.toString());
            stringBuffer.append(" cl = ");
            stringBuffer.append(this.f21603k);
            return stringBuffer.toString();
        }
    }

    /* JADX INFO: renamed from: x8.j$c */
    /* JADX INFO: compiled from: Cache.java */
    public interface c {
        /* JADX INFO: renamed from: a */
        int mo25955a(int i9);

        /* JADX INFO: renamed from: b */
        boolean mo25956b();

        int getType();
    }

    /* JADX INFO: renamed from: x8.j$d */
    /* JADX INFO: compiled from: Cache.java */
    public static class d implements c {

        /* JADX INFO: renamed from: e */
        public int f21605e;

        /* JADX INFO: renamed from: i */
        public Name3 f21606i;

        /* JADX INFO: renamed from: j */
        public int f21607j;

        /* JADX INFO: renamed from: k */
        public int f21608k;

        public d(Name3 name3, int i9, SOARecord sOARecord, int i10, long j9) {
            this.f21606i = name3;
            this.f21605e = i9;
            long jM25824I = sOARecord != null ? sOARecord.m25824I() : 0L;
            this.f21607j = i10;
            this.f21608k = Cache2.m25940k(jM25824I, j9);
        }

        @Override // p488x8.Cache2.c
        /* JADX INFO: renamed from: a */
        public final int mo25955a(int i9) {
            return this.f21607j - i9;
        }

        @Override // p488x8.Cache2.c
        /* JADX INFO: renamed from: b */
        public final boolean mo25956b() {
            return ((int) (System.currentTimeMillis() / 1000)) >= this.f21608k;
        }

        @Override // p488x8.Cache2.c
        public int getType() {
            return this.f21605e;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            if (this.f21605e == 0) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("NXDOMAIN ");
                stringBuffer2.append(this.f21606i);
                stringBuffer.append(stringBuffer2.toString());
            } else {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("NXRRSET ");
                stringBuffer3.append(this.f21606i);
                stringBuffer3.append(" ");
                stringBuffer3.append(Type2.m25901d(this.f21605e));
                stringBuffer.append(stringBuffer3.toString());
            }
            stringBuffer.append(" cl = ");
            stringBuffer.append(this.f21607j);
            return stringBuffer.toString();
        }
    }

    public Cache2(int i9) {
        this.f21599b = -1;
        this.f21600c = -1;
        this.f21601d = i9;
        this.f21598a = new a(50000);
    }

    /* JADX INFO: renamed from: k */
    public static int m25940k(long j9, long j10) {
        if (j10 >= 0 && j10 < j9) {
            j9 = j10;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) + j9;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: n */
    public static void m25941n(RRset rRset, Set set) {
        if (rRset.m26042d().mo25826k() == null) {
            return;
        }
        Iterator itM26048j = rRset.m26048j();
        while (itM26048j.hasNext()) {
            Name3 name3Mo25826k = ((Record) itM26048j.next()).mo25826k();
            if (name3Mo25826k != null) {
                set.add(name3Mo25826k);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m25942b(Name3 name3, c cVar) {
        V v9 = this.f21598a.get(name3);
        if (v9 == 0) {
            this.f21598a.put(name3, cVar);
            return;
        }
        int type = cVar.getType();
        if (v9 instanceof List) {
            List list = (List) v9;
            for (int i9 = 0; i9 < list.size(); i9++) {
                if (((c) list.get(i9)).getType() == type) {
                    list.set(i9, cVar);
                    return;
                }
            }
            list.add(cVar);
        } else {
            c cVar2 = (c) v9;
            if (cVar2.getType() == type) {
                this.f21598a.put(name3, cVar);
            } else {
                LinkedList linkedList = new LinkedList();
                linkedList.add(cVar2);
                linkedList.add(cVar);
                this.f21598a.put(name3, linkedList);
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 4511. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: c */
    public p488x8.SetResponse m25943c(p488x8.Message4 r20) {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p488x8.Cache2.m25943c(x8.X):x8.K0");
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m25944d(Name3 name3, int i9, SOARecord sOARecord, int i10) {
        long jM26084r;
        if (sOARecord != null) {
            try {
                jM26084r = sOARecord.m26084r();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            jM26084r = 0;
        }
        c cVarM25949i = m25949i(name3, i9, 0);
        if (jM26084r != 0) {
            if (cVarM25949i != null && cVarM25949i.mo25955a(i10) <= 0) {
                cVarM25949i = null;
            }
            if (cVarM25949i == null) {
                m25942b(name3, new d(name3, i9, sOARecord, i10, this.f21599b));
            }
        } else if (cVarM25949i != null && cVarM25949i.mo25955a(i10) <= 0) {
            m25954p(name3, i9);
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m25945e(RRset rRset, int i9) {
        try {
            long jM26045g = rRset.m26045g();
            Name3 name3M26044f = rRset.m26044f();
            int type = rRset.getType();
            c cVarM25949i = m25949i(name3M26044f, type, 0);
            if (jM26045g != 0) {
                if (cVarM25949i != null && cVarM25949i.mo25955a(i9) <= 0) {
                    cVarM25949i = null;
                }
                if (cVarM25949i == null) {
                    m25942b(name3M26044f, rRset instanceof b ? (b) rRset : new b(rRset, i9, this.f21600c));
                }
            } else if (cVarM25949i != null && cVarM25949i.mo25955a(i9) <= 0) {
                m25954p(name3M26044f, type);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final synchronized c[] m25946f(Object obj) {
        if (!(obj instanceof List)) {
            return new c[]{(c) obj};
        }
        List list = (List) obj;
        return (c[]) list.toArray(new c[list.size()]);
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m25947g() {
        this.f21598a.clear();
    }

    /* JADX INFO: renamed from: h */
    public final synchronized Object m25948h(Name3 name3) {
        return this.f21598a.get(name3);
    }

    /* JADX INFO: renamed from: i */
    public final synchronized c m25949i(Name3 name3, int i9, int i10) {
        Object objM25948h = m25948h(name3);
        if (objM25948h == null) {
            return null;
        }
        return m25953o(name3, objM25948h, i9, i10);
    }

    /* JADX INFO: renamed from: j */
    public final int m25950j(int i9, boolean z9) {
        if (i9 == 1) {
            return z9 ? 4 : 3;
        }
        if (i9 == 2) {
            return z9 ? 4 : 3;
        }
        if (i9 == 3) {
            return 1;
        }
        throw new IllegalArgumentException("getCred: invalid section");
    }

    /* JADX INFO: renamed from: l */
    public synchronized SetResponse m25951l(Name3 name3, int i9, int i10) {
        try {
            int iM25973r = name3.m25973r();
            int i11 = iM25973r;
            while (i11 >= 1) {
                boolean z9 = i11 == 1;
                boolean z10 = i11 == iM25973r;
                Name3 name4 = z9 ? Name3.f21611m : z10 ? name3 : new Name3(name3, iM25973r - i11);
                Object obj = this.f21598a.get(name4);
                if (obj != null) {
                    if (z10 && i9 == 255) {
                        SetResponse setResponse = new SetResponse(6);
                        int i12 = 0;
                        for (c cVar : m25946f(obj)) {
                            if (cVar.mo25956b()) {
                                m25954p(name4, cVar.getType());
                            } else if ((cVar instanceof b) && cVar.mo25955a(i10) >= 0) {
                                setResponse.m25833a((b) cVar);
                                i12++;
                            }
                        }
                        if (i12 > 0) {
                            return setResponse;
                        }
                    } else if (z10) {
                        c cVarM25953o = m25953o(name4, obj, i9, i10);
                        if (cVarM25953o != null && (cVarM25953o instanceof b)) {
                            SetResponse setResponse2 = new SetResponse(6);
                            setResponse2.m25833a((b) cVarM25953o);
                            return setResponse2;
                        }
                        if (cVarM25953o != null) {
                            return new SetResponse(2);
                        }
                        c cVarM25953o2 = m25953o(name4, obj, 5, i10);
                        if (cVarM25953o2 != null && (cVarM25953o2 instanceof b)) {
                            return new SetResponse(4, (b) cVarM25953o2);
                        }
                    } else {
                        c cVarM25953o3 = m25953o(name4, obj, 39, i10);
                        if (cVarM25953o3 != null && (cVarM25953o3 instanceof b)) {
                            return new SetResponse(5, (b) cVarM25953o3);
                        }
                    }
                    c cVarM25953o4 = m25953o(name4, obj, 2, i10);
                    if (cVarM25953o4 != null && (cVarM25953o4 instanceof b)) {
                        return new SetResponse(3, (b) cVarM25953o4);
                    }
                    if (z10 && m25953o(name4, obj, 0, i10) != null) {
                        return SetResponse.m25832k(1);
                    }
                }
                i11--;
            }
            return SetResponse.m25832k(0);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    public SetResponse m25952m(Name3 name3, int i9, int i10) {
        return m25951l(name3, i9, i10);
    }

    /* JADX INFO: renamed from: o */
    public final synchronized c m25953o(Name3 name3, Object obj, int i9, int i10) {
        c cVar;
        try {
            if (i9 == 255) {
                throw new IllegalArgumentException("oneElement(ANY)");
            }
            if (!(obj instanceof List)) {
                cVar = (c) obj;
                if (cVar.getType() != i9) {
                    cVar = null;
                    break;
                }
            } else {
                List list = (List) obj;
                int i11 = 0;
                while (true) {
                    if (i11 >= list.size()) {
                        cVar = null;
                        break;
                    }
                    cVar = (c) list.get(i11);
                    if (cVar.getType() == i9) {
                        break;
                    }
                    i11++;
                }
            }
            if (cVar == null) {
                return null;
            }
            if (cVar.mo25956b()) {
                m25954p(name3, i9);
                return null;
            }
            if (cVar.mo25955a(i10) < 0) {
                return null;
            }
            return cVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: p */
    public final synchronized void m25954p(Name3 name3, int i9) {
        V v9 = this.f21598a.get(name3);
        if (v9 == 0) {
            return;
        }
        if (v9 instanceof List) {
            List list = (List) v9;
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (((c) list.get(i10)).getType() == i9) {
                    list.remove(i10);
                    if (list.size() == 0) {
                        this.f21598a.remove(name3);
                    }
                    return;
                }
            }
        } else if (((c) v9).getType() == i9) {
            this.f21598a.remove(name3);
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        synchronized (this) {
            try {
                Iterator it = this.f21598a.values().iterator();
                while (it.hasNext()) {
                    for (c cVar : m25946f(it.next())) {
                        stringBuffer.append(cVar);
                        stringBuffer.append("\n");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return stringBuffer.toString();
    }

    public Cache2() {
        this(1);
    }
}
