package p337i7;

import java.util.List;
import p386n6.Collections5;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i7.k, reason: use source file name */
/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class predefinedEnhancementInfo2 {

    /* JADX INFO: renamed from: a */
    public final predefinedEnhancementInfo4 f14005a;

    /* JADX INFO: renamed from: b */
    public final List<predefinedEnhancementInfo4> f14006b;

    /* JADX WARN: Multi-variable type inference failed */
    public predefinedEnhancementInfo2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    public final List<predefinedEnhancementInfo4> m15738a() {
        return this.f14006b;
    }

    /* JADX INFO: renamed from: b */
    public final predefinedEnhancementInfo4 m15739b() {
        return this.f14005a;
    }

    public predefinedEnhancementInfo2(predefinedEnhancementInfo4 predefinedenhancementinfo4, List<predefinedEnhancementInfo4> parametersInfo) {
        Intrinsics.m19859f(parametersInfo, "parametersInfo");
        this.f14005a = predefinedenhancementinfo4;
        this.f14006b = parametersInfo;
    }

    public /* synthetic */ predefinedEnhancementInfo2(predefinedEnhancementInfo4 predefinedenhancementinfo4, List list, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? null : predefinedenhancementinfo4, (i9 & 2) != 0 ? Collections5.m22325m() : list);
    }
}
