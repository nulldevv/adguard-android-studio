package p044E7;

import p160R6.CallableMemberDescriptor;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p367l7.EnumC6536j;
import p367l7.EnumC6550x;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.C, reason: use source file name */
/* JADX INFO: compiled from: ProtoEnumFlagsUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ProtoEnumFlagsUtils {

    /* JADX INFO: renamed from: E7.C$a */
    /* JADX INFO: compiled from: ProtoEnumFlagsUtils.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1012a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f1013b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f1014c;

        static {
            int[] iArr = new int[EnumC6536j.values().length];
            try {
                iArr[EnumC6536j.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6536j.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6536j.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6536j.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f1012a = iArr;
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
            f1013b = iArr2;
            int[] iArr3 = new int[EnumC6550x.values().length];
            try {
                iArr3[EnumC6550x.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC6550x.PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnumC6550x.PRIVATE_TO_THIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC6550x.PROTECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC6550x.PUBLIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[EnumC6550x.LOCAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            f1014c = iArr3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final DescriptorVisibility2 m1206a(ProtoEnumFlags protoEnumFlags, EnumC6550x enumC6550x) {
        Intrinsics.m19859f(protoEnumFlags, "<this>");
        switch (enumC6550x == null ? -1 : a.f1014c[enumC6550x.ordinal()]) {
            case 1:
                DescriptorVisibility2 INTERNAL = DescriptorVisibilities.f5125d;
                Intrinsics.m19858e(INTERNAL, "INTERNAL");
                return INTERNAL;
            case 2:
                DescriptorVisibility2 PRIVATE = DescriptorVisibilities.f5122a;
                Intrinsics.m19858e(PRIVATE, "PRIVATE");
                return PRIVATE;
            case 3:
                DescriptorVisibility2 PRIVATE_TO_THIS = DescriptorVisibilities.f5123b;
                Intrinsics.m19858e(PRIVATE_TO_THIS, "PRIVATE_TO_THIS");
                return PRIVATE_TO_THIS;
            case 4:
                DescriptorVisibility2 PROTECTED = DescriptorVisibilities.f5124c;
                Intrinsics.m19858e(PROTECTED, "PROTECTED");
                return PROTECTED;
            case 5:
                DescriptorVisibility2 PUBLIC = DescriptorVisibilities.f5126e;
                Intrinsics.m19858e(PUBLIC, "PUBLIC");
                return PUBLIC;
            case 6:
                DescriptorVisibility2 LOCAL = DescriptorVisibilities.f5127f;
                Intrinsics.m19858e(LOCAL, "LOCAL");
                return LOCAL;
            default:
                DescriptorVisibility2 PRIVATE2 = DescriptorVisibilities.f5122a;
                Intrinsics.m19858e(PRIVATE2, "PRIVATE");
                return PRIVATE2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final CallableMemberDescriptor.a m1207b(ProtoEnumFlags protoEnumFlags, EnumC6536j enumC6536j) {
        Intrinsics.m19859f(protoEnumFlags, "<this>");
        int i9 = enumC6536j == null ? -1 : a.f1012a[enumC6536j.ordinal()];
        if (i9 == 1) {
            return CallableMemberDescriptor.a.DECLARATION;
        }
        if (i9 == 2) {
            return CallableMemberDescriptor.a.FAKE_OVERRIDE;
        }
        if (i9 != 3) {
            return i9 != 4 ? CallableMemberDescriptor.a.DECLARATION : CallableMemberDescriptor.a.SYNTHESIZED;
        }
        return CallableMemberDescriptor.a.DELEGATION;
    }
}
