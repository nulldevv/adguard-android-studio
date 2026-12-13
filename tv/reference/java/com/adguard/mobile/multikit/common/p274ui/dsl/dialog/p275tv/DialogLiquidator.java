package com.adguard.mobile.multikit.common.p274ui.dsl.dialog.p275tv;

import androidx.core.app.NotificationCompat;
import androidx.p516lifecycle.Lifecycle;
import androidx.p516lifecycle.LifecycleEventObserver;
import androidx.p516lifecycle.LifecycleOwner;
import p058G3.TvDialog2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DialogLiquidator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;", "Landroidx/lifecycle/LifecycleEventObserver;", "LG3/c;", "dialog", "<init>", "(LG3/c;)V", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "e", "LG3/c;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DialogLiquidator implements LifecycleEventObserver {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final TvDialog2 dialog;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator$a */
    /* JADX INFO: compiled from: DialogLiquidator.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4252a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10878a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f10878a = iArr;
        }
    }

    public DialogLiquidator(TvDialog2 dialog) {
        Intrinsics.m19859f(dialog, "dialog");
        this.dialog = dialog;
    }

    @Override // androidx.p516lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.m19859f(source, "source");
        Intrinsics.m19859f(event, "event");
        if (C4252a.f10878a[event.ordinal()] == 1) {
            this.dialog.dismiss();
        }
    }
}
