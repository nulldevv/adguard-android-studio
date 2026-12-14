package A6;

/** LayoutBalloonOverlayLibrarySkydovesBinding.java */
public final class b implements androidx.viewbinding.ViewBinding {
    public final com.skydoves.balloon.overlay.BalloonAnchorOverlayView a;
    public final com.skydoves.balloon.overlay.BalloonAnchorOverlayView b;

    public b(com.skydoves.balloon.overlay.BalloonAnchorOverlayView balloonAnchorOverlayView, com.skydoves.balloon.overlay.BalloonAnchorOverlayView balloonAnchorOverlayView2) {
        this.a = balloonAnchorOverlayView;
        this.b = balloonAnchorOverlayView2;
    }

    public static A6.b a(android.view.View view) {
        if (view == null) {
            NullPointerException nullPointerException = new NullPointerException("rootView");
            throw nullPointerException;
        }
        com.skydoves.balloon.overlay.BalloonAnchorOverlayView balloonAnchorOverlayView = (com.skydoves.balloon.overlay.BalloonAnchorOverlayView) view;
        return new A6.b(balloonAnchorOverlayView, balloonAnchorOverlayView);
    }

    public static A6.b c(android.view.LayoutInflater layoutInflater, android.view.ViewGroup viewGroup, boolean flag) {
        int value = z6.r.b;
        android.view.View view = layoutInflater.inflate(value, viewGroup, false);
        if (!flag) {
            return A6.b.a(view);
        }
        viewGroup.addView(view);
        return A6.b.a(view);
    }

    public com.skydoves.balloon.overlay.BalloonAnchorOverlayView b() {
        return this.a;
    }

    public android.view.View getRoot() {
        com.skydoves.balloon.overlay.BalloonAnchorOverlayView balloonAnchorOverlayView = this.b();
        return balloonAnchorOverlayView;
    }
}
