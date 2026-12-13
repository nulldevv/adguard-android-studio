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
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C2807a();

    /* JADX INFO: renamed from: e */
    public final String f13072e;

    /* JADX INFO: renamed from: i */
    public final CharSequence f13073i;

    /* JADX INFO: renamed from: j */
    public final CharSequence f13074j;

    /* JADX INFO: renamed from: k */
    public final CharSequence f13075k;

    /* JADX INFO: renamed from: l */
    public final Bitmap f13076l;

    /* JADX INFO: renamed from: m */
    public final Uri f13077m;

    /* JADX INFO: renamed from: n */
    public final Bundle f13078n;

    /* JADX INFO: renamed from: o */
    public final Uri f13079o;

    /* JADX INFO: renamed from: p */
    public MediaDescription f13080p;

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$a */
    public class C2807a implements Parcelable.Creator<MediaDescriptionCompat> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.m14599a(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i10) {
            return new MediaDescriptionCompat[i10];
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$b */
    public static final class C2808b {

        /* JADX INFO: renamed from: a */
        public String f13081a;

        /* JADX INFO: renamed from: b */
        public CharSequence f13082b;

        /* JADX INFO: renamed from: c */
        public CharSequence f13083c;

        /* JADX INFO: renamed from: d */
        public CharSequence f13084d;

        /* JADX INFO: renamed from: e */
        public Bitmap f13085e;

        /* JADX INFO: renamed from: f */
        public Uri f13086f;

        /* JADX INFO: renamed from: g */
        public Bundle f13087g;

        /* JADX INFO: renamed from: h */
        public Uri f13088h;

        /* JADX INFO: renamed from: a */
        public MediaDescriptionCompat m14604a() {
            return new MediaDescriptionCompat(this.f13081a, this.f13082b, this.f13083c, this.f13084d, this.f13085e, this.f13086f, this.f13087g, this.f13088h);
        }

        /* JADX INFO: renamed from: b */
        public C2808b m14605b(@Nullable CharSequence charSequence) {
            this.f13084d = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public C2808b m14606c(@Nullable Bundle bundle) {
            this.f13087g = bundle;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public C2808b m14607d(@Nullable Bitmap bitmap) {
            this.f13085e = bitmap;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public C2808b m14608e(@Nullable Uri uri) {
            this.f13086f = uri;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public C2808b m14609f(@Nullable String str) {
            this.f13081a = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public C2808b m14610g(@Nullable Uri uri) {
            this.f13088h = uri;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public C2808b m14611h(@Nullable CharSequence charSequence) {
            this.f13083c = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public C2808b m14612i(@Nullable CharSequence charSequence) {
            this.f13082b = charSequence;
            return this;
        }
    }

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f13072e = str;
        this.f13073i = charSequence;
        this.f13074j = charSequence2;
        this.f13075k = charSequence3;
        this.f13076l = bitmap;
        this.f13077m = uri;
        this.f13078n = bundle;
        this.f13079o = uri2;
    }

    /* JADX INFO: renamed from: a */
    public static MediaDescriptionCompat m14599a(Object obj) {
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        C2808b c2808b = new C2808b();
        MediaDescription mediaDescription = (MediaDescription) obj;
        c2808b.m14609f(mediaDescription.getMediaId());
        c2808b.m14612i(mediaDescription.getTitle());
        c2808b.m14611h(mediaDescription.getSubtitle());
        c2808b.m14605b(mediaDescription.getDescription());
        c2808b.m14607d(mediaDescription.getIconBitmap());
        c2808b.m14608e(mediaDescription.getIconUri());
        Bundle extras = mediaDescription.getExtras();
        if (extras != null) {
            extras = MediaSessionCompat.m14660l(extras);
        }
        Uri uri = extras != null ? (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uri == null) {
            bundle = extras;
        } else if (!extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || extras.size() != 2) {
            extras.remove("android.support.v4.media.description.MEDIA_URI");
            extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = extras;
        }
        c2808b.m14606c(bundle);
        if (uri != null) {
            c2808b.m14610g(uri);
        } else {
            c2808b.m14610g(mediaDescription.getMediaUri());
        }
        MediaDescriptionCompat mediaDescriptionCompatM14604a = c2808b.m14604a();
        mediaDescriptionCompatM14604a.f13080p = mediaDescription;
        return mediaDescriptionCompatM14604a;
    }

    /* JADX INFO: renamed from: b */
    public Object m14600b() {
        MediaDescription mediaDescription = this.f13080p;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builder = new MediaDescription.Builder();
        builder.setMediaId(this.f13072e);
        builder.setTitle(this.f13073i);
        builder.setSubtitle(this.f13074j);
        builder.setDescription(this.f13075k);
        builder.setIconBitmap(this.f13076l);
        builder.setIconUri(this.f13077m);
        builder.setExtras(this.f13078n);
        builder.setMediaUri(this.f13079o);
        MediaDescription mediaDescriptionBuild = builder.build();
        this.f13080p = mediaDescriptionBuild;
        return mediaDescriptionBuild;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public String m14601d() {
        return this.f13072e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f13073i) + ", " + ((Object) this.f13074j) + ", " + ((Object) this.f13075k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ((MediaDescription) m14600b()).writeToParcel(parcel, i10);
    }
}
