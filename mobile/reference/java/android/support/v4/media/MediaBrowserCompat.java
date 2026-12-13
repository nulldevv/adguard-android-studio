package android.support.v4.media;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.collection.ArrayMap;
import androidx.core.app.BundleCompat;
import androidx.media.MediaBrowserCompatUtils;
import androidx.media.MediaBrowserProtocol;
import androidx.media.MediaBrowserServiceCompat;
import ch.qos.logback.core.CoreConstants;
import io.sentry.android.core.SentryLogcatAdapter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MediaBrowserCompat {

    /* JADX INFO: renamed from: b */
    public static final boolean f13036b = Log.isLoggable("MediaBrowserCompat", 3);

    /* JADX INFO: renamed from: a */
    public final InterfaceC2798e f13037a;

    public static class CustomActionResultReceiver extends ResultReceiver {

        /* JADX INFO: renamed from: k */
        public final String f13038k;

        /* JADX INFO: renamed from: l */
        public final Bundle f13039l;

        /* JADX INFO: renamed from: m */
        public final AbstractC2796c f13040m;

        @Override // android.support.v4.os.ResultReceiver
        /* JADX INFO: renamed from: a */
        public void mo14566a(int i10, Bundle bundle) {
            if (this.f13040m == null) {
                return;
            }
            MediaSessionCompat.m14658b(bundle);
            if (i10 == -1) {
                this.f13040m.m14575a(this.f13038k, this.f13039l, bundle);
                return;
            }
            if (i10 == 0) {
                this.f13040m.m14577c(this.f13038k, this.f13039l, bundle);
                return;
            }
            if (i10 == 1) {
                this.f13040m.m14576b(this.f13038k, this.f13039l, bundle);
                return;
            }
            SentryLogcatAdapter.m31127f("MediaBrowserCompat", "Unknown result code: " + i10 + " (extras=" + this.f13039l + ", resultData=" + bundle + ")");
        }
    }

    public static class ItemReceiver extends ResultReceiver {

        /* JADX INFO: renamed from: k */
        public final String f13041k;

        /* JADX INFO: renamed from: l */
        public final AbstractC2797d f13042l;

        @Override // android.support.v4.os.ResultReceiver
        /* JADX INFO: renamed from: a */
        public void mo14566a(int i10, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.m14660l(bundle);
            }
            if (i10 != 0 || bundle == null || !bundle.containsKey(MediaBrowserServiceCompat.KEY_MEDIA_ITEM)) {
                this.f13042l.m14578a(this.f13041k);
                return;
            }
            Parcelable parcelable = bundle.getParcelable(MediaBrowserServiceCompat.KEY_MEDIA_ITEM);
            if (parcelable == null || (parcelable instanceof MediaItem)) {
                this.f13042l.m14579b((MediaItem) parcelable);
            } else {
                this.f13042l.m14578a(this.f13041k);
            }
        }
    }

    public static class SearchResultReceiver extends ResultReceiver {

        /* JADX INFO: renamed from: k */
        public final String f13045k;

        /* JADX INFO: renamed from: l */
        public final Bundle f13046l;

        /* JADX INFO: renamed from: m */
        public final AbstractC2803j f13047m;

        @Override // android.support.v4.os.ResultReceiver
        /* JADX INFO: renamed from: a */
        public void mo14566a(int i10, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.m14660l(bundle);
            }
            if (i10 != 0 || bundle == null || !bundle.containsKey(MediaBrowserServiceCompat.KEY_SEARCH_RESULTS)) {
                this.f13047m.m14586a(this.f13045k, this.f13046l);
                return;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray(MediaBrowserServiceCompat.KEY_SEARCH_RESULTS);
            if (parcelableArray == null) {
                this.f13047m.m14586a(this.f13045k, this.f13046l);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcelable parcelable : parcelableArray) {
                arrayList.add((MediaItem) parcelable);
            }
            this.f13047m.m14587b(this.f13045k, this.f13046l, arrayList);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$a */
    public static class HandlerC2794a extends Handler {

        /* JADX INFO: renamed from: a */
        public final WeakReference<InterfaceC2802i> f13048a;

        /* JADX INFO: renamed from: b */
        public WeakReference<Messenger> f13049b;

        public HandlerC2794a(InterfaceC2802i interfaceC2802i) {
            this.f13048a = new WeakReference<>(interfaceC2802i);
        }

        /* JADX INFO: renamed from: a */
        public void m14571a(Messenger messenger) {
            this.f13049b = new WeakReference<>(messenger);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            WeakReference<Messenger> weakReference = this.f13049b;
            if (weakReference == null || weakReference.get() == null || this.f13048a.get() == null) {
                return;
            }
            Bundle data = message.getData();
            MediaSessionCompat.m14658b(data);
            InterfaceC2802i interfaceC2802i = this.f13048a.get();
            Messenger messenger = this.f13049b.get();
            try {
                int i10 = message.what;
                if (i10 == 1) {
                    Bundle bundle = data.getBundle(MediaBrowserProtocol.DATA_ROOT_HINTS);
                    MediaSessionCompat.m14658b(bundle);
                    interfaceC2802i.mo14583b(messenger, data.getString(MediaBrowserProtocol.DATA_MEDIA_ITEM_ID), (MediaSessionCompat.Token) data.getParcelable(MediaBrowserProtocol.DATA_MEDIA_SESSION_TOKEN), bundle);
                } else if (i10 == 2) {
                    interfaceC2802i.mo14585g(messenger);
                } else if (i10 != 3) {
                    SentryLogcatAdapter.m31127f("MediaBrowserCompat", "Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
                } else {
                    Bundle bundle2 = data.getBundle(MediaBrowserProtocol.DATA_OPTIONS);
                    MediaSessionCompat.m14658b(bundle2);
                    Bundle bundle3 = data.getBundle(MediaBrowserProtocol.DATA_NOTIFY_CHILDREN_CHANGED_OPTIONS);
                    MediaSessionCompat.m14658b(bundle3);
                    interfaceC2802i.mo14584c(messenger, data.getString(MediaBrowserProtocol.DATA_MEDIA_ITEM_ID), data.getParcelableArrayList(MediaBrowserProtocol.DATA_MEDIA_ITEM_LIST), bundle2, bundle3);
                }
            } catch (BadParcelableException unused) {
                SentryLogcatAdapter.m31125d("MediaBrowserCompat", "Could not unparcel the data.");
                if (message.what == 1) {
                    interfaceC2802i.mo14585g(messenger);
                }
            }
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$e */
    public interface InterfaceC2798e {
        @NonNull
        /* JADX INFO: renamed from: a */
        MediaSessionCompat.Token mo14580a();

        /* JADX INFO: renamed from: e */
        void mo14581e();

        /* JADX INFO: renamed from: f */
        void mo14582f();
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$g */
    @RequiresApi(23)
    public static class C2800g extends C2799f {
        public C2800g(Context context, ComponentName componentName, C2795b c2795b, Bundle bundle) {
            super(context, componentName, c2795b, bundle);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$h */
    @RequiresApi(26)
    public static class C2801h extends C2800g {
        public C2801h(Context context, ComponentName componentName, C2795b c2795b, Bundle bundle) {
            super(context, componentName, c2795b, bundle);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$i */
    public interface InterfaceC2802i {
        /* JADX INFO: renamed from: b */
        void mo14583b(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle);

        /* JADX INFO: renamed from: c */
        void mo14584c(Messenger messenger, String str, List<MediaItem> list, Bundle bundle, Bundle bundle2);

        /* JADX INFO: renamed from: g */
        void mo14585g(Messenger messenger);
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$k */
    public static class C2804k {

        /* JADX INFO: renamed from: a */
        public Messenger f13063a;

        /* JADX INFO: renamed from: b */
        public Bundle f13064b;

        public C2804k(IBinder iBinder, Bundle bundle) {
            this.f13063a = new Messenger(iBinder);
            this.f13064b = bundle;
        }

        /* JADX INFO: renamed from: a */
        public void m14588a(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString(MediaBrowserProtocol.DATA_PACKAGE_NAME, context.getPackageName());
            bundle.putInt(MediaBrowserProtocol.DATA_CALLING_PID, Process.myPid());
            bundle.putBundle(MediaBrowserProtocol.DATA_ROOT_HINTS, this.f13064b);
            m14589b(6, bundle, messenger);
        }

        /* JADX INFO: renamed from: b */
        public final void m14589b(int i10, Bundle bundle, Messenger messenger) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.arg1 = 1;
            messageObtain.setData(bundle);
            messageObtain.replyTo = messenger;
            this.f13063a.send(messageObtain);
        }

        /* JADX INFO: renamed from: c */
        public void m14590c(Messenger messenger) throws RemoteException {
            m14589b(7, null, messenger);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$l */
    public static class C2805l {

        /* JADX INFO: renamed from: a */
        public final List<AbstractC2806m> f13065a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final List<Bundle> f13066b = new ArrayList();

        /* JADX INFO: renamed from: a */
        public AbstractC2806m m14591a(Bundle bundle) {
            for (int i10 = 0; i10 < this.f13066b.size(); i10++) {
                if (MediaBrowserCompatUtils.areSameOptions(this.f13066b.get(i10), bundle)) {
                    return this.f13065a.get(i10);
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public List<AbstractC2806m> m14592b() {
            return this.f13065a;
        }

        /* JADX INFO: renamed from: c */
        public List<Bundle> m14593c() {
            return this.f13066b;
        }
    }

    public MediaBrowserCompat(Context context, ComponentName componentName, C2795b c2795b, Bundle bundle) {
        this.f13037a = new C2801h(context, componentName, c2795b, bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m14563a() {
        Log.d("MediaBrowserCompat", "Connecting to a MediaBrowserService.");
        this.f13037a.mo14582f();
    }

    /* JADX INFO: renamed from: b */
    public void m14564b() {
        this.f13037a.mo14581e();
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public MediaSessionCompat.Token m14565c() {
        return this.f13037a.mo14580a();
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new C2793a();

        /* JADX INFO: renamed from: e */
        public final int f13043e;

        /* JADX INFO: renamed from: i */
        public final MediaDescriptionCompat f13044i;

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$MediaItem$a */
        public class C2793a implements Parcelable.Creator<MediaItem> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public MediaItem createFromParcel(Parcel parcel) {
                return new MediaItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public MediaItem[] newArray(int i10) {
                return new MediaItem[i10];
            }
        }

        public MediaItem(@NonNull MediaDescriptionCompat mediaDescriptionCompat, int i10) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("description cannot be null");
            }
            if (TextUtils.isEmpty(mediaDescriptionCompat.m14601d())) {
                throw new IllegalArgumentException("description must have a non-empty media id");
            }
            this.f13043e = i10;
            this.f13044i = mediaDescriptionCompat;
        }

        /* JADX INFO: renamed from: a */
        public static MediaItem m14567a(Object obj) {
            if (obj == null) {
                return null;
            }
            MediaBrowser.MediaItem mediaItem = (MediaBrowser.MediaItem) obj;
            return new MediaItem(MediaDescriptionCompat.m14599a(mediaItem.getDescription()), mediaItem.getFlags());
        }

        /* JADX INFO: renamed from: b */
        public static List<MediaItem> m14568b(List<?> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m14567a(it.next()));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @NonNull
        public String toString() {
            return "MediaItem{mFlags=" + this.f13043e + ", mDescription=" + this.f13044i + CoreConstants.CURLY_RIGHT;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f13043e);
            this.f13044i.writeToParcel(parcel, i10);
        }

        public MediaItem(Parcel parcel) {
            this.f13043e = parcel.readInt();
            this.f13044i = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$b */
    public static class C2795b {
        final MediaBrowser.ConnectionCallback mConnectionCallbackFwk = new a();
        b mConnectionCallbackInternal;

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$b$a */
        @RequiresApi(21)
        public class a extends MediaBrowser.ConnectionCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnected() {
                b bVar = C2795b.this.mConnectionCallbackInternal;
                if (bVar != null) {
                    bVar.mo14573h();
                }
                C2795b.this.onConnected();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionFailed() {
                b bVar = C2795b.this.mConnectionCallbackInternal;
                if (bVar != null) {
                    bVar.mo14574i();
                }
                C2795b.this.onConnectionFailed();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionSuspended() {
                b bVar = C2795b.this.mConnectionCallbackInternal;
                if (bVar != null) {
                    bVar.mo14572d();
                }
                C2795b.this.onConnectionSuspended();
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$b$b */
        public interface b {
            /* JADX INFO: renamed from: d */
            void mo14572d();

            /* JADX INFO: renamed from: h */
            void mo14573h();

            /* JADX INFO: renamed from: i */
            void mo14574i();
        }

        public void setInternalConnectionCallback(b bVar) {
            this.mConnectionCallbackInternal = bVar;
        }

        public void onConnected() {
        }

        public void onConnectionFailed() {
        }

        public void onConnectionSuspended() {
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$f */
    @RequiresApi(21)
    public static class C2799f implements InterfaceC2798e, InterfaceC2802i, C2795b.b {

        /* JADX INFO: renamed from: a */
        public final Context f13053a;

        /* JADX INFO: renamed from: b */
        public final MediaBrowser f13054b;

        /* JADX INFO: renamed from: c */
        public final Bundle f13055c;

        /* JADX INFO: renamed from: d */
        public final HandlerC2794a f13056d = new HandlerC2794a(this);

        /* JADX INFO: renamed from: e */
        public final ArrayMap<String, C2805l> f13057e = new ArrayMap<>();

        /* JADX INFO: renamed from: f */
        public int f13058f;

        /* JADX INFO: renamed from: g */
        public C2804k f13059g;

        /* JADX INFO: renamed from: h */
        public Messenger f13060h;

        /* JADX INFO: renamed from: i */
        public MediaSessionCompat.Token f13061i;

        /* JADX INFO: renamed from: j */
        public Bundle f13062j;

        public C2799f(Context context, ComponentName componentName, C2795b c2795b, Bundle bundle) {
            this.f13053a = context;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            this.f13055c = bundle2;
            bundle2.putInt(MediaBrowserProtocol.EXTRA_CLIENT_VERSION, 1);
            bundle2.putInt(MediaBrowserProtocol.EXTRA_CALLING_PID, Process.myPid());
            c2795b.setInternalConnectionCallback(this);
            this.f13054b = new MediaBrowser(context, componentName, c2795b.mConnectionCallbackFwk, bundle2);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC2798e
        @NonNull
        /* JADX INFO: renamed from: a */
        public MediaSessionCompat.Token mo14580a() {
            if (this.f13061i == null) {
                this.f13061i = MediaSessionCompat.Token.m14677a(this.f13054b.getSessionToken());
            }
            return this.f13061i;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC2802i
        /* JADX INFO: renamed from: c */
        public void mo14584c(Messenger messenger, String str, List<MediaItem> list, Bundle bundle, Bundle bundle2) {
            if (this.f13060h != messenger) {
                return;
            }
            C2805l c2805l = this.f13057e.get(str);
            if (c2805l == null) {
                if (MediaBrowserCompat.f13036b) {
                    Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + str);
                    return;
                }
                return;
            }
            AbstractC2806m abstractC2806mM14591a = c2805l.m14591a(bundle);
            if (abstractC2806mM14591a != null) {
                if (bundle == null) {
                    if (list == null) {
                        abstractC2806mM14591a.m14596c(str);
                        return;
                    }
                    this.f13062j = bundle2;
                    abstractC2806mM14591a.m14594a(str, list);
                    this.f13062j = null;
                    return;
                }
                if (list == null) {
                    abstractC2806mM14591a.m14597d(str, bundle);
                    return;
                }
                this.f13062j = bundle2;
                abstractC2806mM14591a.m14595b(str, list, bundle);
                this.f13062j = null;
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C2795b.b
        /* JADX INFO: renamed from: d */
        public void mo14572d() {
            this.f13059g = null;
            this.f13060h = null;
            this.f13061i = null;
            this.f13056d.m14571a(null);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC2798e
        /* JADX INFO: renamed from: e */
        public void mo14581e() {
            Messenger messenger;
            C2804k c2804k = this.f13059g;
            if (c2804k != null && (messenger = this.f13060h) != null) {
                try {
                    c2804k.m14590c(messenger);
                } catch (RemoteException unused) {
                    Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
                }
            }
            this.f13054b.disconnect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC2798e
        /* JADX INFO: renamed from: f */
        public void mo14582f() {
            this.f13054b.connect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C2795b.b
        /* JADX INFO: renamed from: h */
        public void mo14573h() {
            try {
                Bundle extras = this.f13054b.getExtras();
                if (extras == null) {
                    return;
                }
                this.f13058f = extras.getInt(MediaBrowserProtocol.EXTRA_SERVICE_VERSION, 0);
                IBinder binder = BundleCompat.getBinder(extras, MediaBrowserProtocol.EXTRA_MESSENGER_BINDER);
                if (binder != null) {
                    this.f13059g = new C2804k(binder, this.f13055c);
                    Messenger messenger = new Messenger(this.f13056d);
                    this.f13060h = messenger;
                    this.f13056d.m14571a(messenger);
                    try {
                        this.f13059g.m14588a(this.f13053a, this.f13060h);
                    } catch (RemoteException unused) {
                        Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
                    }
                }
                IMediaSession iMediaSessionM14798n0 = IMediaSession.a.m14798n0(BundleCompat.getBinder(extras, MediaBrowserProtocol.EXTRA_SESSION_BINDER));
                if (iMediaSessionM14798n0 != null) {
                    this.f13061i = MediaSessionCompat.Token.m14678b(this.f13054b.getSessionToken(), iMediaSessionM14798n0);
                }
            } catch (IllegalStateException e10) {
                SentryLogcatAdapter.m31126e("MediaBrowserCompat", "Unexpected IllegalStateException", e10);
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C2795b.b
        /* JADX INFO: renamed from: i */
        public void mo14574i() {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC2802i
        /* JADX INFO: renamed from: g */
        public void mo14585g(Messenger messenger) {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC2802i
        /* JADX INFO: renamed from: b */
        public void mo14583b(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle) {
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$d */
    public static abstract class AbstractC2797d {

        /* JADX INFO: renamed from: a */
        public final MediaBrowser.ItemCallback f13051a = new a();

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$d$a */
        @RequiresApi(23)
        public class a extends MediaBrowser.ItemCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.ItemCallback
            public void onError(@NonNull String str) {
                AbstractC2797d.this.m14578a(str);
            }

            @Override // android.media.browse.MediaBrowser.ItemCallback
            public void onItemLoaded(MediaBrowser.MediaItem mediaItem) {
                AbstractC2797d.this.m14579b(MediaItem.m14567a(mediaItem));
            }
        }

        /* JADX INFO: renamed from: a */
        public void m14578a(@NonNull String str) {
        }

        /* JADX INFO: renamed from: b */
        public void m14579b(MediaItem mediaItem) {
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$m */
    public static abstract class AbstractC2806m {

        /* JADX INFO: renamed from: c */
        public WeakReference<C2805l> f13069c;

        /* JADX INFO: renamed from: b */
        public final IBinder f13068b = new Binder();

        /* JADX INFO: renamed from: a */
        public final MediaBrowser.SubscriptionCallback f13067a = new b();

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$m$a */
        @RequiresApi(21)
        public class a extends MediaBrowser.SubscriptionCallback {
            public a() {
            }

            /* JADX INFO: renamed from: a */
            public List<MediaItem> m14598a(List<MediaItem> list, Bundle bundle) {
                if (list == null) {
                    return null;
                }
                int i10 = bundle.getInt("android.media.browse.extra.PAGE", -1);
                int i11 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                if (i10 == -1 && i11 == -1) {
                    return list;
                }
                int i12 = i11 * i10;
                int size = i12 + i11;
                if (i10 < 0 || i11 < 1 || i12 >= list.size()) {
                    return Collections.emptyList();
                }
                if (size > list.size()) {
                    size = list.size();
                }
                return list.subList(i12, size);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onChildrenLoaded(@NonNull String str, List<MediaBrowser.MediaItem> list) {
                WeakReference<C2805l> weakReference = AbstractC2806m.this.f13069c;
                C2805l c2805l = weakReference == null ? null : weakReference.get();
                if (c2805l == null) {
                    AbstractC2806m.this.m14594a(str, MediaItem.m14568b(list));
                    return;
                }
                List<MediaItem> listM14568b = MediaItem.m14568b(list);
                List<AbstractC2806m> listM14592b = c2805l.m14592b();
                List<Bundle> listM14593c = c2805l.m14593c();
                for (int i10 = 0; i10 < listM14592b.size(); i10++) {
                    Bundle bundle = listM14593c.get(i10);
                    if (bundle == null) {
                        AbstractC2806m.this.m14594a(str, listM14568b);
                    } else {
                        AbstractC2806m.this.m14595b(str, m14598a(listM14568b, bundle), bundle);
                    }
                }
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onError(@NonNull String str) {
                AbstractC2806m.this.m14596c(str);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$m$b */
        @RequiresApi(26)
        public class b extends a {
            public b() {
                super();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onChildrenLoaded(@NonNull String str, @NonNull List<MediaBrowser.MediaItem> list, @NonNull Bundle bundle) {
                MediaSessionCompat.m14658b(bundle);
                AbstractC2806m.this.m14595b(str, MediaItem.m14568b(list), bundle);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onError(@NonNull String str, @NonNull Bundle bundle) {
                MediaSessionCompat.m14658b(bundle);
                AbstractC2806m.this.m14597d(str, bundle);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m14596c(@NonNull String str) {
        }

        /* JADX INFO: renamed from: a */
        public void m14594a(@NonNull String str, @NonNull List<MediaItem> list) {
        }

        /* JADX INFO: renamed from: d */
        public void m14597d(@NonNull String str, @NonNull Bundle bundle) {
        }

        /* JADX INFO: renamed from: b */
        public void m14595b(@NonNull String str, @NonNull List<MediaItem> list, @NonNull Bundle bundle) {
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$j */
    public static abstract class AbstractC2803j {
        /* JADX INFO: renamed from: a */
        public void m14586a(@NonNull String str, Bundle bundle) {
        }

        /* JADX INFO: renamed from: b */
        public void m14587b(@NonNull String str, Bundle bundle, @NonNull List<MediaItem> list) {
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$c */
    public static abstract class AbstractC2796c {
        /* JADX INFO: renamed from: a */
        public void m14575a(String str, Bundle bundle, Bundle bundle2) {
        }

        /* JADX INFO: renamed from: b */
        public void m14576b(String str, Bundle bundle, Bundle bundle2) {
        }

        /* JADX INFO: renamed from: c */
        public void m14577c(String str, Bundle bundle, Bundle bundle2) {
        }
    }
}
