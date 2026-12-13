package androidx.window.layout;

import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.window.layout.WindowMetricsCalculator$Companion$overrideDecorator$1, reason: use source file name */
/* JADX INFO: compiled from: WindowMetricsCalculator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19803k = 3, m19804mv = {1, 6, 0}, m19806xi = 48)
public /* synthetic */ class WindowMetricsCalculator3 extends FunctionReferenceImpl implements Function1<WindowMetricsCalculator, WindowMetricsCalculator> {
    public WindowMetricsCalculator3(Object obj) {
        super(1, obj, WindowMetricsCalculator5.class, "decorate", "decorate(Landroidx/window/layout/WindowMetricsCalculator;)Landroidx/window/layout/WindowMetricsCalculator;", 0);
    }

    @Override // p522kotlin.jvm.functions.Function1
    public final WindowMetricsCalculator invoke(WindowMetricsCalculator p9) {
        Intrinsics.m19859f(p9, "p0");
        return ((WindowMetricsCalculator5) this.receiver).decorate(p9);
    }
}
