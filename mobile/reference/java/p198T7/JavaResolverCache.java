package p198T7;

import p098J7.ClassDescriptor;
import p098J7.ConstructorDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p258Z7.InterfaceC2681g;
import p258Z7.InterfaceC2686l;
import p258Z7.InterfaceC2688n;
import p258Z7.InterfaceC2691q;
import p368i8.FqName;

/* JADX INFO: renamed from: T7.g, reason: use source file name */
/* JADX INFO: compiled from: JavaResolverCache.java */
/* JADX INFO: loaded from: classes3.dex */
public interface JavaResolverCache {

    /* JADX INFO: renamed from: a */
    public static final JavaResolverCache f10143a = new a();

    /* JADX INFO: renamed from: T7.g$a */
    /* JADX INFO: compiled from: JavaResolverCache.java */
    public static class a implements JavaResolverCache {
        /* JADX INFO: renamed from: f */
        public static /* synthetic */ void m11658f(int i10) {
            Object[] objArr = new Object[3];
            switch (i10) {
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
            switch (i10) {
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

        @Override // p198T7.JavaResolverCache
        /* JADX INFO: renamed from: a */
        public void mo11653a(InterfaceC2686l interfaceC2686l, ConstructorDescriptor constructorDescriptor) {
            if (interfaceC2686l == null) {
                m11658f(3);
            }
            if (constructorDescriptor == null) {
                m11658f(4);
            }
        }

        @Override // p198T7.JavaResolverCache
        /* JADX INFO: renamed from: b */
        public ClassDescriptor mo11654b(FqName fqName) {
            if (fqName != null) {
                return null;
            }
            m11658f(0);
            return null;
        }

        @Override // p198T7.JavaResolverCache
        /* JADX INFO: renamed from: c */
        public void mo11655c(InterfaceC2681g interfaceC2681g, ClassDescriptor classDescriptor) {
            if (interfaceC2681g == null) {
                m11658f(7);
            }
            if (classDescriptor == null) {
                m11658f(8);
            }
        }

        @Override // p198T7.JavaResolverCache
        /* JADX INFO: renamed from: d */
        public void mo11656d(InterfaceC2691q interfaceC2691q, SimpleFunctionDescriptor simpleFunctionDescriptor) {
            if (interfaceC2691q == null) {
                m11658f(1);
            }
            if (simpleFunctionDescriptor == null) {
                m11658f(2);
            }
        }

        @Override // p198T7.JavaResolverCache
        /* JADX INFO: renamed from: e */
        public void mo11657e(InterfaceC2688n interfaceC2688n, PropertyDescriptor2 propertyDescriptor2) {
            if (interfaceC2688n == null) {
                m11658f(5);
            }
            if (propertyDescriptor2 == null) {
                m11658f(6);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo11653a(InterfaceC2686l interfaceC2686l, ConstructorDescriptor constructorDescriptor);

    /* JADX INFO: renamed from: b */
    ClassDescriptor mo11654b(FqName fqName);

    /* JADX INFO: renamed from: c */
    void mo11655c(InterfaceC2681g interfaceC2681g, ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: d */
    void mo11656d(InterfaceC2691q interfaceC2691q, SimpleFunctionDescriptor simpleFunctionDescriptor);

    /* JADX INFO: renamed from: e */
    void mo11657e(InterfaceC2688n interfaceC2688n, PropertyDescriptor2 propertyDescriptor2);
}
