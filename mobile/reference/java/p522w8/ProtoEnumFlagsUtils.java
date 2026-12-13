package p522w8;

import p098J7.CallableMemberDescriptor;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p313d8.EnumC7966j;
import p313d8.EnumC7980x;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.C, reason: use source file name */
/* JADX INFO: compiled from: ProtoEnumFlagsUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ProtoEnumFlagsUtils {

    /* JADX INFO: renamed from: w8.C$a */
    /* JADX INFO: compiled from: ProtoEnumFlagsUtils.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41554a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f41555b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f41556c;

        static {
            int[] iArr = new int[EnumC7966j.values().length];
            try {
                iArr[EnumC7966j.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7966j.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC7966j.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC7966j.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f41554a = iArr;
            int[] iArr2 = new int[CallableMemberDescriptor.a.values().length];
            try {
                iArr2[CallableMemberDescriptor.a.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CallableMemberDescriptor.a.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CallableMemberDescriptor.a.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CallableMemberDescriptor.a.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f41555b = iArr2;
            int[] iArr3 = new int[EnumC7980x.values().length];
            try {
                iArr3[EnumC7980x.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC7980x.PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnumC7980x.PRIVATE_TO_THIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC7980x.PROTECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC7980x.PUBLIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[EnumC7980x.LOCAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            f41556c = iArr3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final DescriptorVisibility2 m39587a(ProtoEnumFlags protoEnumFlags, EnumC7980x enumC7980x) {
        Intrinsics3.m34267g(protoEnumFlags, "<this>");
        switch (enumC7980x == null ? -1 : a.f41556c[enumC7980x.ordinal()]) {
            case 1:
                DescriptorVisibility2 INTERNAL = DescriptorVisibilities.f5888d;
                Intrinsics3.m34266f(INTERNAL, "INTERNAL");
                return INTERNAL;
            case 2:
                DescriptorVisibility2 PRIVATE = DescriptorVisibilities.f5885a;
                Intrinsics3.m34266f(PRIVATE, "PRIVATE");
                return PRIVATE;
            case 3:
                DescriptorVisibility2 PRIVATE_TO_THIS = DescriptorVisibilities.f5886b;
                Intrinsics3.m34266f(PRIVATE_TO_THIS, "PRIVATE_TO_THIS");
                return PRIVATE_TO_THIS;
            case 4:
                DescriptorVisibility2 PROTECTED = DescriptorVisibilities.f5887c;
                Intrinsics3.m34266f(PROTECTED, "PROTECTED");
                return PROTECTED;
            case 5:
                DescriptorVisibility2 PUBLIC = DescriptorVisibilities.f5889e;
                Intrinsics3.m34266f(PUBLIC, "PUBLIC");
                return PUBLIC;
            case 6:
                DescriptorVisibility2 LOCAL = DescriptorVisibilities.f5890f;
                Intrinsics3.m34266f(LOCAL, "LOCAL");
                return LOCAL;
            default:
                DescriptorVisibility2 PRIVATE2 = DescriptorVisibilities.f5885a;
                Intrinsics3.m34266f(PRIVATE2, "PRIVATE");
                return PRIVATE2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final CallableMemberDescriptor.a m39588b(ProtoEnumFlags protoEnumFlags, EnumC7966j enumC7966j) {
        Intrinsics3.m34267g(protoEnumFlags, "<this>");
        int i10 = enumC7966j == null ? -1 : a.f41554a[enumC7966j.ordinal()];
        if (i10 == 1) {
            return CallableMemberDescriptor.a.DECLARATION;
        }
        if (i10 == 2) {
            return CallableMemberDescriptor.a.FAKE_OVERRIDE;
        }
        if (i10 != 3) {
            return i10 != 4 ? CallableMemberDescriptor.a.DECLARATION : CallableMemberDescriptor.a.SYNTHESIZED;
        }
        return CallableMemberDescriptor.a.DELEGATION;
    }
}
