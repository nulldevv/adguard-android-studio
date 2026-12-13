package p222Y5;

import java.util.ArrayList;
import java.util.Objects;
import p231Z5.C1959b;
import p231Z5.CompositeException;
import p326h6.ExceptionHelper;
import p326h6.OpenHashSet;

/* JADX INFO: renamed from: Y5.a, reason: use source file name */
/* JADX INFO: compiled from: CompositeDisposable.java */
/* JADX INFO: loaded from: classes2.dex */
public final class CompositeDisposable implements Disposable, DisposableContainer {

    /* JADX INFO: renamed from: e */
    public OpenHashSet<Disposable> f6653e;

    /* JADX INFO: renamed from: i */
    public volatile boolean f6654i;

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
        Objects.requireNonNull(disposable, "disposable is null");
        if (!this.f6654i) {
            synchronized (this) {
                try {
                    if (!this.f6654i) {
                        OpenHashSet<Disposable> openHashSet = this.f6653e;
                        if (openHashSet == null) {
                            openHashSet = new OpenHashSet<>();
                            this.f6653e = openHashSet;
                        }
                        openHashSet.m15370a(disposable);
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
        Objects.requireNonNull(disposable, "disposable is null");
        if (this.f6654i) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f6654i) {
                    return false;
                }
                OpenHashSet<Disposable> openHashSet = this.f6653e;
                if (openHashSet != null && openHashSet.m15373e(disposable)) {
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
        if (this.f6654i) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f6654i) {
                    return;
                }
                this.f6654i = true;
                OpenHashSet<Disposable> openHashSet = this.f6653e;
                this.f6653e = null;
                m8291f(openHashSet);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m8291f(OpenHashSet<Disposable> openHashSet) {
        if (openHashSet == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : openHashSet.m15371b()) {
            if (obj instanceof Disposable) {
                try {
                    ((Disposable) obj).dispose();
                } catch (Throwable th) {
                    C1959b.m8485b(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw ExceptionHelper.m15368d((Throwable) arrayList.get(0));
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m8292g() {
        return this.f6654i;
    }
}
