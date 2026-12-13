package p256b7;

import p160R6.ClassDescriptor;
import p160R6.ConstructorDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p327h7.InterfaceC5530g;
import p327h7.InterfaceC5535l;
import p327h7.InterfaceC5537n;
import p327h7.InterfaceC5540q;
import p417q7.FqName;

/* JADX INFO: renamed from: b7.g, reason: use source file name */
/* JADX INFO: compiled from: JavaResolverCache.java */
/* JADX INFO: loaded from: classes3.dex */
public interface JavaResolverCache {

    /* JADX INFO: renamed from: a */
    public static final JavaResolverCache f8332a = new a();

    /* JADX INFO: renamed from: b7.g$a */
    /* JADX INFO: compiled from: JavaResolverCache.java */
    public static class a implements JavaResolverCache {
        /* JADX INFO: renamed from: f */
        public static /* synthetic */ void m10057f(int i9) {
            Object[] objArr = new Object[3];
            switch (i9) {
                case 1:
                    objArr[0] = "member";
                    break;
                case 2:
                case 4:
                case 6:
                case 8:
                    objArr[0] = "descriptor";
                    break;
                case 3:
                    objArr[0] = "element";
                    break;
                case 5:
                    objArr[0] = "field";
                    break;
                case 7:
                    objArr[0] = "javaClass";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
            switch (i9) {
                case 1:
                case 2:
                    objArr[2] = "recordMethod";
                    break;
                case 3:
                case 4:
                    objArr[2] = "recordConstructor";
                    break;
                case 5:
                case 6:
                    objArr[2] = "recordField";
                    break;
                case 7:
                case 8:
                    objArr[2] = "recordClass";
                    break;
                default:
                    objArr[2] = "getClassResolvedFromSource";
                    break;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p256b7.JavaResolverCache
        /* JADX INFO: renamed from: a */
        public void mo10052a(InterfaceC5535l interfaceC5535l, ConstructorDescriptor constructorDescriptor) {
            if (interfaceC5535l == null) {
                m10057f(3);
            }
            if (constructorDescriptor == null) {
                m10057f(4);
            }
        }

        @Override // p256b7.JavaResolverCache
        /* JADX INFO: renamed from: b */
        public void mo10053b(InterfaceC5537n interfaceC5537n, PropertyDescriptor2 propertyDescriptor2) {
            if (interfaceC5537n == null) {
                m10057f(5);
            }
            if (propertyDescriptor2 == null) {
                m10057f(6);
            }
        }

        @Override // p256b7.JavaResolverCache
        /* JADX INFO: renamed from: c */
        public void mo10054c(InterfaceC5540q interfaceC5540q, SimpleFunctionDescriptor simpleFunctionDescriptor) {
            if (interfaceC5540q == null) {
                m10057f(1);
            }
            if (simpleFunctionDescriptor == null) {
                m10057f(2);
            }
        }

        @Override // p256b7.JavaResolverCache
        /* JADX INFO: renamed from: d */
        public ClassDescriptor mo10055d(FqName fqName) {
            if (fqName != null) {
                return null;
            }
            m10057f(0);
            return null;
        }

        @Override // p256b7.JavaResolverCache
        /* JADX INFO: renamed from: e */
        public void mo10056e(InterfaceC5530g interfaceC5530g, ClassDescriptor classDescriptor) {
            if (interfaceC5530g == null) {
                m10057f(7);
            }
            if (classDescriptor == null) {
                m10057f(8);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo10052a(InterfaceC5535l interfaceC5535l, ConstructorDescriptor constructorDescriptor);

    /* JADX INFO: renamed from: b */
    void mo10053b(InterfaceC5537n interfaceC5537n, PropertyDescriptor2 propertyDescriptor2);

    /* JADX INFO: renamed from: c */
    void mo10054c(InterfaceC5540q interfaceC5540q, SimpleFunctionDescriptor simpleFunctionDescriptor);

    /* JADX INFO: renamed from: d */
    ClassDescriptor mo10055d(FqName fqName);

    /* JADX INFO: renamed from: e */
    void mo10056e(InterfaceC5530g interfaceC5530g, ClassDescriptor classDescriptor);
}
