package com.skydoves.balloon;

import android.widget.PopupWindow;
import androidx.p516lifecycle.Lifecycle;
import androidx.p516lifecycle.LifecycleObserver;
import androidx.p516lifecycle.OnLifecycleEvent;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p522kotlin.Metadata;

/* JADX INFO: compiled from: Balloon.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m19802d2 = {"Lcom/skydoves/balloon/Balloon;", "Landroidx/lifecycle/LifecycleObserver;", "Lm6/E;", "onPause", "()V", "onDestroy", "Landroid/widget/PopupWindow;", "e", "Landroid/widget/PopupWindow;", "bodyWindow", IntegerTokenConverter.CONVERTER_KEY, "overlayWindow", "", "j", "Z", "destroyed", "balloon_release"}, m19803k = 1, m19804mv = {1, 4, 2})
public final class Balloon implements LifecycleObserver {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final PopupWindow bodyWindow;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final PopupWindow overlayWindow;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean destroyed;

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.destroyed = true;
        this.overlayWindow.dismiss();
        this.bodyWindow.dismiss();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        throw null;
    }
}
