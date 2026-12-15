package androidx.core.view;

import android.os.CancellationSignal;
import android.view.View;
import android.view.Window;
import android.view.animation.Interpolator;
import androidx.core.view.WindowInsetsControllerCompat$Impl;
import androidx.core.view.WindowInsetsControllerCompat$OnControllableInsetsChangedListener;

/** WindowInsetsControllerCompat.java */
class WindowInsetsControllerCompat$Impl20 extends WindowInsetsControllerCompat$Impl {
    private final SoftwareKeyboardControllerCompat mSoftwareKeyboardControllerCompat;
    protected final Window mWindow;

    public WindowInsetsControllerCompat$Impl20(Window mWindow, SoftwareKeyboardControllerCompat mSoftwareKeyboardControllerCompat) {
        this.mWindow = mWindow;
        this.mSoftwareKeyboardControllerCompat = mSoftwareKeyboardControllerCompat;
    }

    private void hideForType(int number) {
        if (number != 1) {
            if (number != 2) {
                if (number == 8) {
                    this.mSoftwareKeyboardControllerCompat.hide();
                }
            } else {
                this.setSystemUiFlag(2);
            }
        } else {
            this.setSystemUiFlag(4);
        }
    }

    private void showForType(int number) {
        if (number != 1) {
            if (number != 2) {
                if (number == 8) {
                    this.mSoftwareKeyboardControllerCompat.show();
                }
            } else {
                this.unsetSystemUiFlag(2);
            }
        } else {
            this.unsetSystemUiFlag(4);
            this.unsetWindowFlag(1024);
        }
    }

    public void addOnControllableInsetsChangedListener(WindowInsetsControllerCompat$OnControllableInsetsChangedListener onControllableInsetsChangedListener) {
    }

    public void controlWindowInsetsAnimation(int number, long number2, Interpolator interpolator, CancellationSignal cancellationSignal, WindowInsetsAnimationControlListenerCompat windowInsetsAnimationControlListenerCompat) {
    }

    public int getSystemBarsBehavior() {
        return 0;
    }

    public void hide(int number) {
        for (byte octet = 1; octet <= 256; octet <<= 1) {
            if ((number & octet) != 0) {
                this.hideForType(octet);
            }
        }
    }

    public void removeOnControllableInsetsChangedListener(WindowInsetsControllerCompat$OnControllableInsetsChangedListener onControllableInsetsChangedListener) {
    }

    public void setSystemBarsBehavior(int number) {
        if (number != 0) {
            if (number != 1) {
                if (number == 2) {
                    this.unsetSystemUiFlag(2048);
                    this.setSystemUiFlag(4096);
                }
            } else {
                this.unsetSystemUiFlag(4096);
                this.setSystemUiFlag(2048);
            }
        } else {
            this.unsetSystemUiFlag(6144);
        }
    }

    public void setSystemUiFlag(int number) {
        View decorView = this.mWindow.getDecorView();
        decorView.setSystemUiVisibility(number | decorView.getSystemUiVisibility());
    }

    public void setWindowFlag(int number) {
        this.mWindow.addFlags(number);
    }

    public void show(int number) {
        for (byte octet = 1; octet <= 256; octet <<= 1) {
            if ((number & octet) != 0) {
                this.showForType(octet);
            }
        }
    }

    public void unsetSystemUiFlag(int number) {
        View decorView = this.mWindow.getDecorView();
        decorView.setSystemUiVisibility(~number & decorView.getSystemUiVisibility());
    }

    public void unsetWindowFlag(int number) {
        this.mWindow.clearFlags(number);
    }
}
