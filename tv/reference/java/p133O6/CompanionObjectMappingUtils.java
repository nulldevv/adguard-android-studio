package p133O6;

import java.util.Set;
import p160R6.ClassDescriptor;
import p386n6._Collections;
import p417q7.ClassId;
import p457u7.DescriptorUtils;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: O6.d, reason: use source file name */
/* JADX INFO: compiled from: CompanionObjectMappingUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CompanionObjectMappingUtils {
    /* JADX INFO: renamed from: a */
    public static final boolean m4836a(CompanionObjectMapping companionObjectMapping, ClassDescriptor classDescriptor) {
        Intrinsics.m19859f(companionObjectMapping, "<this>");
        Intrinsics.m19859f(classDescriptor, "classDescriptor");
        if (DescriptorUtils.m25329x(classDescriptor)) {
            Set<ClassId> setM4835b = companionObjectMapping.m4835b();
            ClassId classIdM26263k = DescriptorUtils2.m26263k(classDescriptor);
            if (_Collections.m21905b0(setM4835b, classIdM26263k != null ? classIdM26263k.m23554g() : null)) {
                return true;
            }
        }
        return false;
    }
}
