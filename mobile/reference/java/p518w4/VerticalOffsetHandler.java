package p518w4;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p363i3.C8495b;
import p538y3.DimensionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w4.f, reason: use source file name */
/* JADX INFO: compiled from: VerticalOffsetHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\n\u0010\b¨\u0006\f"}, m34209d2 = {"Lw4/f;", "Lw4/h;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "e", "()F", "topOffset", DateTokenConverter.CONVERTER_KEY, "bottomOffset", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class VerticalOffsetHandler extends VerticalOffsetHandler2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalOffsetHandler(Context context) {
        super(context);
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: d */
    public final float m39551d() {
        Float fM1363a = getBottom().m1363a();
        return fM1363a != null ? fM1363a.floatValue() : DimensionExtensions.m40373b(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33065E0);
    }

    /* JADX INFO: renamed from: e */
    public final float m39552e() {
        Float fM1363a = getTop().m1363a();
        return fM1363a != null ? fM1363a.floatValue() : DimensionExtensions.m40373b(getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), C8495b.f33099V0);
    }
}
