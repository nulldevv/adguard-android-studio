package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources.Theme;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.ResourceManagerInternal$InflateDelegate;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import io.sentry.android.core.w0;
import org.xmlpull.v1.XmlPullParser;

/** ResourceManagerInternal.java */
class ResourceManagerInternal$VdcInflateDelegate implements ResourceManagerInternal$InflateDelegate {
    public ResourceManagerInternal$VdcInflateDelegate() {
    }

    public Drawable createFromXmlInner(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Theme theme) {
        try {
            return VectorDrawableCompat.createFromXmlInner(context.getResources(), xmlPullParser, attributeSet, theme);
        } catch (Exception error) {
            w0.e("VdcInflateDelegate", "Exception while inflating <vector>", error);
            return null;
        }
    }
}
