package p477w7;

import p080I7.KotlinType2;
import p160R6.ModuleDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w7.g */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7384g<T> {

    /* JADX INFO: renamed from: a */
    public final T f21293a;

    public AbstractC7384g(T t9) {
        this.f21293a = t9;
    }

    /* JADX INFO: renamed from: a */
    public abstract KotlinType2 mo25646a(ModuleDescriptor moduleDescriptor);

    /* JADX INFO: renamed from: b */
    public T mo25656b() {
        return this.f21293a;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            T tMo25656b = mo25656b();
            AbstractC7384g abstractC7384g = obj instanceof AbstractC7384g ? (AbstractC7384g) obj : null;
            if (!Intrinsics.m19854a(tMo25656b, abstractC7384g != null ? abstractC7384g.mo25656b() : null)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        T tMo25656b = mo25656b();
        if (tMo25656b != null) {
            return tMo25656b.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(mo25656b());
    }
}
