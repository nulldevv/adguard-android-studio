package com.adguard.mobile.multikit.common.p274ui.extension;

import androidx.core.app.NotificationCompat;
import androidx.p516lifecycle.Lifecycle;
import androidx.p516lifecycle.LifecycleEventObserver;
import androidx.p516lifecycle.LifecycleOwner;
import p039E2.LifecycleOwner2;
import p039E2.ViewLifecycleState;
import p376m6.NoWhenBranchMatchedException;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.OwnerConnector, reason: use source file name */
/* JADX INFO: compiled from: LifecycleOwnerExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\f\u0012\u0004\u0012\u00020\u00020\u0001j\u0002`\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/extension/OwnerConnector;", "LE2/b;", "LE2/d;", "Lcom/adguard/mobile/multikit/common/lifecycle/ViewLifecycleOwner;", "Landroidx/lifecycle/LifecycleEventObserver;", "<init>", "()V", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "b", "(Landroidx/lifecycle/Lifecycle$Event;)LE2/d;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
final class LifecycleOwnerExtensions extends LifecycleOwner2<ViewLifecycleState> implements LifecycleEventObserver {

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.OwnerConnector$a */
    /* JADX INFO: compiled from: LifecycleOwnerExtensions.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4277a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10935a;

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
            f10935a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public final ViewLifecycleState m12034b(Lifecycle.Event event) {
        switch (C4277a.f10935a[event.ordinal()]) {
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

    @Override // androidx.p516lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.m19859f(source, "source");
        Intrinsics.m19859f(event, "event");
        ViewLifecycleState viewLifecycleStateM12034b = m12034b(event);
        if (viewLifecycleStateM12034b == null) {
            return;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            source.getLifecycle().removeObserver(this);
        }
        m1137a(viewLifecycleStateM12034b);
    }
}
