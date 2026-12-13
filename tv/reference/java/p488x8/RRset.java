package p488x8;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: x8.s0, reason: use source file name */
/* JADX INFO: compiled from: RRset.java */
/* JADX INFO: loaded from: classes3.dex */
public class RRset implements Serializable {

    /* JADX INFO: renamed from: e */
    public List f21671e;

    /* JADX INFO: renamed from: i */
    public short f21672i;

    /* JADX INFO: renamed from: j */
    public short f21673j;

    public RRset() {
        this.f21671e = new ArrayList(1);
        this.f21672i = (short) 0;
        this.f21673j = (short) 0;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m26041c(Record record) {
        if (this.f21671e.size() == 0) {
            m26049k(record);
            return;
        }
        Record recordM26042d = m26042d();
        if (!record.m26074B(recordM26042d)) {
            throw new IllegalArgumentException("record does not match rrset");
        }
        if (record.m26084r() != recordM26042d.m26084r()) {
            if (record.m26084r() > recordM26042d.m26084r()) {
                record = record.m26080i();
                record.m26075C(recordM26042d.m26084r());
            } else {
                for (int i9 = 0; i9 < this.f21671e.size(); i9++) {
                    Record recordM26080i = ((Record) this.f21671e.get(i9)).m26080i();
                    recordM26080i.m26075C(record.m26084r());
                    this.f21671e.set(i9, recordM26080i);
                }
            }
        }
        if (!this.f21671e.contains(record)) {
            m26049k(record);
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized Record m26042d() {
        if (this.f21671e.size() == 0) {
            throw new IllegalStateException("rrset is empty");
        }
        return (Record) this.f21671e.get(0);
    }

    /* JADX INFO: renamed from: e */
    public int m26043e() {
        return m26042d().m26081l();
    }

    /* JADX INFO: renamed from: f */
    public Name3 m26044f() {
        return m26042d().m26082o();
    }

    /* JADX INFO: renamed from: g */
    public synchronized long m26045g() {
        return m26042d().m26084r();
    }

    public int getType() {
        return m26042d().m26083q();
    }

    /* JADX INFO: renamed from: h */
    public final synchronized Iterator m26046h(boolean z9, boolean z10) {
        int i9;
        try {
            int size = this.f21671e.size();
            int i10 = z9 ? size - this.f21672i : this.f21672i;
            if (i10 == 0) {
                return Collections.EMPTY_LIST.iterator();
            }
            if (!z9) {
                i9 = size - this.f21672i;
            } else if (z10) {
                if (this.f21673j >= i10) {
                    this.f21673j = (short) 0;
                }
                i9 = this.f21673j;
                this.f21673j = (short) (i9 + 1);
            } else {
                i9 = 0;
            }
            ArrayList arrayList = new ArrayList(i10);
            if (z9) {
                arrayList.addAll(this.f21671e.subList(i9, i10));
                if (i9 != 0) {
                    arrayList.addAll(this.f21671e.subList(0, i9));
                }
            } else {
                arrayList.addAll(this.f21671e.subList(i9, size));
            }
            return arrayList.iterator();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    public final String m26047i(Iterator it) {
        StringBuffer stringBuffer = new StringBuffer();
        while (it.hasNext()) {
            Record record = (Record) it.next();
            stringBuffer.append("[");
            stringBuffer.append(record.m26086w());
            stringBuffer.append("]");
            if (it.hasNext()) {
                stringBuffer.append(" ");
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: j */
    public synchronized Iterator m26048j() {
        return m26046h(true, true);
    }

    /* JADX INFO: renamed from: k */
    public final void m26049k(Record record) {
        if (record instanceof RRSIGRecord) {
            this.f21671e.add(record);
            this.f21672i = (short) (this.f21672i + 1);
        } else if (this.f21672i == 0) {
            this.f21671e.add(record);
        } else {
            List list = this.f21671e;
            list.add(list.size() - this.f21672i, record);
        }
    }

    public String toString() {
        if (this.f21671e.size() == 0) {
            return "{empty}";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{ ");
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(m26044f());
        stringBuffer2.append(" ");
        stringBuffer.append(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(m26045g());
        stringBuffer3.append(" ");
        stringBuffer.append(stringBuffer3.toString());
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(DClass.m26021b(m26043e()));
        stringBuffer4.append(" ");
        stringBuffer.append(stringBuffer4.toString());
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append(Type2.m25901d(getType()));
        stringBuffer5.append(" ");
        stringBuffer.append(stringBuffer5.toString());
        stringBuffer.append(m26047i(m26046h(true, false)));
        if (this.f21672i > 0) {
            stringBuffer.append(" sigs: ");
            stringBuffer.append(m26047i(m26046h(false, false)));
        }
        stringBuffer.append(" }");
        return stringBuffer.toString();
    }

    public RRset(Record record) {
        this();
        m26049k(record);
    }

    public RRset(RRset rRset) {
        synchronized (rRset) {
            this.f21671e = (List) ((ArrayList) rRset.f21671e).clone();
            this.f21672i = rRset.f21672i;
            this.f21673j = rRset.f21673j;
        }
    }
}
