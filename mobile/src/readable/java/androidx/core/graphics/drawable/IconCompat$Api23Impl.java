package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources.NotFoundException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build.VERSION;
import androidx.core.graphics.drawable.IconCompat$Api26Impl;
import androidx.core.graphics.drawable.IconCompat$Api28Impl;
import androidx.core.graphics.drawable.IconCompat$Api30Impl;
import androidx.core.util.Preconditions;
import java.io.InputStream;

/** IconCompat.java */
class IconCompat$Api23Impl {
    private IconCompat$Api23Impl() {
    }

    public static IconCompat createFromIcon(Context context, Icon icon) {
        int number = getType(icon);
        if (number != 2) {
            if (number != 4) {
                if (number != 6) {
                    IconCompat iconCompat = new IconCompat(-1);
                    iconCompat.mObj1 = icon;
                    return iconCompat;
                } else {
                    return IconCompat.createWithAdaptiveBitmapContentUri(getUri(icon));
                }
            } else {
                return IconCompat.createWithContentUri(getUri(icon));
            }
        } else {
            String text = getResPackage(icon);

            try {
                return IconCompat.createWithResource(IconCompat.getResources(context, text), text, getResId(icon));
            } catch (NotFoundException notFoundException) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        }
    }

    public static IconCompat createFromIconInner(Object value) {
        Preconditions.checkNotNull(value);
        int number = getType(value);
        if (number != 2) {
            if (number != 4) {
                if (number != 6) {
                    IconCompat iconCompat = new IconCompat(-1);
                    iconCompat.mObj1 = value;
                    return iconCompat;
                } else {
                    return IconCompat.createWithAdaptiveBitmapContentUri(getUri(value));
                }
            } else {
                return IconCompat.createWithContentUri(getUri(value));
            }
        } else {
            return IconCompat.createWithResource(null, getResPackage(value), getResId(value));
        }
    }

    public static int getResId(Object value) {
        return IconCompat$Api28Impl.getResId(value);
    }

    public static String getResPackage(Object value) {
        return IconCompat$Api28Impl.getResPackage(value);
    }

    public static int getType(Object value) {
        return IconCompat$Api28Impl.getType(value);
    }

    public static Uri getUri(Object value) {
        return IconCompat$Api28Impl.getUri(value);
    }

    public static Drawable loadDrawable(Icon icon, Context context) {
        return icon.loadDrawable(context);
    }

    public static Icon toIcon(IconCompat iconCompat, Context context) {
        Icon icon;
        switch (iconCompat.mType) {
            case -1:
                return (Icon)iconCompat.mObj1;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                icon = Icon.createWithBitmap((Bitmap)iconCompat.mObj1);
                break;
            case 2:
                icon = Icon.createWithResource(iconCompat.getResPackage(), iconCompat.mInt1);
                break;
            case 3:
                icon = Icon.createWithData((byte[])iconCompat.mObj1, iconCompat.mInt1, iconCompat.mInt2);
                break;
            case 4:
                icon = Icon.createWithContentUri((String)iconCompat.mObj1);
                break;
            case 5:
                icon = IconCompat$Api26Impl.createWithAdaptiveBitmap((Bitmap)iconCompat.mObj1);
                break;
            case 6:
                if (VERSION.SDK_INT >= 30) {
                    icon = IconCompat$Api30Impl.createWithAdaptiveBitmapContentUri(iconCompat.getUri());
                } else {
                    if (context == null) {
                        StringBuilder builder = new StringBuilder();
                        builder.append("Context is required to resolve the file uri of the icon: ");
                        builder.append(iconCompat.getUri());
                        throw new IllegalArgumentException(builder.toString());
                    }

                    InputStream uriInputStream = iconCompat.getUriInputStream(context);
                    if (uriInputStream == null) {
                        StringBuilder builder2 = new StringBuilder();
                        builder2.append("Cannot load adaptive icon from uri: ");
                        builder2.append(iconCompat.getUri());
                        throw new IllegalStateException(builder2.toString());
                    }

                    icon = IconCompat$Api26Impl.createWithAdaptiveBitmap(BitmapFactory.decodeStream(uriInputStream));
                }
        }

        ColorStateList colorStateList = iconCompat.mTintList;
        if (colorStateList != null) {
            icon.setTintList(colorStateList);
        }

        Mode mode = iconCompat.mTintMode;
        if (mode != IconCompat.DEFAULT_TINT_MODE) {
            icon.setTintMode(mode);
        }

        return icon;
    }
}
