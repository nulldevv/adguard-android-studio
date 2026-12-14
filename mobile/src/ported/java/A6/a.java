package A6;

/** LayoutBalloonLibrarySkydovesBinding.java */
public final class a implements androidx.viewbinding.ViewBinding {
    public final android.widget.FrameLayout a;
    public final android.widget.FrameLayout b;
    public final androidx.appcompat.widget.AppCompatImageView c;
    public final com.skydoves.balloon.radius.RadiusLayout d;
    public final android.widget.FrameLayout e;
    public final com.skydoves.balloon.vectortext.VectorTextView f;
    public final android.widget.FrameLayout g;

    public a(android.widget.FrameLayout frameLayout, android.widget.FrameLayout frameLayout2, androidx.appcompat.widget.AppCompatImageView appCompatImageView, com.skydoves.balloon.radius.RadiusLayout radiusLayout, android.widget.FrameLayout frameLayout3, com.skydoves.balloon.vectortext.VectorTextView vectorTextView, android.widget.FrameLayout frameLayout4) {
        this.a = frameLayout;
        this.b = frameLayout2;
        this.c = appCompatImageView;
        this.d = radiusLayout;
        this.e = frameLayout3;
        this.f = vectorTextView;
        this.g = frameLayout4;
    }

    public static A6.a a(android.view.View view) {
        android.widget.FrameLayout frameLayout = (android.widget.FrameLayout) view;
        int value = z6.q.a;
        android.view.View view2 = view.findViewById(value);
        androidx.appcompat.widget.AppCompatImageView appCompatImageView = (androidx.appcompat.widget.AppCompatImageView) view2;
        if (appCompatImageView == null) {
            android.content.res.Resources resources = view.getResources();
            String text = resources.getResourceName(value);
            String text2 = "Missing required view with ID: ".concat(text);
            NullPointerException nullPointerException = new NullPointerException(text2);
            throw nullPointerException;
        }
        int value2 = z6.q.b;
        android.view.View view3 = view.findViewById(value2);
        com.skydoves.balloon.radius.RadiusLayout radiusLayout = (com.skydoves.balloon.radius.RadiusLayout) view3;
        if (radiusLayout == null) {
            android.content.res.Resources resources2 = view.getResources();
            String text3 = resources2.getResourceName(value2);
            String text4 = "Missing required view with ID: ".concat(text3);
            NullPointerException nullPointerException2 = new NullPointerException(text4);
            throw nullPointerException2;
        }
        int value3 = z6.q.c;
        android.view.View view4 = view.findViewById(value3);
        android.widget.FrameLayout frameLayout2 = (android.widget.FrameLayout) view4;
        if (frameLayout2 == null) {
            android.content.res.Resources resources3 = view.getResources();
            String text5 = resources3.getResourceName(value3);
            String text6 = "Missing required view with ID: ".concat(text5);
            NullPointerException nullPointerException3 = new NullPointerException(text6);
            throw nullPointerException3;
        }
        int value4 = z6.q.d;
        android.view.View view5 = view.findViewById(value4);
        com.skydoves.balloon.vectortext.VectorTextView vectorTextView = (com.skydoves.balloon.vectortext.VectorTextView) view5;
        if (vectorTextView == null) {
            android.content.res.Resources resources4 = view.getResources();
            String text7 = resources4.getResourceName(value4);
            String text8 = "Missing required view with ID: ".concat(text7);
            NullPointerException nullPointerException4 = new NullPointerException(text8);
            throw nullPointerException4;
        }
        int value5 = z6.q.e;
        android.view.View view6 = view.findViewById(value5);
        android.widget.FrameLayout frameLayout3 = (android.widget.FrameLayout) view6;
        if (frameLayout3 == null) {
            android.content.res.Resources resources5 = view.getResources();
            String text9 = resources5.getResourceName(value5);
            String text10 = "Missing required view with ID: ".concat(text9);
            NullPointerException nullPointerException5 = new NullPointerException(text10);
            throw nullPointerException5;
        }
        android.widget.FrameLayout frameLayout4 = (android.widget.FrameLayout) view;
        A6.a item = new A6.a(frameLayout4, frameLayout, appCompatImageView, radiusLayout, frameLayout2, vectorTextView, frameLayout3);
        return item;
    }

    public static A6.a c(android.view.LayoutInflater layoutInflater, android.view.ViewGroup viewGroup, boolean flag) {
        int value = z6.r.a;
        android.view.View view = layoutInflater.inflate(value, viewGroup, false);
        if (!flag) {
            return A6.a.a(view);
        }
        viewGroup.addView(view);
        return A6.a.a(view);
    }

    public android.widget.FrameLayout b() {
        return this.a;
    }

    public android.view.View getRoot() {
        android.widget.FrameLayout frameLayout = this.b();
        return frameLayout;
    }
}
