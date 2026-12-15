package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources.Theme;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.resources.Compatibility$Api21Impl;
import androidx.appcompat.widget.ResourceManagerInternal$InflateDelegate;
import io.sentry.android.core.w0;
import org.xmlpull.v1.XmlPullParser;

/** ResourceManagerInternal.java */
class ResourceManagerInternal$DrawableDelegate implements ResourceManagerInternal$InflateDelegate {
    public ResourceManagerInternal$DrawableDelegate() {
    }

    public Drawable createFromXmlInner(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Theme theme) {
        String classAttribute = attributeSet.getClassAttribute();
        if (classAttribute != null) {
            try {
                Drawable drawable = (Drawable)ResourceManagerInternal$DrawableDelegate.class
                    .getClassLoader()
                    .loadClass(classAttribute)
                    .asSubclass(Drawable.class)
                    .getDeclaredConstructor(null)
                    .newInstance(null);
                Compatibility$Api21Impl.inflate(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                return drawable;
            } catch (Exception error) {
                w0.e("DrawableDelegate", "Exception while inflating <drawable>", error);
            }
        }

        return null;
    }
}
