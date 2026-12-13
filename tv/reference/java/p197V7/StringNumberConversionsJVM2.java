package p197V7;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V7.v, reason: use source file name */
/* JADX INFO: compiled from: StringNumberConversionsJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"", "", "k", "(Ljava/lang/String;)Ljava/lang/Float;", "", "j", "(Ljava/lang/String;)Ljava/lang/Double;", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/text/StringsKt")
public class StringNumberConversionsJVM2 extends StringBuilder2 {
    /* JADX INFO: renamed from: j */
    public static Double m7117j(String str) {
        Intrinsics.m19859f(str, "<this>");
        try {
            if (StringNumberConversionsJVM.value.m7021e(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static Float m7118k(String str) {
        Intrinsics.m19859f(str, "<this>");
        try {
            if (StringNumberConversionsJVM.value.m7021e(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
