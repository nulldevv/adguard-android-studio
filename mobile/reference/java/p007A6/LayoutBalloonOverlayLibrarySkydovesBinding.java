package p007A6;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.skydoves.balloon.overlay.BalloonAnchorOverlayView;
import p551z6.C10785r;

/* JADX INFO: renamed from: A6.b, reason: use source file name */
/* JADX INFO: compiled from: LayoutBalloonOverlayLibrarySkydovesBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class LayoutBalloonOverlayLibrarySkydovesBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final BalloonAnchorOverlayView f249a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final BalloonAnchorOverlayView f250b;

    public LayoutBalloonOverlayLibrarySkydovesBinding(@NonNull BalloonAnchorOverlayView balloonAnchorOverlayView, @NonNull BalloonAnchorOverlayView balloonAnchorOverlayView2) {
        this.f249a = balloonAnchorOverlayView;
        this.f250b = balloonAnchorOverlayView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static LayoutBalloonOverlayLibrarySkydovesBinding m219a(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        BalloonAnchorOverlayView balloonAnchorOverlayView = (BalloonAnchorOverlayView) view;
        return new LayoutBalloonOverlayLibrarySkydovesBinding(balloonAnchorOverlayView, balloonAnchorOverlayView);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static LayoutBalloonOverlayLibrarySkydovesBinding m220c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z9) {
        View viewInflate = layoutInflater.inflate(C10785r.f42412b, viewGroup, false);
        if (z9) {
            viewGroup.addView(viewInflate);
        }
        return m219a(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BalloonAnchorOverlayView getRoot() {
        return this.f249a;
    }
}
