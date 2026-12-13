package io.sentry;

/* JADX INFO: renamed from: io.sentry.O0, reason: use source file name */
/* JADX INFO: compiled from: OptionsContainer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class OptionsContainer<T> {

    /* JADX INFO: renamed from: a */
    public final Class<T> f14210a;

    public OptionsContainer(Class<T> cls) {
        this.f14210a = cls;
    }

    /* JADX INFO: renamed from: a */
    public static <T> OptionsContainer<T> m16139a(Class<T> cls) {
        return new OptionsContainer<>(cls);
    }

    /* JADX INFO: renamed from: b */
    public T m16140b() {
        return this.f14210a.getDeclaredConstructor(null).newInstance(null);
    }
}
