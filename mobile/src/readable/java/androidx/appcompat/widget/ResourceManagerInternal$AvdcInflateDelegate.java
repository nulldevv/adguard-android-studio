package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources.Theme;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.ResourceManagerInternal$InflateDelegate;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import io.sentry.android.core.w0;
import org.xmlpull.v1.XmlPullParser;

/** ResourceManagerInternal.java */
class ResourceManagerInternal$AvdcInflateDelegate implements ResourceManagerInternal$InflateDelegate {
    public ResourceManagerInternal$AvdcInflateDelegate() {
    }

    public Drawable createFromXmlInner(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Theme theme) {
        try {
            return AnimatedVectorDrawableCompat.createFromXmlInner(context, context.getResources(), xmlPullParser, attributeSet, theme);
        } catch (Exception error) {
            w0.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", error);
            return null;
        }
    }
}
