package androidx.window.layout;

import androidx.window.sidecar.SidecarDisplayFeature;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.window.layout.SidecarAdapter$translate$checkedFeature$3, reason: use source file name */
/* JADX INFO: compiled from: SidecarAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"<anonymous>", "", "Landroidx/window/sidecar/SidecarDisplayFeature;", "invoke", "(Landroidx/window/sidecar/SidecarDisplayFeature;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 6, 0}, m34213xi = 48)
public final class SidecarAdapter4 extends Lambda implements Function1<SidecarDisplayFeature, Boolean> {
    public static final SidecarAdapter4 INSTANCE = new SidecarAdapter4();

    public SidecarAdapter4() {
        super(1);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public final Boolean invoke(SidecarDisplayFeature require) {
        Intrinsics3.m34267g(require, "$this$require");
        boolean z9 = true;
        if (require.getType() == 1 && require.getRect().width() != 0 && require.getRect().height() != 0) {
            z9 = false;
        }
        return Boolean.valueOf(z9);
    }
}
