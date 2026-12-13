package androidx.p515activity;

import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$addCancellableCallback$1, reason: use source file name */
/* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
public /* synthetic */ class OnBackPressedDispatcher3 extends FunctionReferenceImpl implements InterfaceC0107a<Unit> {
    public OnBackPressedDispatcher3(Object obj) {
        super(0, obj, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
    }

    @Override // p016B6.InterfaceC0107a
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.f18551a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((OnBackPressedDispatcher) this.receiver).updateEnabledCallbacks();
    }
}
