package p038D7;

import java.lang.ref.SoftReference;
import p488t7.InterfaceC10177a;

/* JADX INFO: renamed from: D7.H, reason: use source file name */
/* JADX INFO: compiled from: ReflectProperties.java */
/* JADX INFO: loaded from: classes3.dex */
public class ReflectProperties {

    /* JADX INFO: renamed from: D7.H$a */
    /* JADX INFO: compiled from: ReflectProperties.java */
    public static class a<T> extends b<T> implements InterfaceC10177a<T> {

        /* JADX INFO: renamed from: i */
        public final InterfaceC10177a<T> f1178i;

        /* JADX INFO: renamed from: j */
        public volatile SoftReference<Object> f1179j;

        public a(T t10, InterfaceC10177a<T> interfaceC10177a) {
            if (interfaceC10177a == null) {
                m1884d(0);
            }
            this.f1179j = null;
            this.f1178i = interfaceC10177a;
            if (t10 != null) {
                this.f1179j = new SoftReference<>(m1885a(t10));
            }
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m1884d(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
        }

        @Override // p038D7.ReflectProperties.b, p488t7.InterfaceC10177a
        public T invoke() {
            Object obj;
            SoftReference<Object> softReference = this.f1179j;
            if (softReference != null && (obj = softReference.get()) != null) {
                return m1887c(obj);
            }
            T tInvoke = this.f1178i.invoke();
            this.f1179j = new SoftReference<>(m1885a(tInvoke));
            return tInvoke;
        }
    }

    /* JADX INFO: renamed from: D7.H$b */
    /* JADX INFO: compiled from: ReflectProperties.java */
    public static abstract class b<T> {

        /* JADX INFO: renamed from: e */
        public static final Object f1180e = new a();

        /* JADX INFO: renamed from: D7.H$b$a */
        /* JADX INFO: compiled from: ReflectProperties.java */
        public static class a {
        }

        /* JADX INFO: renamed from: a */
        public Object m1885a(T t10) {
            return t10 == null ? f1180e : t10;
        }

        /* JADX INFO: renamed from: b */
        public final T m1886b(Object obj, Object obj2) {
            return invoke();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: c */
        public T m1887c(Object obj) {
            if (obj == f1180e) {
                return null;
            }
            return obj;
        }

        public abstract T invoke();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m1881a(int i10) {
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties", "lazySoft"));
    }

    /* JADX INFO: renamed from: b */
    public static <T> a<T> m1882b(T t10, InterfaceC10177a<T> interfaceC10177a) {
        if (interfaceC10177a == null) {
            m1881a(0);
        }
        return new a<>(t10, interfaceC10177a);
    }

    /* JADX INFO: renamed from: c */
    public static <T> a<T> m1883c(InterfaceC10177a<T> interfaceC10177a) {
        if (interfaceC10177a == null) {
            m1881a(1);
        }
        return m1882b(null, interfaceC10177a);
    }
}
