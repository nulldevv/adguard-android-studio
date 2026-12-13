package p205W6;

import ch.qos.logback.core.CoreConstants;
import p197V7.StringsJVM;
import p417q7.ClassId;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W6.h, reason: use source file name */
/* JADX INFO: compiled from: ReflectKotlinClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectKotlinClassFinder2 {
    /* JADX INFO: renamed from: b */
    public static final String m7384b(ClassId classId) {
        String strM23562b = classId.m23556i().m23562b();
        Intrinsics.m19858e(strM23562b, "asString(...)");
        String strM7127D = StringsJVM.m7127D(strM23562b, CoreConstants.DOT, CoreConstants.DOLLAR, false, 4, null);
        if (classId.m23555h().m23564d()) {
            return strM7127D;
        }
        return classId.m23555h() + CoreConstants.DOT + strM7127D;
    }
}
