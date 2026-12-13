package androidx.window.layout;

import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.window.layout.WindowMetricsCalculator$Companion$overrideDecorator$1, reason: use source file name */
/* JADX INFO: compiled from: WindowMetricsCalculator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34210k = 3, m34211mv = {1, 6, 0}, m34213xi = 48)
public /* synthetic */ class WindowMetricsCalculator3 extends FunctionReferenceImpl implements Function1<WindowMetricsCalculator, WindowMetricsCalculator> {
    public WindowMetricsCalculator3(Object obj) {
        super(1, obj, WindowMetricsCalculator5.class, "decorate", "decorate(Landroidx/window/layout/WindowMetricsCalculator;)Landroidx/window/layout/WindowMetricsCalculator;", 0);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public final WindowMetricsCalculator invoke(WindowMetricsCalculator p10) {
        Intrinsics3.m34267g(p10, "p0");
        return ((WindowMetricsCalculator5) this.receiver).decorate(p10);
    }
}
