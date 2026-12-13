package p255b6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import p222Y5.Disposable;
import p222Y5.DisposableContainer;
import p231Z5.C1959b;
import p231Z5.CompositeException;
import p326h6.ExceptionHelper;

/* JADX INFO: renamed from: b6.c, reason: use source file name */
/* JADX INFO: compiled from: ListCompositeDisposable.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ListCompositeDisposable implements Disposable, DisposableContainer {

    /* JADX INFO: renamed from: e */
    public List<Disposable> f8305e;

    /* JADX INFO: renamed from: i */
    public volatile boolean f8306i;

    @Override // p222Y5.DisposableContainer
    /* JADX INFO: renamed from: a */
    public boolean mo8288a(Disposable disposable) {
        if (!mo8290c(disposable)) {
            return false;
        }
        disposable.dispose();
        return true;
    }

    @Override // p222Y5.DisposableContainer
    /* JADX INFO: renamed from: b */
    public boolean mo8289b(Disposable disposable) {
        Objects.requireNonNull(disposable, "d is null");
        if (!this.f8306i) {
            synchronized (this) {
                try {
                    if (!this.f8306i) {
                        List linkedList = this.f8305e;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f8305e = linkedList;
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

    @Override // p222Y5.DisposableContainer
    /* JADX INFO: renamed from: c */
    public boolean mo8290c(Disposable disposable) {
        Objects.requireNonNull(disposable, "Disposable item is null");
        if (this.f8306i) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f8306i) {
                    return false;
                }
                List<Disposable> list = this.f8305e;
                if (list != null && list.remove(disposable)) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p222Y5.Disposable
    public void dispose() {
        if (this.f8306i) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f8306i) {
                    return;
                }
                this.f8306i = true;
                List<Disposable> list = this.f8305e;
                this.f8305e = null;
                m10026f(list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m10026f(List<Disposable> list) {
        if (list == null) {
            return;
        }
        Iterator<Disposable> it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                it.next().dispose();
            } catch (Throwable th) {
                C1959b.m8485b(th);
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
            throw ExceptionHelper.m15368d((Throwable) arrayList.get(0));
        }
    }
}
