package p166Q5;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;
import com.airbnb.lottie.FontAssetDelegate;
import java.util.HashMap;
import java.util.Map;
import p176R5.MutablePair;
import p246Y5.Logger3;

/* JADX INFO: renamed from: Q5.a, reason: use source file name */
/* JADX INFO: compiled from: FontAssetManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class FontAssetManager {

    /* JADX INFO: renamed from: d */
    public final AssetManager f8709d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public FontAssetDelegate f8710e;

    /* JADX INFO: renamed from: a */
    public final MutablePair<String> f8706a = new MutablePair<>();

    /* JADX INFO: renamed from: b */
    public final Map<MutablePair<String>, Typeface> f8707b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final Map<String, Typeface> f8708c = new HashMap();

    /* JADX INFO: renamed from: f */
    public String f8711f = ".ttf";

    public FontAssetManager(Drawable.Callback callback, @Nullable FontAssetDelegate fontAssetDelegate) {
        this.f8710e = fontAssetDelegate;
        if (callback instanceof View) {
            this.f8709d = ((View) callback).getContext().getAssets();
        } else {
            Logger3.m13824c("LottieDrawable must be inside of a view for images to work.");
            this.f8709d = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Typeface m10230a(String str) {
        String strM24613b;
        Typeface typeface = this.f8708c.get(str);
        if (typeface != null) {
            return typeface;
        }
        FontAssetDelegate fontAssetDelegate = this.f8710e;
        Typeface typefaceM24612a = fontAssetDelegate != null ? fontAssetDelegate.m24612a(str) : null;
        FontAssetDelegate fontAssetDelegate2 = this.f8710e;
        if (fontAssetDelegate2 != null && typefaceM24612a == null && (strM24613b = fontAssetDelegate2.m24613b(str)) != null) {
            typefaceM24612a = Typeface.createFromAsset(this.f8709d, strM24613b);
        }
        if (typefaceM24612a == null) {
            typefaceM24612a = Typeface.createFromAsset(this.f8709d, "fonts/" + str + this.f8711f);
        }
        this.f8708c.put(str, typefaceM24612a);
        return typefaceM24612a;
    }

    /* JADX INFO: renamed from: b */
    public Typeface m10231b(String str, String str2) {
        this.f8706a.m10364b(str, str2);
        Typeface typeface = this.f8707b.get(this.f8706a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceM10233d = m10233d(m10230a(str), str2);
        this.f8707b.put(this.f8706a, typefaceM10233d);
        return typefaceM10233d;
    }

    /* JADX INFO: renamed from: c */
    public void m10232c(@Nullable FontAssetDelegate fontAssetDelegate) {
        this.f8710e = fontAssetDelegate;
    }

    /* JADX INFO: renamed from: d */
    public final Typeface m10233d(Typeface typeface, String str) {
        int i10;
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        if (zContains && zContains2) {
            i10 = 3;
        } else if (zContains) {
            i10 = 2;
        } else {
            i10 = zContains2 ? 1 : 0;
        }
        return typeface.getStyle() == i10 ? typeface : Typeface.create(typeface, i10);
    }
}
