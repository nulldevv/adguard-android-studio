package androidx.window.layout;

import androidx.window.sidecar.SidecarDisplayFeature;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.window.layout.SidecarAdapter$translate$checkedFeature$2, reason: use source file name */
/* JADX INFO: compiled from: SidecarAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"<anonymous>", "", "Landroidx/window/sidecar/SidecarDisplayFeature;", "invoke", "(Landroidx/window/sidecar/SidecarDisplayFeature;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 6, 0}, m19806xi = 48)
public final class SidecarAdapter3 extends Lambda implements Function1<SidecarDisplayFeature, Boolean> {
    public static final SidecarAdapter3 INSTANCE = new SidecarAdapter3();

    public SidecarAdapter3() {
        super(1);
    }

    @Override // p522kotlin.jvm.functions.Function1
    public final Boolean invoke(SidecarDisplayFeature require) {
        Intrinsics.m19859f(require, "$this$require");
        return Boolean.valueOf((require.getRect().width() == 0 && require.getRect().height() == 0) ? false : true);
    }
}
