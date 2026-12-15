package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources.Theme;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat;
import androidx.appcompat.widget.ResourceManagerInternal$InflateDelegate;
import io.sentry.android.core.w0;
import org.xmlpull.v1.XmlPullParser;

/** ResourceManagerInternal.java */
class ResourceManagerInternal$AsldcInflateDelegate implements ResourceManagerInternal$InflateDelegate {
    public ResourceManagerInternal$AsldcInflateDelegate() {
    }

    public Drawable createFromXmlInner(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Theme theme) {
        try {
            return AnimatedStateListDrawableCompat.createFromXmlInner(context, context.getResources(), xmlPullParser, attributeSet, theme);
        } catch (Exception error) {
            w0.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", error);
            return null;
        }
    }
}
