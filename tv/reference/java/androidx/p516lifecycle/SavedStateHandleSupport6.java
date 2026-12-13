package androidx.p516lifecycle;

import androidx.p516lifecycle.viewmodel.CreationExtras;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1$1, reason: use source file name */
/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/SavedStateHandlesVM;", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class SavedStateHandleSupport6 extends Lambda implements Function1<CreationExtras, SavedStateHandleSupport9> {
    public static final SavedStateHandleSupport6 INSTANCE = new SavedStateHandleSupport6();

    public SavedStateHandleSupport6() {
        super(1);
    }

    @Override // p522kotlin.jvm.functions.Function1
    public final SavedStateHandleSupport9 invoke(CreationExtras initializer) {
        Intrinsics.m19859f(initializer, "$this$initializer");
        return new SavedStateHandleSupport9();
    }
}
