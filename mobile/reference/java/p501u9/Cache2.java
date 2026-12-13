package p501u9;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: u9.j, reason: use source file name */
/* JADX INFO: compiled from: Cache.java */
/* JADX INFO: loaded from: classes3.dex */
public class Cache2 {

    /* JADX INFO: renamed from: a */
    public a f40506a;

    /* JADX INFO: renamed from: b */
    public int f40507b;

    /* JADX INFO: renamed from: c */
    public int f40508c;

    /* JADX INFO: renamed from: d */
    public int f40509d;

    /* JADX INFO: renamed from: u9.j$a */
    /* JADX INFO: compiled from: Cache.java */
    public static class a extends LinkedHashMap {

        /* JADX INFO: renamed from: e */
        public int f40510e;

        public a(int i10) {
            super(16, 0.75f, true);
            this.f40510e = i10;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry entry) {
            return this.f40510e >= 0 && size() > this.f40510e;
        }
    }

    /* JADX INFO: renamed from: u9.j$b */
    /* JADX INFO: compiled from: Cache.java */
    public static class b extends RRset implements c {

        /* JADX INFO: renamed from: k */
        public int f40511k;

        /* JADX INFO: renamed from: l */
        public int f40512l;

        public b(RRset rRset, int i10, long j10) {
            super(rRset);
            this.f40511k = i10;
            this.f40512l = Cache2.m38628k(rRset.m38733g(), j10);
        }

        @Override // p501u9.Cache2.c
        /* JADX INFO: renamed from: a */
        public final int mo38643a(int i10) {
            return this.f40511k - i10;
        }

        @Override // p501u9.Cache2.c
        /* JADX INFO: renamed from: b */
        public final boolean mo38644b() {
            return ((int) (System.currentTimeMillis() / 1000)) >= this.f40512l;
        }

