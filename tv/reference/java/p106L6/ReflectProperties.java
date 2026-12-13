package p106L6;

import java.lang.ref.SoftReference;
import p016B6.InterfaceC0107a;

/* JADX INFO: renamed from: L6.H, reason: use source file name */
/* JADX INFO: compiled from: ReflectProperties.java */
/* JADX INFO: loaded from: classes3.dex */
public class ReflectProperties {

    /* JADX INFO: renamed from: L6.H$a */
    /* JADX INFO: compiled from: ReflectProperties.java */
    public static class a<T> extends b<T> implements InterfaceC0107a<T> {

        /* JADX INFO: renamed from: i */
        public final InterfaceC0107a<T> f3066i;

        /* JADX INFO: renamed from: j */
        public volatile SoftReference<Object> f3067j;

        public a(T t9, InterfaceC0107a<T> interfaceC0107a) {
            if (interfaceC0107a == null) {
                m3728d(0);
            }
            this.f3067j = null;
            this.f3066i = interfaceC0107a;
            if (t9 != null) {
                this.f3067j = new SoftReference<>(m3729a(t9));
            }
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m3728d(int i9) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
        }

        @Override // p106L6.ReflectProperties.b, p016B6.InterfaceC0107a
        public T invoke() {
            Object obj;
            SoftReference<Object> softReference = this.f3067j;
            if (softReference != null && (obj = softReference.get()) != null) {
                return m3731c(obj);
            }
            T tInvoke = this.f3066i.invoke();
            this.f3067j = new SoftReference<>(m3729a(tInvoke));
            return tInvoke;
        }
    }

    /* JADX INFO: renamed from: L6.H$b */
    /* JADX INFO: compiled from: ReflectProperties.java */
    public static abstract class b<T> {

        /* JADX INFO: renamed from: e */
        public static final Object f3068e = new a();

        /* JADX INFO: renamed from: L6.H$b$a */
        /* JADX INFO: compiled from: ReflectProperties.java */
        public static class a {
        }

        /* JADX INFO: renamed from: a */
        public Object m3729a(T t9) {
            return t9 == null ? f3068e : t9;
        }

        /* JADX INFO: renamed from: b */
        public final T m3730b(Object obj, Object obj2) {
            return invoke();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: c */
        public T m3731c(Object obj) {
            if (obj == f3068e) {
                return null;
            }
            return obj;
        }

        public abstract T invoke();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m3725a(int i9) {
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties", "lazySoft"));
    }

    /* JADX INFO: renamed from: b */
    public static <T> a<T> m3726b(InterfaceC0107a<T> interfaceC0107a) {
        if (interfaceC0107a == null) {
            m3725a(1);
        }
        return m3727c(null, interfaceC0107a);
    }

    /* JADX INFO: renamed from: c */
    public static <T> a<T> m3727c(T t9, InterfaceC0107a<T> interfaceC0107a) {
        if (interfaceC0107a == null) {
            m3725a(0);
        }
        return new a<>(t9, interfaceC0107a);
    }
}
