package x3;

/** BottomNavigationViewModel.kt */
public final class a extends androidx.lifecycle.ViewModel {
    public float a;
    public int b;

    public a() {
        this(0.0f, 0, 3, (kotlin.jvm.internal.h) null);
    }

    public a(float value, int value2) {
        super();
        this.a = value;
        this.b = value2;
    }

    public a(float value, int value2, int value3, kotlin.jvm.internal.h item) {
        this(((value3 & 1) != 0 ? 0.0f : value), ((value3 & 2) != 0 ? 0 : value2));
    }
}
