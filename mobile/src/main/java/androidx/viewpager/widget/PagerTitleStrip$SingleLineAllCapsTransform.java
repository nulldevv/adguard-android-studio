package androidx.viewpager.widget;

import android.content.Context;
import android.text.method.SingleLineTransformationMethod;
import android.view.View;
import java.util.Locale;

/** PagerTitleStrip.java */
class PagerTitleStrip$SingleLineAllCapsTransform extends SingleLineTransformationMethod {
    private Locale mLocale;

    public PagerTitleStrip$SingleLineAllCapsTransform(Context context) {
        this.mLocale = context.getResources().getConfiguration().locale;
    }

    public CharSequence getTransformation(CharSequence transformation, View view) {
        transformation = super.getTransformation(transformation, view);
        String text;
        if (transformation != null) {
            text = transformation.toString().toUpperCase(this.mLocale);
        } else {
            text = null;
        }

        return text;
    }
}
