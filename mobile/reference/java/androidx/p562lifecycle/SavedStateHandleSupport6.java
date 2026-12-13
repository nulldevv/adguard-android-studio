package androidx.p562lifecycle;

import androidx.p562lifecycle.viewmodel.CreationExtras;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1$1, reason: use source file name */
/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/SavedStateHandlesVM;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class SavedStateHandleSupport6 extends Lambda implements Function1<CreationExtras, SavedStateHandleSupport9> {
    public static final SavedStateHandleSupport6 INSTANCE = new SavedStateHandleSupport6();

    public SavedStateHandleSupport6() {
        super(1);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public final SavedStateHandleSupport9 invoke(CreationExtras initializer) {
        Intrinsics3.m34267g(initializer, "$this$initializer");
        return new SavedStateHandleSupport9();
    }
}
