package p148O7;

import ch.qos.logback.core.CoreConstants;
import p139N8.StringsJVM;
import p368i8.ClassId;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O7.h, reason: use source file name */
/* JADX INFO: compiled from: ReflectKotlinClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectKotlinClassFinder2 {
    /* JADX INFO: renamed from: b */
    public static final String m9316b(ClassId classId) {
        String strM29865b = classId.m29859i().m29865b();
        Intrinsics3.m34266f(strM29865b, "asString(...)");
        String strM8981D = StringsJVM.m8981D(strM29865b, CoreConstants.DOT, CoreConstants.DOLLAR, false, 4, null);
        if (classId.m29858h().m29867d()) {
            return strM8981D;
        }
        return classId.m29858h() + CoreConstants.DOT + strM8981D;
    }
}
