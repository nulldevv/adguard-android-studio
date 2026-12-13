package p167Q6;

import java.util.ArrayList;
import java.util.Objects;
import p177R6.C1895b;
import p177R6.CompositeException;
import p257Z6.ExceptionHelper;
import p257Z6.OpenHashSet;

/* JADX INFO: renamed from: Q6.a, reason: use source file name */
/* JADX INFO: compiled from: CompositeDisposable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CompositeDisposable implements Disposable, DisposableContainer {

    /* JADX INFO: renamed from: e */
    public OpenHashSet<Disposable> f8716e;

    /* JADX INFO: renamed from: i */
    public volatile boolean f8717i;

    @Override // p167Q6.DisposableContainer
    /* JADX INFO: renamed from: a */
    public boolean mo10238a(Disposable disposable) {
        Objects.requireNonNull(disposable, "disposable is null");
        if (this.f8717i) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f8717i) {
                    return false;
                }
                OpenHashSet<Disposable> openHashSet = this.f8716e;
                if (openHashSet != null && openHashSet.m14093e(disposable)) {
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
        Objects.requireNonNull(disposable, "disposable is null");
        if (!this.f8717i) {
            synchronized (this) {
                try {
                    if (!this.f8717i) {
                        OpenHashSet<Disposable> openHashSet = this.f8716e;
                        if (openHashSet == null) {
                            openHashSet = new OpenHashSet<>();
                            this.f8716e = openHashSet;
                        }
                        openHashSet.m14090a(disposable);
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
        if (this.f8717i) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f8717i) {
                    return;
                }
                this.f8717i = true;
                OpenHashSet<Disposable> openHashSet = this.f8716e;
                this.f8716e = null;
                m10241f(openHashSet);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m10241f(OpenHashSet<Disposable> openHashSet) {
        if (openHashSet == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : openHashSet.m14091b()) {
            if (obj instanceof Disposable) {
                try {
                    ((Disposable) obj).dispose();
                } catch (Throwable th) {
                    C1895b.m10372b(th);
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
            throw ExceptionHelper.m14088d((Throwable) arrayList.get(0));
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m10242g() {
        return this.f8717i;
    }
}
