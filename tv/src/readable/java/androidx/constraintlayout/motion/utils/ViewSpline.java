package androidx.constraintlayout.motion.utils;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.motion.utils.ViewSpline$AlphaSet;
import androidx.constraintlayout.motion.utils.ViewSpline$CustomSet;
import androidx.constraintlayout.motion.utils.ViewSpline$ElevationSet;
import androidx.constraintlayout.motion.utils.ViewSpline$PathRotate;
import androidx.constraintlayout.motion.utils.ViewSpline$PivotXset;
import androidx.constraintlayout.motion.utils.ViewSpline$PivotYset;
import androidx.constraintlayout.motion.utils.ViewSpline$ProgressSet;
import androidx.constraintlayout.motion.utils.ViewSpline$RotationSet;
import androidx.constraintlayout.motion.utils.ViewSpline$RotationXset;
import androidx.constraintlayout.motion.utils.ViewSpline$RotationYset;
import androidx.constraintlayout.motion.utils.ViewSpline$ScaleXset;
import androidx.constraintlayout.motion.utils.ViewSpline$ScaleYset;
import androidx.constraintlayout.motion.utils.ViewSpline$TranslationXset;
import androidx.constraintlayout.motion.utils.ViewSpline$TranslationYset;
import androidx.constraintlayout.motion.utils.ViewSpline$TranslationZset;

public abstract class ViewSpline extends SplineSet {
    private static final String TAG = "ViewSpline";

    public static ViewSpline makeCustomSpline(String text, SparseArray sparseArray) {
        return new ViewSpline$CustomSet(text, sparseArray);
    }

    public static ViewSpline makeSpline(String text) {
        text.hashCode();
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
            case -760884510:
                if (text.equals("transformPivotX")) {
                    octet = 9;
                }
                break;
            case -760884509:
                if (text.equals("transformPivotY")) {
                    octet = 10;
                }
                break;
            case -40300674:
                if (text.equals("rotation")) {
                    octet = 11;
                }
                break;
            case -4379043:
                if (text.equals("elevation")) {
                    octet = 12;
                }
                break;
            case 37232917:
                if (text.equals("transitionPathRotate")) {
                    octet = 13;
                }
                break;
            case 92909918:
                if (text.equals("alpha")) {
                    octet = 14;
                }
                break;
            case 156108012:
                if (text.equals("waveOffset")) {
                    octet = 15;
                }
        }

        switch (octet) {
            case 0:
                return new ViewSpline$RotationXset();
            case 1:
                return new ViewSpline$RotationYset();
            case 2:
                return new ViewSpline$TranslationXset();
            case 3:
                return new ViewSpline$TranslationYset();
            case 4:
                return new ViewSpline$TranslationZset();
            case 5:
                return new ViewSpline$ProgressSet();
            case 6:
                return new ViewSpline$ScaleXset();
            case 7:
                return new ViewSpline$ScaleYset();
            case 8:
                return new ViewSpline$AlphaSet();
            case 9:
                return new ViewSpline$PivotXset();
            case 10:
                return new ViewSpline$PivotYset();
            case 11:
                return new ViewSpline$RotationSet();
            case 12:
                return new ViewSpline$ElevationSet();
            case 13:
                return new ViewSpline$PathRotate();
            case 14:
                return new ViewSpline$AlphaSet();
            case 15:
                return new ViewSpline$AlphaSet();
            default:
                return null;
        }
    }

    public abstract void setProperty(View view, float amount);
}
