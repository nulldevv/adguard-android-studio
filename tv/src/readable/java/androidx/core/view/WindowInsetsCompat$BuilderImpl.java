package androidx.core.view;

import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat$Type;

/** WindowInsetsCompat.java */
class WindowInsetsCompat$BuilderImpl {
    private final WindowInsetsCompat mInsets;
    Insets[] mInsetsTypeMask;

    public WindowInsetsCompat$BuilderImpl() {
        this(new WindowInsetsCompat(null));
    }

    public WindowInsetsCompat$BuilderImpl(WindowInsetsCompat mInsets) {
        this.mInsets = mInsets;
    }

    public final void applyInsetTypes() {
        Insets[] mInsetsTypeMask = this.mInsetsTypeMask;
        if (mInsetsTypeMask != null) {
            Insets insets = mInsetsTypeMask[WindowInsetsCompat$Type.indexOf(1)];
            Insets insets2 = this.mInsetsTypeMask[WindowInsetsCompat$Type.indexOf(2)];
            Insets insets3 = insets2;
            if (insets2 == null) {
                insets3 = this.mInsets.getInsets(2);
            }

            insets2 = insets;
            if (insets == null) {
                insets2 = this.mInsets.getInsets(1);
            }

            this.setSystemWindowInsets(Insets.max(insets2, insets3));
            Insets insets4 = this.mInsetsTypeMask[WindowInsetsCompat$Type.indexOf(16)];
            if (insets4 != null) {
                this.setSystemGestureInsets(insets4);
            }

            Insets insets5 = this.mInsetsTypeMask[WindowInsetsCompat$Type.indexOf(32)];
            if (insets5 != null) {
                this.setMandatorySystemGestureInsets(insets5);
            }

            Insets insets6 = this.mInsetsTypeMask[WindowInsetsCompat$Type.indexOf(64)];
            if (insets6 != null) {
                this.setTappableElementInsets(insets6);
            }
        }
    }

    public WindowInsetsCompat build() {
        this.applyInsetTypes();
        return this.mInsets;
    }

    public void setDisplayCutout(DisplayCutoutCompat displayCutoutCompat) {
    }

    public void setInsets(int number, Insets insets) {
        if (this.mInsetsTypeMask == null) {
            this.mInsetsTypeMask = new Insets[9];
        }

        for (byte octet = 1; octet <= 256; octet <<= 1) {
            if ((number & octet) != 0) {
                this.mInsetsTypeMask[WindowInsetsCompat$Type.indexOf(octet)] = insets;
            }
        }
    }

    public void setInsetsIgnoringVisibility(int number, Insets insets) {
        if (number == 8) {
            throw new IllegalArgumentException("Ignoring visibility inset not available for IME");
        }
    }

    public void setMandatorySystemGestureInsets(Insets insets) {
    }

    public void setStableInsets(Insets insets) {
    }

    public void setSystemGestureInsets(Insets insets) {
    }

    public void setSystemWindowInsets(Insets insets) {
    }

    public void setTappableElementInsets(Insets insets) {
    }

    public void setVisible(int number, boolean flag) {
    }
}
