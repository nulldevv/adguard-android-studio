package io.sentry;

/* JADX INFO: renamed from: io.sentry.O0, reason: use source file name */
/* JADX INFO: compiled from: OptionsContainer.java */
/* JADX INFO: loaded from: classes3.dex */
public final class OptionsContainer<T> {

    /* JADX INFO: renamed from: a */
    public final Class<T> f34062a;

    public OptionsContainer(Class<T> cls) {
        this.f34062a = cls;
    }

    /* JADX INFO: renamed from: a */
    public static <T> OptionsContainer<T> m30319a(Class<T> cls) {
        return new OptionsContainer<>(cls);
    }

    /* JADX INFO: renamed from: b */
    public T m30320b() {
        return this.f34062a.getDeclaredConstructor(null).newInstance(null);
    }
}
