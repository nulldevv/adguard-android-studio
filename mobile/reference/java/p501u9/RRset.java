package p501u9;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: u9.s0, reason: use source file name */
/* JADX INFO: compiled from: RRset.java */
/* JADX INFO: loaded from: classes3.dex */
public class RRset implements Serializable {

    /* JADX INFO: renamed from: e */
    public List f40579e;

    /* JADX INFO: renamed from: i */
    public short f40580i;

    /* JADX INFO: renamed from: j */
    public short f40581j;

    public RRset() {
        this.f40579e = new ArrayList(1);
        this.f40580i = (short) 0;
        this.f40581j = (short) 0;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m38729c(Record record) {
        if (this.f40579e.size() == 0) {
            m38737k(record);
            return;
        }
        Record recordM38730d = m38730d();
        if (!record.m38762B(recordM38730d)) {
            throw new IllegalArgumentException("record does not match rrset");
        }
        if (record.m38772q() != recordM38730d.m38772q()) {
            if (record.m38772q() > recordM38730d.m38772q()) {
                record = record.m38768i();
                record.m38763C(recordM38730d.m38772q());
            } else {
                for (int i10 = 0; i10 < this.f40579e.size(); i10++) {
                    Record recordM38768i = ((Record) this.f40579e.get(i10)).m38768i();
                    recordM38768i.m38763C(record.m38772q());
                    this.f40579e.set(i10, recordM38768i);
                }
            }
        }
        if (!this.f40579e.contains(record)) {
            m38737k(record);
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized Record m38730d() {
        if (this.f40579e.size() == 0) {
            throw new IllegalStateException("rrset is empty");
        }
        return (Record) this.f40579e.get(0);
    }

    /* JADX INFO: renamed from: e */
    public int m38731e() {
        return m38730d().m38769l();
    }

    /* JADX INFO: renamed from: f */
    public Name3 m38732f() {
        return m38730d().m38770n();
    }

    /* JADX INFO: renamed from: g */
    public synchronized long m38733g() {
        return m38730d().m38772q();
    }

    public int getType() {
        return m38730d().m38771p();
    }

    /* JADX INFO: renamed from: h */
    public final synchronized Iterator m38734h(boolean z9, boolean z10) {
        int i10;
        try {
            int size = this.f40579e.size();
            int i11 = z9 ? size - this.f40580i : this.f40580i;
            if (i11 == 0) {
                return Collections.EMPTY_LIST.iterator();
            }
            if (!z9) {
                i10 = size - this.f40580i;
            } else if (z10) {
                if (this.f40581j >= i11) {
                    this.f40581j = (short) 0;
                }
                i10 = this.f40581j;
                this.f40581j = (short) (i10 + 1);
            } else {
                i10 = 0;
            }
            ArrayList arrayList = new ArrayList(i11);
            if (z9) {
                arrayList.addAll(this.f40579e.subList(i10, i11));
                if (i10 != 0) {
                    arrayList.addAll(this.f40579e.subList(0, i10));
                }
            } else {
                arrayList.addAll(this.f40579e.subList(i10, size));
            }
            return arrayList.iterator();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    public final String m38735i(Iterator it) {
        StringBuffer stringBuffer = new StringBuffer();
        while (it.hasNext()) {
            Record record = (Record) it.next();
            stringBuffer.append("[");
            stringBuffer.append(record.m38774w());
            stringBuffer.append("]");
            if (it.hasNext()) {
                stringBuffer.append(" ");
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: j */
    public synchronized Iterator m38736j() {
        return m38734h(true, true);
    }

    /* JADX INFO: renamed from: k */
    public final void m38737k(Record record) {
        if (record instanceof RRSIGRecord) {
            this.f40579e.add(record);
            this.f40580i = (short) (this.f40580i + 1);
        } else if (this.f40580i == 0) {
            this.f40579e.add(record);
        } else {
            List list = this.f40579e;
            list.add(list.size() - this.f40580i, record);
        }
    }

    public String toString() {
        if (this.f40579e.size() == 0) {
            return "{empty}";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{ ");
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(m38732f());
        stringBuffer2.append(" ");
        stringBuffer.append(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(m38733g());
        stringBuffer3.append(" ");
        stringBuffer.append(stringBuffer3.toString());
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(DClass.m38709b(m38731e()));
        stringBuffer4.append(" ");
        stringBuffer.append(stringBuffer4.toString());
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append(Type2.m38589d(getType()));
        stringBuffer5.append(" ");
        stringBuffer.append(stringBuffer5.toString());
        stringBuffer.append(m38735i(m38734h(true, false)));
        if (this.f40580i > 0) {
            stringBuffer.append(" sigs: ");
            stringBuffer.append(m38735i(m38734h(false, false)));
        }
        stringBuffer.append(" }");
        return stringBuffer.toString();
    }

    public RRset(Record record) {
        this();
        m38737k(record);
    }

    public RRset(RRset rRset) {
        synchronized (rRset) {
            this.f40579e = (List) ((ArrayList) rRset.f40579e).clone();
            this.f40580i = rRset.f40580i;
            this.f40581j = rRset.f40581j;
        }
    }
}
