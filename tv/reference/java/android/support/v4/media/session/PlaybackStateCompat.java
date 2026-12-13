package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new C2110a();

    /* JADX INFO: renamed from: e */
    public final int f7293e;

    /* JADX INFO: renamed from: i */
    public final long f7294i;

    /* JADX INFO: renamed from: j */
    public final long f7295j;

    /* JADX INFO: renamed from: k */
    public final float f7296k;

    /* JADX INFO: renamed from: l */
    public final long f7297l;

    /* JADX INFO: renamed from: m */
    public final int f7298m;

    /* JADX INFO: renamed from: n */
    public final CharSequence f7299n;

    /* JADX INFO: renamed from: o */
    public final long f7300o;

    /* JADX INFO: renamed from: p */
    public List<CustomAction> f7301p;

    /* JADX INFO: renamed from: q */
    public final long f7302q;

    /* JADX INFO: renamed from: r */
    public final Bundle f7303r;

    /* JADX INFO: renamed from: s */
    public PlaybackState f7304s;

    /* JADX INFO: renamed from: android.support.v4.media.session.PlaybackStateCompat$a */
    public class C2110a implements Parcelable.Creator<PlaybackStateCompat> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i9) {
            return new PlaybackStateCompat[i9];
        }
    }

    public PlaybackStateCompat(int i9, long j9, long j10, float f9, long j11, int i10, CharSequence charSequence, long j12, List<CustomAction> list, long j13, Bundle bundle) {
        this.f7293e = i9;
        this.f7294i = j9;
        this.f7295j = j10;
        this.f7296k = f9;
        this.f7297l = j11;
        this.f7298m = i10;
        this.f7299n = charSequence;
        this.f7300o = j12;
        this.f7301p = new ArrayList(list);
        this.f7302q = j13;
        this.f7303r = bundle;
    }

    /* JADX INFO: renamed from: a */
    public static PlaybackStateCompat m9098a(Object obj) {
        ArrayList arrayList = null;
        if (obj == null) {
            return null;
        }
        PlaybackState playbackState = (PlaybackState) obj;
        List<PlaybackState.CustomAction> customActions = playbackState.getCustomActions();
        if (customActions != null) {
            arrayList = new ArrayList(customActions.size());
            Iterator<PlaybackState.CustomAction> it = customActions.iterator();
            while (it.hasNext()) {
                arrayList.add(CustomAction.m9100a(it.next()));
            }
        }
        Bundle extras = playbackState.getExtras();
        MediaSessionCompat.m9079a(extras);
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(playbackState.getState(), playbackState.getPosition(), playbackState.getBufferedPosition(), playbackState.getPlaybackSpeed(), playbackState.getActions(), 0, playbackState.getErrorMessage(), playbackState.getLastPositionUpdateTime(), arrayList, playbackState.getActiveQueueItemId(), extras);
        playbackStateCompat.f7304s = playbackState;
        return playbackStateCompat;
    }

    /* JADX INFO: renamed from: b */
    public static int m9099b(long j9) {
        if (j9 == 4) {
            return 126;
        }
        if (j9 == 2) {
            return 127;
        }
        if (j9 == 32) {
            return 87;
        }
        if (j9 == 16) {
            return 88;
        }
        if (j9 == 1) {
            return 86;
        }
        if (j9 == 64) {
            return 90;
        }
        if (j9 == 8) {
            return 89;
        }
        return j9 == 512 ? 85 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f7293e + ", position=" + this.f7294i + ", buffered position=" + this.f7295j + ", speed=" + this.f7296k + ", updated=" + this.f7300o + ", actions=" + this.f7297l + ", error code=" + this.f7298m + ", error message=" + this.f7299n + ", custom actions=" + this.f7301p + ", active item id=" + this.f7302q + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f7293e);
        parcel.writeLong(this.f7294i);
        parcel.writeFloat(this.f7296k);
        parcel.writeLong(this.f7300o);
        parcel.writeLong(this.f7295j);
        parcel.writeLong(this.f7297l);
        TextUtils.writeToParcel(this.f7299n, parcel, i9);
        parcel.writeTypedList(this.f7301p);
        parcel.writeLong(this.f7302q);
        parcel.writeBundle(this.f7303r);
        parcel.writeInt(this.f7298m);
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new C2109a();

        /* JADX INFO: renamed from: e */
        public final String f7305e;

        /* JADX INFO: renamed from: i */
        public final CharSequence f7306i;

        /* JADX INFO: renamed from: j */
        public final int f7307j;

        /* JADX INFO: renamed from: k */
        public final Bundle f7308k;

        /* JADX INFO: renamed from: l */
        public PlaybackState.CustomAction f7309l;

        /* JADX INFO: renamed from: android.support.v4.media.session.PlaybackStateCompat$CustomAction$a */
        public class C2109a implements Parcelable.Creator<CustomAction> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i9) {
                return new CustomAction[i9];
            }
        }

        public CustomAction(String str, CharSequence charSequence, int i9, Bundle bundle) {
            this.f7305e = str;
            this.f7306i = charSequence;
            this.f7307j = i9;
            this.f7308k = bundle;
        }

        /* JADX INFO: renamed from: a */
        public static CustomAction m9100a(Object obj) {
            if (obj == null) {
                return null;
            }
            PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) obj;
            Bundle extras = customAction.getExtras();
            MediaSessionCompat.m9079a(extras);
            CustomAction customAction2 = new CustomAction(customAction.getAction(), customAction.getName(), customAction.getIcon(), extras);
            customAction2.f7309l = customAction;
            return customAction2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f7306i) + ", mIcon=" + this.f7307j + ", mExtras=" + this.f7308k;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i9) {
            parcel.writeString(this.f7305e);
            TextUtils.writeToParcel(this.f7306i, parcel, i9);
            parcel.writeInt(this.f7307j);
            parcel.writeBundle(this.f7308k);
        }

        public CustomAction(Parcel parcel) {
            this.f7305e = parcel.readString();
            this.f7306i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f7307j = parcel.readInt();
            this.f7308k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f7293e = parcel.readInt();
        this.f7294i = parcel.readLong();
        this.f7296k = parcel.readFloat();
        this.f7300o = parcel.readLong();
        this.f7295j = parcel.readLong();
        this.f7297l = parcel.readLong();
        this.f7299n = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f7301p = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f7302q = parcel.readLong();
        this.f7303r = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f7298m = parcel.readInt();
    }
}
