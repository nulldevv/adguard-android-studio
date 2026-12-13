package p113M4;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;
import com.airbnb.lottie.FontAssetDelegate;
import java.util.HashMap;
import java.util.Map;
import p122N4.MutablePair;
import p185U4.Logger3;

/* JADX INFO: renamed from: M4.a, reason: use source file name */
/* JADX INFO: compiled from: FontAssetManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class FontAssetManager {

    /* JADX INFO: renamed from: d */
    public final AssetManager f3411d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public FontAssetDelegate f3412e;

    /* JADX INFO: renamed from: a */
    public final MutablePair<String> f3408a = new MutablePair<>();

    /* JADX INFO: renamed from: b */
    public final Map<MutablePair<String>, Typeface> f3409b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final Map<String, Typeface> f3410c = new HashMap();

    /* JADX INFO: renamed from: f */
    public String f3413f = ".ttf";

    public FontAssetManager(Drawable.Callback callback, @Nullable FontAssetDelegate fontAssetDelegate) {
        this.f3412e = fontAssetDelegate;
        if (callback instanceof View) {
            this.f3411d = ((View) callback).getContext().getAssets();
        } else {
            Logger3.m6533c("LottieDrawable must be inside of a view for images to work.");
            this.f3411d = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Typeface m4110a(String str) {
        String strM12635b;
        Typeface typeface = this.f3410c.get(str);
        if (typeface != null) {
            return typeface;
        }
        FontAssetDelegate fontAssetDelegate = this.f3412e;
        Typeface typefaceM12634a = fontAssetDelegate != null ? fontAssetDelegate.m12634a(str) : null;
        FontAssetDelegate fontAssetDelegate2 = this.f3412e;
        if (fontAssetDelegate2 != null && typefaceM12634a == null && (strM12635b = fontAssetDelegate2.m12635b(str)) != null) {
            typefaceM12634a = Typeface.createFromAsset(this.f3411d, strM12635b);
        }
        if (typefaceM12634a == null) {
            typefaceM12634a = Typeface.createFromAsset(this.f3411d, "fonts/" + str + this.f3413f);
        }
        this.f3410c.put(str, typefaceM12634a);
        return typefaceM12634a;
    }

    /* JADX INFO: renamed from: b */
    public Typeface m4111b(String str, String str2) {
        this.f3408a.m4568b(str, str2);
        Typeface typeface = this.f3409b.get(this.f3408a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceM4113d = m4113d(m4110a(str), str2);
        this.f3409b.put(this.f3408a, typefaceM4113d);
        return typefaceM4113d;
    }

    /* JADX INFO: renamed from: c */
    public void m4112c(@Nullable FontAssetDelegate fontAssetDelegate) {
        this.f3412e = fontAssetDelegate;
    }

    /* JADX INFO: renamed from: d */
    public final Typeface m4113d(Typeface typeface, String str) {
        int i9;
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        if (zContains && zContains2) {
            i9 = 3;
        } else if (zContains) {
            i9 = 2;
        } else {
            i9 = zContains2 ? 1 : 0;
        }
        return typeface.getStyle() == i9 ? typeface : Typeface.create(typeface, i9);
    }
}
