package p198T7;

import java.util.Collections;
import java.util.List;
import p009A8.KotlinType2;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p258Z7.InterfaceC2692r;

/* JADX INFO: renamed from: T7.j, reason: use source file name */
/* JADX INFO: compiled from: SignaturePropagator.java */
/* JADX INFO: loaded from: classes3.dex */
public interface SignaturePropagator {

    /* JADX INFO: renamed from: a */
    public static final SignaturePropagator f10150a = new a();

    /* JADX INFO: renamed from: T7.j$a */
    /* JADX INFO: compiled from: SignaturePropagator.java */
    public static class a implements SignaturePropagator {
        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m11661c(int i10) {
            Object[] objArr = new Object[3];
            switch (i10) {
                case 1:
                    objArr[0] = "owner";
                    break;
                case 2:
                    objArr[0] = "returnType";
                    break;
                case 3:
                    objArr[0] = "valueParameters";
                    break;
                case 4:
                    objArr[0] = "typeParameters";
                    break;
                case 5:
                    objArr[0] = "descriptor";
                    break;
                case 6:
                    objArr[0] = "signatureErrors";
                    break;
                default:
                    objArr[0] = "method";
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
            if (i10 == 5 || i10 == 6) {
                objArr[2] = "reportSignatureErrors";
            } else {
                objArr[2] = "resolvePropagatedSignature";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p198T7.SignaturePropagator
        /* JADX INFO: renamed from: a */
        public void mo11659a(CallableMemberDescriptor callableMemberDescriptor, List<String> list) {
            if (callableMemberDescriptor == null) {
                m11661c(5);
            }
            if (list == null) {
                m11661c(6);
            }
            throw new UnsupportedOperationException("Should not be called");
        }

        @Override // p198T7.SignaturePropagator
        /* JADX INFO: renamed from: b */
        public b mo11660b(InterfaceC2692r interfaceC2692r, ClassDescriptor classDescriptor, KotlinType2 kotlinType2, KotlinType2 kotlinType3, List<ValueParameterDescriptor> list, List<TypeParameterDescriptor> list2) {
            if (interfaceC2692r == null) {
                m11661c(0);
            }
            if (classDescriptor == null) {
                m11661c(1);
            }
            if (kotlinType2 == null) {
                m11661c(2);
            }
            if (list == null) {
                m11661c(3);
            }
            if (list2 == null) {
                m11661c(4);
            }
            return new b(kotlinType2, kotlinType3, list, list2, Collections.emptyList(), false);
        }
    }

    /* JADX INFO: renamed from: T7.j$b */
    /* JADX INFO: compiled from: SignaturePropagator.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final KotlinType2 f10151a;

        /* JADX INFO: renamed from: b */
        public final KotlinType2 f10152b;

        /* JADX INFO: renamed from: c */
        public final List<ValueParameterDescriptor> f10153c;

        /* JADX INFO: renamed from: d */
        public final List<TypeParameterDescriptor> f10154d;

        /* JADX INFO: renamed from: e */
        public final List<String> f10155e;

        /* JADX INFO: renamed from: f */
        public final boolean f10156f;

        public b(KotlinType2 kotlinType2, KotlinType2 kotlinType3, List<ValueParameterDescriptor> list, List<TypeParameterDescriptor> list2, List<String> list3, boolean z9) {
            if (kotlinType2 == null) {
                m11662a(0);
            }
            if (list == null) {
                m11662a(1);
            }
            if (list2 == null) {
                m11662a(2);
            }
            if (list3 == null) {
                m11662a(3);
            }
            this.f10151a = kotlinType2;
            this.f10152b = kotlinType3;
            this.f10153c = list;
            this.f10154d = list2;
            this.f10155e = list3;
            this.f10156f = z9;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m11662a(int i10) {
            String str = (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
            switch (i10) {
                case 1:
                    objArr[0] = "valueParameters";
                    break;
                case 2:
                    objArr[0] = "typeParameters";
                    break;
                case 3:
                    objArr[0] = "signatureErrors";
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
                    break;
                default:
                    objArr[0] = "returnType";
                    break;
            }
            if (i10 == 4) {
                objArr[1] = "getReturnType";
            } else if (i10 == 5) {
                objArr[1] = "getValueParameters";
            } else if (i10 == 6) {
                objArr[1] = "getTypeParameters";
            } else if (i10 != 7) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
            } else {
                objArr[1] = "getErrors";
            }
            if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: renamed from: b */
        public List<String> m11663b() {
            List<String> list = this.f10155e;
            if (list == null) {
                m11662a(7);
            }
            return list;
        }

        /* JADX INFO: renamed from: c */
        public KotlinType2 m11664c() {
            return this.f10152b;
        }

        /* JADX INFO: renamed from: d */
        public KotlinType2 m11665d() {
            KotlinType2 kotlinType2 = this.f10151a;
            if (kotlinType2 == null) {
                m11662a(4);
            }
            return kotlinType2;
        }

        /* JADX INFO: renamed from: e */
        public List<TypeParameterDescriptor> m11666e() {
            List<TypeParameterDescriptor> list = this.f10154d;
            if (list == null) {
                m11662a(6);
            }
            return list;
        }

        /* JADX INFO: renamed from: f */
        public List<ValueParameterDescriptor> m11667f() {
            List<ValueParameterDescriptor> list = this.f10153c;
            if (list == null) {
                m11662a(5);
            }
            return list;
        }

        /* JADX INFO: renamed from: g */
        public boolean m11668g() {
            return this.f10156f;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo11659a(CallableMemberDescriptor callableMemberDescriptor, List<String> list);

    /* JADX INFO: renamed from: b */
    b mo11660b(InterfaceC2692r interfaceC2692r, ClassDescriptor classDescriptor, KotlinType2 kotlinType2, KotlinType2 kotlinType3, List<ValueParameterDescriptor> list, List<TypeParameterDescriptor> list2);
}
