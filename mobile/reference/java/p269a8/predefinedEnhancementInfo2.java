package p269a8;

import java.util.List;
import p334f7.Collections4;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: a8.k, reason: use source file name */
/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class predefinedEnhancementInfo2 {

    /* JADX INFO: renamed from: a */
    public final predefinedEnhancementInfo4 f12998a;

    /* JADX INFO: renamed from: b */
    public final List<predefinedEnhancementInfo4> f12999b;

    /* JADX WARN: Multi-variable type inference failed */
    public predefinedEnhancementInfo2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    public final List<predefinedEnhancementInfo4> m14503a() {
        return this.f12999b;
    }

    /* JADX INFO: renamed from: b */
    public final predefinedEnhancementInfo4 m14504b() {
        return this.f12998a;
    }

    public predefinedEnhancementInfo2(predefinedEnhancementInfo4 predefinedenhancementinfo4, List<predefinedEnhancementInfo4> parametersInfo) {
        Intrinsics3.m34267g(parametersInfo, "parametersInfo");
        this.f12998a = predefinedenhancementinfo4;
        this.f12999b = parametersInfo;
    }

    public /* synthetic */ predefinedEnhancementInfo2(predefinedEnhancementInfo4 predefinedenhancementinfo4, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : predefinedenhancementinfo4, (i10 & 2) != 0 ? Collections4.m28624m() : list);
    }
}
