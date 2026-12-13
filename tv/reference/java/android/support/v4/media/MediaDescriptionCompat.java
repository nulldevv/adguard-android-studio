package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C2097a();

    /* JADX INFO: renamed from: e */
    public final String f7236e;

    /* JADX INFO: renamed from: i */
    public final CharSequence f7237i;

    /* JADX INFO: renamed from: j */
    public final CharSequence f7238j;

    /* JADX INFO: renamed from: k */
    public final CharSequence f7239k;

    /* JADX INFO: renamed from: l */
    public final Bitmap f7240l;

    /* JADX INFO: renamed from: m */
    public final Uri f7241m;

    /* JADX INFO: renamed from: n */
    public final Bundle f7242n;

    /* JADX INFO: renamed from: o */
    public final Uri f7243o;

    /* JADX INFO: renamed from: p */
    public MediaDescription f7244p;

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$a */
    public class C2097a implements Parcelable.Creator<MediaDescriptionCompat> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.m9033a(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i9) {
            return new MediaDescriptionCompat[i9];
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$b */
    public static final class C2098b {

        /* JADX INFO: renamed from: a */
        public String f7245a;

        /* JADX INFO: renamed from: b */
        public CharSequence f7246b;

        /* JADX INFO: renamed from: c */
        public CharSequence f7247c;

        /* JADX INFO: renamed from: d */
        public CharSequence f7248d;

        /* JADX INFO: renamed from: e */
        public Bitmap f7249e;

        /* JADX INFO: renamed from: f */
        public Uri f7250f;

        /* JADX INFO: renamed from: g */
        public Bundle f7251g;

        /* JADX INFO: renamed from: h */
        public Uri f7252h;

        /* JADX INFO: renamed from: a */
        public MediaDescriptionCompat m9038a() {
            return new MediaDescriptionCompat(this.f7245a, this.f7246b, this.f7247c, this.f7248d, this.f7249e, this.f7250f, this.f7251g, this.f7252h);
        }

        /* JADX INFO: renamed from: b */
        public C2098b m9039b(@Nullable CharSequence charSequence) {
            this.f7248d = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public C2098b m9040c(@Nullable Bundle bundle) {
            this.f7251g = bundle;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public C2098b m9041d(@Nullable Bitmap bitmap) {
            this.f7249e = bitmap;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public C2098b m9042e(@Nullable Uri uri) {
            this.f7250f = uri;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public C2098b m9043f(@Nullable String str) {
            this.f7245a = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public C2098b m9044g(@Nullable Uri uri) {
            this.f7252h = uri;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public C2098b m9045h(@Nullable CharSequence charSequence) {
            this.f7247c = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public C2098b m9046i(@Nullable CharSequence charSequence) {
            this.f7246b = charSequence;
            return this;
        }
    }

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f7236e = str;
        this.f7237i = charSequence;
        this.f7238j = charSequence2;
        this.f7239k = charSequence3;
        this.f7240l = bitmap;
        this.f7241m = uri;
        this.f7242n = bundle;
        this.f7243o = uri2;
    }

    /* JADX INFO: renamed from: a */
    public static MediaDescriptionCompat m9033a(Object obj) {
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        C2098b c2098b = new C2098b();
        MediaDescription mediaDescription = (MediaDescription) obj;
        c2098b.m9043f(mediaDescription.getMediaId());
        c2098b.m9046i(mediaDescription.getTitle());
        c2098b.m9045h(mediaDescription.getSubtitle());
        c2098b.m9039b(mediaDescription.getDescription());
        c2098b.m9041d(mediaDescription.getIconBitmap());
        c2098b.m9042e(mediaDescription.getIconUri());
        Bundle extras = mediaDescription.getExtras();
        if (extras != null) {
            extras = MediaSessionCompat.m9080c(extras);
        }
        Uri uri = extras != null ? (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uri == null) {
            bundle = extras;
        } else if (!extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || extras.size() != 2) {
            extras.remove("android.support.v4.media.description.MEDIA_URI");
            extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = extras;
        }
        c2098b.m9040c(bundle);
        if (uri != null) {
            c2098b.m9044g(uri);
        } else {
            c2098b.m9044g(mediaDescription.getMediaUri());
        }
        MediaDescriptionCompat mediaDescriptionCompatM9038a = c2098b.m9038a();
        mediaDescriptionCompatM9038a.f7244p = mediaDescription;
        return mediaDescriptionCompatM9038a;
    }

    /* JADX INFO: renamed from: b */
    public Object m9034b() {
        MediaDescription mediaDescription = this.f7244p;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builder = new MediaDescription.Builder();
        builder.setMediaId(this.f7236e);
        builder.setTitle(this.f7237i);
        builder.setSubtitle(this.f7238j);
        builder.setDescription(this.f7239k);
        builder.setIconBitmap(this.f7240l);
        builder.setIconUri(this.f7241m);
        builder.setExtras(this.f7242n);
        builder.setMediaUri(this.f7243o);
        MediaDescription mediaDescriptionBuild = builder.build();
        this.f7244p = mediaDescriptionBuild;
        return mediaDescriptionBuild;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public String m9035c() {
        return this.f7236e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f7237i) + ", " + ((Object) this.f7238j) + ", " + ((Object) this.f7239k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i9) {
        ((MediaDescription) m9034b()).writeToParcel(parcel, i9);
    }
}
