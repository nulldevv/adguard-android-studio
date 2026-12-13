package p568kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: kotlin.jvm.internal.K, reason: use source file name */
/* JADX INFO: compiled from: SpreadBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class SpreadBuilder {

    /* JADX INFO: renamed from: a */
    public final ArrayList<Object> f36710a;

    public SpreadBuilder(int i10) {
        this.f36710a = new ArrayList<>(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m34225a(Object obj) {
        this.f36710a.add(obj);
    }

    /* JADX INFO: renamed from: b */
    public void m34226b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList<Object> arrayList = this.f36710a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f36710a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f36710a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f36710a.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                this.f36710a.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    /* JADX INFO: renamed from: c */
    public int m34227c() {
        return this.f36710a.size();
    }

    /* JADX INFO: renamed from: d */
    public Object[] m34228d(Object[] objArr) {
        return this.f36710a.toArray(objArr);
    }
}