        @Override // p501u9.RRset
        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(super.toString());
            stringBuffer.append(" cl = ");
            stringBuffer.append(this.f40511k);
            return stringBuffer.toString();
        }
    }

    /* JADX INFO: renamed from: u9.j$c */
    /* JADX INFO: compiled from: Cache.java */
    public interface c {
        /* JADX INFO: renamed from: a */
        int mo38643a(int i10);

        /* JADX INFO: renamed from: b */
        boolean mo38644b();

        int getType();
    }

    /* JADX INFO: renamed from: u9.j$d */
    /* JADX INFO: compiled from: Cache.java */
    public static class d implements c {

        /* JADX INFO: renamed from: e */
        public int f40513e;

        /* JADX INFO: renamed from: i */
        public Name3 f40514i;

        /* JADX INFO: renamed from: j */
        public int f40515j;

        /* JADX INFO: renamed from: k */
        public int f40516k;

        public d(Name3 name3, int i10, SOARecord sOARecord, int i11, long j10) {
            this.f40514i = name3;
            this.f40513e = i10;
            long jM38512I = sOARecord != null ? sOARecord.m38512I() : 0L;
            this.f40515j = i11;
            this.f40516k = Cache2.m38628k(jM38512I, j10);
        }

        @Override // p501u9.Cache2.c
        /* JADX INFO: renamed from: a */
        public final int mo38643a(int i10) {
            return this.f40515j - i10;
        }

        @Override // p501u9.Cache2.c
        /* JADX INFO: renamed from: b */
        public final boolean mo38644b() {
            return ((int) (System.currentTimeMillis() / 1000)) >= this.f40516k;
        }

        @Override // p501u9.Cache2.c
        public int getType() {
            return this.f40513e;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            if (this.f40513e == 0) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("NXDOMAIN ");
                stringBuffer2.append(this.f40514i);
                stringBuffer.append(stringBuffer2.toString());
            } else {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("NXRRSET ");
                stringBuffer3.append(this.f40514i);
                stringBuffer3.append(" ");
                stringBuffer3.append(Type2.m38589d(this.f40513e));
                stringBuffer.append(stringBuffer3.toString());
            }
            stringBuffer.append(" cl = ");
            stringBuffer.append(this.f40515j);
            return stringBuffer.toString();
        }
    }

    public Cache2(int i10) {
        this.f40507b = -1;
        this.f40508c = -1;
        this.f40509d = i10;
        this.f40506a = new a(50000);
    }

    /* JADX INFO: renamed from: k */
    public static int m38628k(long j10, long j11) {
        if (j11 >= 0 && j11 < j10) {
            j10 = j11;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) + j10;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: n */
    public static void m38629n(RRset rRset, Set set) {
        if (rRset.m38730d().mo38514k() == null) {
            return;
        }
        Iterator itM38736j = rRset.m38736j();
        while (itM38736j.hasNext()) {
            Name3 name3Mo38514k = ((Record) itM38736j.next()).mo38514k();
            if (name3Mo38514k != null) {
                set.add(name3Mo38514k);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m38630b(Name3 name3, c cVar) {
        V v10 = this.f40506a.get(name3);
        if (v10 == 0) {
            this.f40506a.put(name3, cVar);
            return;
        }
        int type = cVar.getType();
        if (v10 instanceof List) {
            List list = (List) v10;
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (((c) list.get(i10)).getType() == type) {
                    list.set(i10, cVar);
                    return;
                }
            }
            list.add(cVar);
        } else {
            c cVar2 = (c) v10;
            if (cVar2.getType() == type) {
                this.f40506a.put(name3, cVar);
            } else {
                LinkedList linkedList = new LinkedList();
                linkedList.add(cVar2);
                linkedList.add(cVar);
                this.f40506a.put(name3, linkedList);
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
    public p501u9.SetResponse m38631c(p501u9.Message4 r20) {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p501u9.Cache2.m38631c(u9.X):u9.K0");
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m38632d(Name3 name3, int i10, SOARecord sOARecord, int i11) {
        long jM38772q;
        if (sOARecord != null) {
            try {
                jM38772q = sOARecord.m38772q();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            jM38772q = 0;
        }
        c cVarM38637i = m38637i(name3, i10, 0);
        if (jM38772q != 0) {
            if (cVarM38637i != null && cVarM38637i.mo38643a(i11) <= 0) {
                cVarM38637i = null;
            }
            if (cVarM38637i == null) {
                m38630b(name3, new d(name3, i10, sOARecord, i11, this.f40507b));
            }
        } else if (cVarM38637i != null && cVarM38637i.mo38643a(i11) <= 0) {
            m38642p(name3, i10);
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m38633e(RRset rRset, int i10) {
        try {
            long jM38733g = rRset.m38733g();
            Name3 name3M38732f = rRset.m38732f();
            int type = rRset.getType();
            c cVarM38637i = m38637i(name3M38732f, type, 0);
            if (jM38733g != 0) {
                if (cVarM38637i != null && cVarM38637i.mo38643a(i10) <= 0) {
                    cVarM38637i = null;
                }
                if (cVarM38637i == null) {
                    m38630b(name3M38732f, rRset instanceof b ? (b) rRset : new b(rRset, i10, this.f40508c));
                }
            } else if (cVarM38637i != null && cVarM38637i.mo38643a(i10) <= 0) {
                m38642p(name3M38732f, type);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final synchronized c[] m38634f(Object obj) {
        if (!(obj instanceof List)) {
            return new c[]{(c) obj};
        }
        List list = (List) obj;
        return (c[]) list.toArray(new c[list.size()]);
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m38635g() {
        this.f40506a.clear();
    }

    /* JADX INFO: renamed from: h */
    public final synchronized Object m38636h(Name3 name3) {
        return this.f40506a.get(name3);
    }

    /* JADX INFO: renamed from: i */
    public final synchronized c m38637i(Name3 name3, int i10, int i11) {
        Object objM38636h = m38636h(name3);
        if (objM38636h == null) {
            return null;
        }
        return m38641o(name3, objM38636h, i10, i11);
    }

    /* JADX INFO: renamed from: j */
    public final int m38638j(int i10, boolean z9) {
        if (i10 == 1) {
            return z9 ? 4 : 3;
        }
        if (i10 == 2) {
            return z9 ? 4 : 3;
        }
        if (i10 == 3) {
            return 1;
        }
        throw new IllegalArgumentException("getCred: invalid section");
    }

    /* JADX INFO: renamed from: l */
    public synchronized SetResponse m38639l(Name3 name3, int i10, int i11) {
        try {
            int iM38661q = name3.m38661q();
            int i12 = iM38661q;
            while (i12 >= 1) {
                boolean z9 = i12 == 1;
                boolean z10 = i12 == iM38661q;
                Name3 name4 = z9 ? Name3.f40519m : z10 ? name3 : new Name3(name3, iM38661q - i12);
                Object obj = this.f40506a.get(name4);
                if (obj != null) {
                    if (z10 && i10 == 255) {
                        SetResponse setResponse = new SetResponse(6);
                        int i13 = 0;
                        for (c cVar : m38634f(obj)) {
                            if (cVar.mo38644b()) {
                                m38642p(name4, cVar.getType());
                            } else if ((cVar instanceof b) && cVar.mo38643a(i11) >= 0) {
                                setResponse.m38521a((b) cVar);
                                i13++;
                            }
                        }
                        if (i13 > 0) {
                            return setResponse;
                        }
                    } else if (z10) {
                        c cVarM38641o = m38641o(name4, obj, i10, i11);
                        if (cVarM38641o != null && (cVarM38641o instanceof b)) {
                            SetResponse setResponse2 = new SetResponse(6);
                            setResponse2.m38521a((b) cVarM38641o);
                            return setResponse2;
                        }
                        if (cVarM38641o != null) {
                            return new SetResponse(2);
                        }
                        c cVarM38641o2 = m38641o(name4, obj, 5, i11);
                        if (cVarM38641o2 != null && (cVarM38641o2 instanceof b)) {
                            return new SetResponse(4, (b) cVarM38641o2);
                        }
                    } else {
                        c cVarM38641o3 = m38641o(name4, obj, 39, i11);
                        if (cVarM38641o3 != null && (cVarM38641o3 instanceof b)) {
                            return new SetResponse(5, (b) cVarM38641o3);
                        }
                    }
                    c cVarM38641o4 = m38641o(name4, obj, 2, i11);
                    if (cVarM38641o4 != null && (cVarM38641o4 instanceof b)) {
                        return new SetResponse(3, (b) cVarM38641o4);
                    }
                    if (z10 && m38641o(name4, obj, 0, i11) != null) {
                        return SetResponse.m38520k(1);
                    }
                }
                i12--;
            }
            return SetResponse.m38520k(0);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    public SetResponse m38640m(Name3 name3, int i10, int i11) {
        return m38639l(name3, i10, i11);
    }

    /* JADX INFO: renamed from: o */
    public final synchronized c m38641o(Name3 name3, Object obj, int i10, int i11) {
        c cVar;
        try {
            if (i10 == 255) {
                throw new IllegalArgumentException("oneElement(ANY)");
            }
            if (!(obj instanceof List)) {
                cVar = (c) obj;
                if (cVar.getType() != i10) {
                    cVar = null;
                    break;
                }
            } else {
                List list = (List) obj;
                int i12 = 0;
                while (true) {
                    if (i12 >= list.size()) {
                        cVar = null;
                        break;
                    }
                    cVar = (c) list.get(i12);
                    if (cVar.getType() == i10) {
                        break;
                    }
                    i12++;
                }
            }
            if (cVar == null) {
                return null;
            }
            if (cVar.mo38644b()) {
                m38642p(name3, i10);
                return null;
            }
            if (cVar.mo38643a(i11) < 0) {
                return null;
            }
            return cVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: p */
    public final synchronized void m38642p(Name3 name3, int i10) {
        V v10 = this.f40506a.get(name3);
        if (v10 == 0) {
            return;
        }
        if (v10 instanceof List) {
            List list = (List) v10;
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (((c) list.get(i11)).getType() == i10) {
                    list.remove(i11);
                    if (list.size() == 0) {
                        this.f40506a.remove(name3);
                    }
                    return;
                }
            }
        } else if (((c) v10).getType() == i10) {
            this.f40506a.remove(name3);
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        synchronized (this) {
            try {
                Iterator it = this.f40506a.values().iterator();
                while (it.hasNext()) {
                    for (c cVar : m38634f(it.next())) {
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
