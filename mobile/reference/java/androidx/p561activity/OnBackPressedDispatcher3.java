package androidx.p561activity;

import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$addCancellableCallback$1, reason: use source file name */
/* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
public /* synthetic */ class OnBackPressedDispatcher3 extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
    public OnBackPressedDispatcher3(Object obj) {
        super(0, obj, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
    }

    @Override // p488t7.InterfaceC10177a
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((OnBackPressedDispatcher) this.receiver).updateEnabledCallbacks();
    }
}
