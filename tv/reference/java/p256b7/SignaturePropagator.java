package p256b7;

import java.util.Collections;
import java.util.List;
import p080I7.KotlinType2;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p327h7.InterfaceC5541r;

/* JADX INFO: renamed from: b7.j, reason: use source file name */
/* JADX INFO: compiled from: SignaturePropagator.java */
/* JADX INFO: loaded from: classes3.dex */
public interface SignaturePropagator {

    /* JADX INFO: renamed from: a */
    public static final SignaturePropagator f8339a = new a();

    /* JADX INFO: renamed from: b7.j$a */
    /* JADX INFO: compiled from: SignaturePropagator.java */
    public static class a implements SignaturePropagator {
        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m10060c(int i9) {
            Object[] objArr = new Object[3];
            switch (i9) {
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
            if (i9 == 5 || i9 == 6) {
                objArr[2] = "reportSignatureErrors";
            } else {
                objArr[2] = "resolvePropagatedSignature";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p256b7.SignaturePropagator
        /* JADX INFO: renamed from: a */
        public void mo10058a(CallableMemberDescriptor callableMemberDescriptor, List<String> list) {
            if (callableMemberDescriptor == null) {
                m10060c(5);
            }
            if (list == null) {
                m10060c(6);
            }
            throw new UnsupportedOperationException("Should not be called");
        }

        @Override // p256b7.SignaturePropagator
        /* JADX INFO: renamed from: b */
        public b mo10059b(InterfaceC5541r interfaceC5541r, ClassDescriptor classDescriptor, KotlinType2 kotlinType2, KotlinType2 kotlinType3, List<ValueParameterDescriptor> list, List<TypeParameterDescriptor> list2) {
            if (interfaceC5541r == null) {
                m10060c(0);
            }
            if (classDescriptor == null) {
                m10060c(1);
            }
            if (kotlinType2 == null) {
                m10060c(2);
            }
            if (list == null) {
                m10060c(3);
            }
            if (list2 == null) {
                m10060c(4);
            }
            return new b(kotlinType2, kotlinType3, list, list2, Collections.emptyList(), false);
        }
    }

    /* JADX INFO: renamed from: b7.j$b */
    /* JADX INFO: compiled from: SignaturePropagator.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final KotlinType2 f8340a;

        /* JADX INFO: renamed from: b */
        public final KotlinType2 f8341b;

        /* JADX INFO: renamed from: c */
        public final List<ValueParameterDescriptor> f8342c;

        /* JADX INFO: renamed from: d */
        public final List<TypeParameterDescriptor> f8343d;

        /* JADX INFO: renamed from: e */
        public final List<String> f8344e;

        /* JADX INFO: renamed from: f */
        public final boolean f8345f;

        public b(KotlinType2 kotlinType2, KotlinType2 kotlinType3, List<ValueParameterDescriptor> list, List<TypeParameterDescriptor> list2, List<String> list3, boolean z9) {
            if (kotlinType2 == null) {
                m10061a(0);
            }
            if (list == null) {
                m10061a(1);
            }
            if (list2 == null) {
                m10061a(2);
            }
            if (list3 == null) {
                m10061a(3);
            }
            this.f8340a = kotlinType2;
            this.f8341b = kotlinType3;
            this.f8342c = list;
            this.f8343d = list2;
            this.f8344e = list3;
            this.f8345f = z9;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m10061a(int i9) {
            String str = (i9 == 4 || i9 == 5 || i9 == 6 || i9 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i9 == 4 || i9 == 5 || i9 == 6 || i9 == 7) ? 2 : 3];
            switch (i9) {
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
            if (i9 == 4) {
                objArr[1] = "getReturnType";
            } else if (i9 == 5) {
                objArr[1] = "getValueParameters";
            } else if (i9 == 6) {
                objArr[1] = "getTypeParameters";
            } else if (i9 != 7) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
            } else {
                objArr[1] = "getErrors";
            }
            if (i9 != 4 && i9 != 5 && i9 != 6 && i9 != 7) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i9 != 4 && i9 != 5 && i9 != 6 && i9 != 7) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: renamed from: b */
        public List<String> m10062b() {
            List<String> list = this.f8344e;
            if (list == null) {
                m10061a(7);
            }
            return list;
        }

        /* JADX INFO: renamed from: c */
        public KotlinType2 m10063c() {
            return this.f8341b;
        }

        /* JADX INFO: renamed from: d */
        public KotlinType2 m10064d() {
            KotlinType2 kotlinType2 = this.f8340a;
            if (kotlinType2 == null) {
                m10061a(4);
            }
            return kotlinType2;
        }

        /* JADX INFO: renamed from: e */
        public List<TypeParameterDescriptor> m10065e() {
            List<TypeParameterDescriptor> list = this.f8343d;
            if (list == null) {
                m10061a(6);
            }
            return list;
        }

        /* JADX INFO: renamed from: f */
        public List<ValueParameterDescriptor> m10066f() {
            List<ValueParameterDescriptor> list = this.f8342c;
            if (list == null) {
                m10061a(5);
            }
            return list;
        }

        /* JADX INFO: renamed from: g */
        public boolean m10067g() {
            return this.f8345f;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo10058a(CallableMemberDescriptor callableMemberDescriptor, List<String> list);

    /* JADX INFO: renamed from: b */
    b mo10059b(InterfaceC5541r interfaceC5541r, ClassDescriptor classDescriptor, KotlinType2 kotlinType2, KotlinType2 kotlinType3, List<ValueParameterDescriptor> list, List<TypeParameterDescriptor> list2);
}
