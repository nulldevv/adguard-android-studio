package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

/** MediaDescriptionCompat.java */
public final class MediaDescriptionCompat$b {
    public String a;
    public CharSequence b;
    public CharSequence c;
    public CharSequence d;
    public Bitmap e;
    public Uri f;
    public Bundle g;
    public Uri h;

    public MediaDescriptionCompat a() {
        return new MediaDescriptionCompat(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public MediaDescriptionCompat$b b(CharSequence charSequence) {
        this.d = charSequence;
        return this;
    }

    public MediaDescriptionCompat$b c(Bundle bundle) {
        this.g = bundle;
        return this;
    }

    public MediaDescriptionCompat$b d(Bitmap bitmap) {
        this.e = bitmap;
        return this;
    }

    public MediaDescriptionCompat$b e(Uri uri) {
        this.f = uri;
        return this;
    }

    public MediaDescriptionCompat$b f(String text) {
        this.a = text;
        return this;
    }

    public MediaDescriptionCompat$b g(Uri uri) {
        this.h = uri;
        return this;
    }

    public MediaDescriptionCompat$b h(CharSequence charSequence) {
        this.c = charSequence;
        return this;
    }

    public MediaDescriptionCompat$b i(CharSequence charSequence) {
        this.b = charSequence;
        return this;
    }
}
