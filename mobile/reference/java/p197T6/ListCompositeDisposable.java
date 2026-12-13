package p197T6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import p167Q6.Disposable;
import p167Q6.DisposableContainer;
import p177R6.C1895b;
import p177R6.CompositeException;
import p257Z6.ExceptionHelper;

/* JADX INFO: renamed from: T6.c, reason: use source file name */
/* JADX INFO: compiled from: ListCompositeDisposable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ListCompositeDisposable implements Disposable, DisposableContainer {

    /* JADX INFO: renamed from: e */
    public List<Disposable> f10116e;

    /* JADX INFO: renamed from: i */
    public volatile boolean f10117i;

    @Override // p167Q6.DisposableContainer
    /* JADX INFO: renamed from: a */
    public boolean mo10238a(Disposable disposable) {
        Objects.requireNonNull(disposable, "Disposable item is null");
        if (this.f10117i) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f10117i) {
                    return false;
                }
                List<Disposable> list = this.f10116e;
                if (list != null && list.remove(disposable)) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p167Q6.DisposableContainer
    /* JADX INFO: renamed from: b */
    public boolean mo10239b(Disposable disposable) {
        Objects.requireNonNull(disposable, "d is null");
        if (!this.f10117i) {
            synchronized (this) {
                try {
                    if (!this.f10117i) {
                        List linkedList = this.f10116e;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f10116e = linkedList;
                        }
                        linkedList.add(disposable);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        disposable.dispose();
        return false;
    }

    @Override // p167Q6.DisposableContainer
    /* JADX INFO: renamed from: c */
    public boolean mo10240c(Disposable disposable) {
        if (!mo10238a(disposable)) {
            return false;
        }
        disposable.dispose();
        return true;
    }

    @Override // p167Q6.Disposable
    public void dispose() {
        if (this.f10117i) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f10117i) {
                    return;
                }
                this.f10117i = true;
                List<Disposable> list = this.f10116e;
                this.f10116e = null;
                m11627f(list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m11627f(List<Disposable> list) {
        if (list == null) {
            return;
        }
        Iterator<Disposable> it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                it.next().dispose();
            } catch (Throwable th) {
                C1895b.m10372b(th);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw ExceptionHelper.m14088d((Throwable) arrayList.get(0));
        }
    }
}
