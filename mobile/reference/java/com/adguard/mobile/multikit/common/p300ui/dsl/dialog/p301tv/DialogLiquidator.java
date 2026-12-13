package com.adguard.mobile.multikit.common.p300ui.dsl.dialog.p301tv;

import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.Lifecycle;
import androidx.p562lifecycle.LifecycleEventObserver;
import androidx.p562lifecycle.LifecycleOwner;
import p065G4.TvDialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: DialogLiquidator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/DialogLiquidator;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "LG4/a;", "e", "LG4/a;", "dialog", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DialogLiquidator implements LifecycleEventObserver {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final TvDialog dialog;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator$a */
    /* JADX INFO: compiled from: DialogLiquidator.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6842a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25197a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f25197a = iArr;
        }
    }

    @Override // androidx.p562lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics3.m34267g(source, "source");
        Intrinsics3.m34267g(event, "event");
        if (C6842a.f25197a[event.ordinal()] == 1) {
            this.dialog.dismiss();
        }
    }
}
