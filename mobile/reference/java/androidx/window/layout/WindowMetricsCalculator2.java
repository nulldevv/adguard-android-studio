package androidx.window.layout;

import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.window.layout.WindowMetricsCalculator$Companion$decorator$1, reason: use source file name */
/* JADX INFO: compiled from: WindowMetricsCalculator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "Landroidx/window/layout/WindowMetricsCalculator;", "it", "invoke"}, m34210k = 3, m34211mv = {1, 6, 0}, m34213xi = 48)
public final class WindowMetricsCalculator2 extends Lambda implements Function1<WindowMetricsCalculator, WindowMetricsCalculator> {
    public static final WindowMetricsCalculator2 INSTANCE = new WindowMetricsCalculator2();

    public WindowMetricsCalculator2() {
        super(1);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public final WindowMetricsCalculator invoke(WindowMetricsCalculator it) {
        Intrinsics3.m34267g(it, "it");
        return it;
    }
}
