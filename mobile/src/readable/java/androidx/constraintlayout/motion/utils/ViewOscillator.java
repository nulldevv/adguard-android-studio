package androidx.constraintlayout.motion.utils;

import android.view.View;
import androidx.constraintlayout.core.motion.utils.KeyCycleOscillator;
import androidx.constraintlayout.motion.utils.ViewOscillator$AlphaSet;
import androidx.constraintlayout.motion.utils.ViewOscillator$CustomSet;
import androidx.constraintlayout.motion.utils.ViewOscillator$ElevationSet;
import androidx.constraintlayout.motion.utils.ViewOscillator$PathRotateSet;
import androidx.constraintlayout.motion.utils.ViewOscillator$ProgressSet;
import androidx.constraintlayout.motion.utils.ViewOscillator$RotationSet;
import androidx.constraintlayout.motion.utils.ViewOscillator$RotationXset;
import androidx.constraintlayout.motion.utils.ViewOscillator$RotationYset;
import androidx.constraintlayout.motion.utils.ViewOscillator$ScaleXset;
import androidx.constraintlayout.motion.utils.ViewOscillator$ScaleYset;
import androidx.constraintlayout.motion.utils.ViewOscillator$TranslationXset;
import androidx.constraintlayout.motion.utils.ViewOscillator$TranslationYset;
import androidx.constraintlayout.motion.utils.ViewOscillator$TranslationZset;

public abstract class ViewOscillator extends KeyCycleOscillator {
    private static final String TAG = "ViewOscillator";

    public static ViewOscillator makeSpline(String text) {
        if (text.startsWith("CUSTOM")) {
            return new ViewOscillator$CustomSet();
        } else {
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case -1249320806:
                    if (text.equals("rotationX")) {
                        octet = 0;
                    }
                    break;
                case -1249320805:
                    if (text.equals("rotationY")) {
                        octet = 1;
                    }
                    break;
                case -1225497657:
                    if (text.equals("translationX")) {
                        octet = 2;
                    }
                    break;
                case -1225497656:
                    if (text.equals("translationY")) {
                        octet = 3;
                    }
                    break;
                case -1225497655:
                    if (text.equals("translationZ")) {
                        octet = 4;
                    }
                    break;
                case -1001078227:
                    if (text.equals("progress")) {
                        octet = 5;
                    }
                    break;
                case -908189618:
                    if (text.equals("scaleX")) {
                        octet = 6;
                    }
                    break;
                case -908189617:
                    if (text.equals("scaleY")) {
                        octet = 7;
                    }
                    break;
                case -797520672:
                    if (text.equals("waveVariesBy")) {
                        octet = 8;
                    }
                    break;
                case -40300674:
                    if (text.equals("rotation")) {
                        octet = 9;
                    }
                    break;
                case -4379043:
                    if (text.equals("elevation")) {
                        octet = 10;
                    }
                    break;
                case 37232917:
                    if (text.equals("transitionPathRotate")) {
                        octet = 11;
                    }
                    break;
                case 92909918:
                    if (text.equals("alpha")) {
                        octet = 12;
                    }
                    break;
                case 156108012:
                    if (text.equals("waveOffset")) {
                        octet = 13;
                    }
            }

            switch (octet) {
                case 0:
                    return new ViewOscillator$RotationXset();
                case 1:
                    return new ViewOscillator$RotationYset();
                case 2:
                    return new ViewOscillator$TranslationXset();
                case 3:
                    return new ViewOscillator$TranslationYset();
                case 4:
                    return new ViewOscillator$TranslationZset();
                case 5:
                    return new ViewOscillator$ProgressSet();
                case 6:
                    return new ViewOscillator$ScaleXset();
                case 7:
                    return new ViewOscillator$ScaleYset();
                case 8:
                    return new ViewOscillator$AlphaSet();
                case 9:
                    return new ViewOscillator$RotationSet();
                case 10:
                    return new ViewOscillator$ElevationSet();
                case 11:
                    return new ViewOscillator$PathRotateSet();
                case 12:
                    return new ViewOscillator$AlphaSet();
                case 13:
                    return new ViewOscillator$AlphaSet();
                default:
                    return null;
            }
        }
    }

    public abstract void setProperty(View view, float amount);
}
