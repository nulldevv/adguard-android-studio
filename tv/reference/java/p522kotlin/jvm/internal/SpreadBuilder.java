package p522kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: kotlin.jvm.internal.J, reason: use source file name */
/* JADX INFO: compiled from: SpreadBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class SpreadBuilder {

    /* JADX INFO: renamed from: a */
    public final ArrayList<Object> f16748a;

    public SpreadBuilder(int i9) {
        this.f16748a = new ArrayList<>(i9);
    }

    /* JADX INFO: renamed from: a */
    public void m19818a(Object obj) {
        this.f16748a.add(obj);
    }

    /* JADX INFO: renamed from: b */
    public void m19819b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList<Object> arrayList = this.f16748a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f16748a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f16748a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f16748a.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                this.f16748a.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    /* JADX INFO: renamed from: c */
    public int m19820c() {
        return this.f16748a.size();
    }

    /* JADX INFO: renamed from: d */
    public Object[] m19821d(Object[] objArr) {
        return this.f16748a.toArray(objArr);
    }
}
