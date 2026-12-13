package p434o8;

import p009A8.KotlinType2;
import p098J7.ModuleDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o8.g */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9874g<T> {

    /* JADX INFO: renamed from: a */
    public final T f38845a;

    public AbstractC9874g(T t10) {
        this.f38845a = t10;
    }

    /* JADX INFO: renamed from: a */
    public abstract KotlinType2 mo36789a(ModuleDescriptor moduleDescriptor);

    /* JADX INFO: renamed from: b */
    public T mo36799b() {
        return this.f38845a;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            T tMo36799b = mo36799b();
            AbstractC9874g abstractC9874g = obj instanceof AbstractC9874g ? (AbstractC9874g) obj : null;
            if (!Intrinsics3.m34262b(tMo36799b, abstractC9874g != null ? abstractC9874g.mo36799b() : null)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        T tMo36799b = mo36799b();
        if (tMo36799b != null) {
            return tMo36799b.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(mo36799b());
    }
}
