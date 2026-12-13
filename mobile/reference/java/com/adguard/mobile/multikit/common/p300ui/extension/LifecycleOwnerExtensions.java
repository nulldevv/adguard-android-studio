package com.adguard.mobile.multikit.common.p300ui.extension;

import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.Lifecycle;
import androidx.p562lifecycle.LifecycleEventObserver;
import androidx.p562lifecycle.LifecycleOwner;
import p014B3.LifecycleOwner2;
import p014B3.ViewLifecycleState;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.OwnerConnector, reason: use source file name */
/* JADX INFO: compiled from: LifecycleOwnerExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\f\u0012\u0004\u0012\u00020\u00020\u0001j\u0002`\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/extension/OwnerConnector;", "LB3/b;", "LB3/d;", "Lcom/adguard/mobile/multikit/common/lifecycle/ViewLifecycleOwner;", "Landroidx/lifecycle/LifecycleEventObserver;", "<init>", "()V", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "e", "(Landroidx/lifecycle/Lifecycle$Event;)LB3/d;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
final class LifecycleOwnerExtensions extends LifecycleOwner2<ViewLifecycleState> implements LifecycleEventObserver {

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.OwnerConnector$a */
    /* JADX INFO: compiled from: LifecycleOwnerExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6867a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25254a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_ANY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f25254a = iArr;
        }
    }

    /* JADX INFO: renamed from: e */
    public final ViewLifecycleState m23972e(Lifecycle.Event event) {
        switch (C6867a.f25254a[event.ordinal()]) {
            case 1:
                return ViewLifecycleState.Resumed;
            case 2:
                return ViewLifecycleState.Destroyed;
            case 3:
                return ViewLifecycleState.Paused;
            case 4:
                return null;
            case 5:
                return ViewLifecycleState.Paused;
            case 6:
                return ViewLifecycleState.Created;
            case 7:
                return ViewLifecycleState.Resumed;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // androidx.p562lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics3.m34267g(source, "source");
        Intrinsics3.m34267g(event, "event");
        ViewLifecycleState viewLifecycleStateM23972e = m23972e(event);
        if (viewLifecycleStateM23972e == null) {
            return;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            source.getLifecycle().removeObserver(this);
        }
        m704c(viewLifecycleStateM23972e);
    }
}
