package p068G7;

import java.util.Set;
import p098J7.ClassDescriptor;
import p334f7._Collections;
import p368i8.ClassId;
import p412m8.DescriptorUtils;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G7.d, reason: use source file name */
/* JADX INFO: compiled from: CompanionObjectMappingUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CompanionObjectMappingUtils {
    /* JADX INFO: renamed from: a */
    public static final boolean m3895a(CompanionObjectMapping companionObjectMapping, ClassDescriptor classDescriptor) {
        Intrinsics3.m34267g(companionObjectMapping, "<this>");
        Intrinsics3.m34267g(classDescriptor, "classDescriptor");
        if (DescriptorUtils.m35202x(classDescriptor)) {
            Set<ClassId> setM3894b = companionObjectMapping.m3894b();
            ClassId classIdM37638k = DescriptorUtils2.m37638k(classDescriptor);
            if (_Collections.m28197b0(setM3894b, classIdM37638k != null ? classIdM37638k.m29857g() : null)) {
                return true;
            }
        }
        return false;
    }
}
