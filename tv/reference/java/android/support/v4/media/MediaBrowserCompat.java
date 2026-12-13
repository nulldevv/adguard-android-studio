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
    public static final boolean f7200b = Log.isLoggable("MediaBrowserCompat", 3);

    /* JADX INFO: renamed from: a */
    public final InterfaceC2088e f7201a;

    public static class CustomActionResultReceiver extends ResultReceiver {

        /* JADX INFO: renamed from: k */
        public final String f7202k;

        /* JADX INFO: renamed from: l */
        public final Bundle f7203l;

        /* JADX INFO: renamed from: m */
        public final AbstractC2086c f7204m;

        @Override // android.support.v4.os.ResultReceiver
        /* JADX INFO: renamed from: a */
        public void mo9000a(int i9, Bundle bundle) {
            if (this.f7204m == null) {
                return;
            }
            MediaSessionCompat.m9079a(bundle);
            if (i9 == -1) {
                this.f7204m.m9009a(this.f7202k, this.f7203l, bundle);
                return;
            }
            if (i9 == 0) {
                this.f7204m.m9011c(this.f7202k, this.f7203l, bundle);
                return;
            }
            if (i9 == 1) {
                this.f7204m.m9010b(this.f7202k, this.f7203l, bundle);
                return;
            }
            SentryLogcatAdapter.m16948f("MediaBrowserCompat", "Unknown result code: " + i9 + " (extras=" + this.f7203l + ", resultData=" + bundle + ")");
        }
    }

    public static class ItemReceiver extends ResultReceiver {

        /* JADX INFO: renamed from: k */
        public final String f7205k;

        /* JADX INFO: renamed from: l */
        public final AbstractC2087d f7206l;

        @Override // android.support.v4.os.ResultReceiver
        /* JADX INFO: renamed from: a */
        public void mo9000a(int i9, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.m9080c(bundle);
            }
            if (i9 != 0 || bundle == null || !bundle.containsKey(MediaBrowserServiceCompat.KEY_MEDIA_ITEM)) {
                this.f7206l.m9012a(this.f7205k);
                return;
            }
            Parcelable parcelable = bundle.getParcelable(MediaBrowserServiceCompat.KEY_MEDIA_ITEM);
            if (parcelable == null || (parcelable instanceof MediaItem)) {
                this.f7206l.m9013b((MediaItem) parcelable);
            } else {
                this.f7206l.m9012a(this.f7205k);
            }
        }
    }

    public static class SearchResultReceiver extends ResultReceiver {

        /* JADX INFO: renamed from: k */
        public final String f7209k;

        /* JADX INFO: renamed from: l */
        public final Bundle f7210l;

        /* JADX INFO: renamed from: m */
        public final AbstractC2093j f7211m;

        @Override // android.support.v4.os.ResultReceiver
        /* JADX INFO: renamed from: a */
        public void mo9000a(int i9, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.m9080c(bundle);
            }
            if (i9 != 0 || bundle == null || !bundle.containsKey(MediaBrowserServiceCompat.KEY_SEARCH_RESULTS)) {
                this.f7211m.m9020a(this.f7209k, this.f7210l);
                return;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray(MediaBrowserServiceCompat.KEY_SEARCH_RESULTS);
            if (parcelableArray == null) {
                this.f7211m.m9020a(this.f7209k, this.f7210l);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcelable parcelable : parcelableArray) {
                arrayList.add((MediaItem) parcelable);
            }
            this.f7211m.m9021b(this.f7209k, this.f7210l, arrayList);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$a */
    public static class HandlerC2084a extends Handler {

        /* JADX INFO: renamed from: a */
        public final WeakReference<InterfaceC2092i> f7212a;

        /* JADX INFO: renamed from: b */
        public WeakReference<Messenger> f7213b;

        public HandlerC2084a(InterfaceC2092i interfaceC2092i) {
            this.f7212a = new WeakReference<>(interfaceC2092i);
        }

        /* JADX INFO: renamed from: a */
        public void m9005a(Messenger messenger) {
            this.f7213b = new WeakReference<>(messenger);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            WeakReference<Messenger> weakReference = this.f7213b;
            if (weakReference == null || weakReference.get() == null || this.f7212a.get() == null) {
                return;
            }
            Bundle data = message.getData();
            MediaSessionCompat.m9079a(data);
            InterfaceC2092i interfaceC2092i = this.f7212a.get();
            Messenger messenger = this.f7213b.get();
            try {
                int i9 = message.what;
                if (i9 == 1) {
                    Bundle bundle = data.getBundle(MediaBrowserProtocol.DATA_ROOT_HINTS);
                    MediaSessionCompat.m9079a(bundle);
                    interfaceC2092i.mo9017b(messenger, data.getString(MediaBrowserProtocol.DATA_MEDIA_ITEM_ID), (MediaSessionCompat.Token) data.getParcelable(MediaBrowserProtocol.DATA_MEDIA_SESSION_TOKEN), bundle);
                } else if (i9 == 2) {
                    interfaceC2092i.mo9019g(messenger);
                } else if (i9 != 3) {
                    SentryLogcatAdapter.m16948f("MediaBrowserCompat", "Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
                } else {
                    Bundle bundle2 = data.getBundle(MediaBrowserProtocol.DATA_OPTIONS);
                    MediaSessionCompat.m9079a(bundle2);
                    Bundle bundle3 = data.getBundle(MediaBrowserProtocol.DATA_NOTIFY_CHILDREN_CHANGED_OPTIONS);
                    MediaSessionCompat.m9079a(bundle3);
                    interfaceC2092i.mo9018c(messenger, data.getString(MediaBrowserProtocol.DATA_MEDIA_ITEM_ID), data.getParcelableArrayList(MediaBrowserProtocol.DATA_MEDIA_ITEM_LIST), bundle2, bundle3);
                }
            } catch (BadParcelableException unused) {
                SentryLogcatAdapter.m16946d("MediaBrowserCompat", "Could not unparcel the data.");
                if (message.what == 1) {
                    interfaceC2092i.mo9019g(messenger);
                }
            }
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$e */
    public interface InterfaceC2088e {
        @NonNull
        /* JADX INFO: renamed from: a */
        MediaSessionCompat.Token mo9014a();

        /* JADX INFO: renamed from: e */
        void mo9015e();

        /* JADX INFO: renamed from: f */
        void mo9016f();
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$g */
    @RequiresApi(23)
    public static class C2090g extends C2089f {
        public C2090g(Context context, ComponentName componentName, C2085b c2085b, Bundle bundle) {
            super(context, componentName, c2085b, bundle);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$h */
    @RequiresApi(26)
    public static class C2091h extends C2090g {
        public C2091h(Context context, ComponentName componentName, C2085b c2085b, Bundle bundle) {
            super(context, componentName, c2085b, bundle);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$i */
    public interface InterfaceC2092i {
        /* JADX INFO: renamed from: b */
        void mo9017b(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle);

        /* JADX INFO: renamed from: c */
        void mo9018c(Messenger messenger, String str, List<MediaItem> list, Bundle bundle, Bundle bundle2);

        /* JADX INFO: renamed from: g */
        void mo9019g(Messenger messenger);
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$k */
    public static class C2094k {

        /* JADX INFO: renamed from: a */
        public Messenger f7227a;

        /* JADX INFO: renamed from: b */
        public Bundle f7228b;

        public C2094k(IBinder iBinder, Bundle bundle) {
            this.f7227a = new Messenger(iBinder);
            this.f7228b = bundle;
        }

        /* JADX INFO: renamed from: a */
        public void m9022a(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString(MediaBrowserProtocol.DATA_PACKAGE_NAME, context.getPackageName());
            bundle.putInt(MediaBrowserProtocol.DATA_CALLING_PID, Process.myPid());
            bundle.putBundle(MediaBrowserProtocol.DATA_ROOT_HINTS, this.f7228b);
            m9023b(6, bundle, messenger);
        }

        /* JADX INFO: renamed from: b */
        public final void m9023b(int i9, Bundle bundle, Messenger messenger) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i9;
            messageObtain.arg1 = 1;
            messageObtain.setData(bundle);
            messageObtain.replyTo = messenger;
            this.f7227a.send(messageObtain);
        }

        /* JADX INFO: renamed from: c */
        public void m9024c(Messenger messenger) throws RemoteException {
            m9023b(7, null, messenger);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$l */
    public static class C2095l {

        /* JADX INFO: renamed from: a */
        public final List<AbstractC2096m> f7229a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final List<Bundle> f7230b = new ArrayList();

        /* JADX INFO: renamed from: a */
        public AbstractC2096m m9025a(Bundle bundle) {
            for (int i9 = 0; i9 < this.f7230b.size(); i9++) {
                if (MediaBrowserCompatUtils.areSameOptions(this.f7230b.get(i9), bundle)) {
                    return this.f7229a.get(i9);
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public List<AbstractC2096m> m9026b() {
            return this.f7229a;
        }

        /* JADX INFO: renamed from: c */
        public List<Bundle> m9027c() {
            return this.f7230b;
        }
    }

    public MediaBrowserCompat(Context context, ComponentName componentName, C2085b c2085b, Bundle bundle) {
        this.f7201a = new C2091h(context, componentName, c2085b, bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m8997a() {
        Log.d("MediaBrowserCompat", "Connecting to a MediaBrowserService.");
        this.f7201a.mo9016f();
    }

    /* JADX INFO: renamed from: b */
    public void m8998b() {
        this.f7201a.mo9015e();
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public MediaSessionCompat.Token m8999c() {
        return this.f7201a.mo9014a();
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new C2083a();

        /* JADX INFO: renamed from: e */
        public final int f7207e;

        /* JADX INFO: renamed from: i */
        public final MediaDescriptionCompat f7208i;

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$MediaItem$a */
        public class C2083a implements Parcelable.Creator<MediaItem> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public MediaItem createFromParcel(Parcel parcel) {
                return new MediaItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public MediaItem[] newArray(int i9) {
                return new MediaItem[i9];
            }
        }

        public MediaItem(@NonNull MediaDescriptionCompat mediaDescriptionCompat, int i9) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("description cannot be null");
            }
            if (TextUtils.isEmpty(mediaDescriptionCompat.m9035c())) {
                throw new IllegalArgumentException("description must have a non-empty media id");
            }
            this.f7207e = i9;
            this.f7208i = mediaDescriptionCompat;
        }

        /* JADX INFO: renamed from: a */
        public static MediaItem m9001a(Object obj) {
            if (obj == null) {
                return null;
            }
            MediaBrowser.MediaItem mediaItem = (MediaBrowser.MediaItem) obj;
            return new MediaItem(MediaDescriptionCompat.m9033a(mediaItem.getDescription()), mediaItem.getFlags());
        }

        /* JADX INFO: renamed from: b */
        public static List<MediaItem> m9002b(List<?> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m9001a(it.next()));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @NonNull
        public String toString() {
            return "MediaItem{mFlags=" + this.f7207e + ", mDescription=" + this.f7208i + CoreConstants.CURLY_RIGHT;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i9) {
            parcel.writeInt(this.f7207e);
            this.f7208i.writeToParcel(parcel, i9);
        }

        public MediaItem(Parcel parcel) {
            this.f7207e = parcel.readInt();
            this.f7208i = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$b */
    public static class C2085b {
        final MediaBrowser.ConnectionCallback mConnectionCallbackFwk = new a();
        b mConnectionCallbackInternal;

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$b$a */
        @RequiresApi(21)
        public class a extends MediaBrowser.ConnectionCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnected() {
                b bVar = C2085b.this.mConnectionCallbackInternal;
                if (bVar != null) {
                    bVar.mo9007h();
                }
                C2085b.this.onConnected();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionFailed() {
                b bVar = C2085b.this.mConnectionCallbackInternal;
                if (bVar != null) {
                    bVar.mo9008i();
                }
                C2085b.this.onConnectionFailed();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionSuspended() {
                b bVar = C2085b.this.mConnectionCallbackInternal;
                if (bVar != null) {
                    bVar.mo9006d();
                }
                C2085b.this.onConnectionSuspended();
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$b$b */
        public interface b {
            /* JADX INFO: renamed from: d */
            void mo9006d();

            /* JADX INFO: renamed from: h */
            void mo9007h();

            /* JADX INFO: renamed from: i */
            void mo9008i();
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
    public static class C2089f implements InterfaceC2088e, InterfaceC2092i, C2085b.b {

        /* JADX INFO: renamed from: a */
        public final Context f7217a;

        /* JADX INFO: renamed from: b */
        public final MediaBrowser f7218b;

        /* JADX INFO: renamed from: c */
        public final Bundle f7219c;

        /* JADX INFO: renamed from: d */
        public final HandlerC2084a f7220d = new HandlerC2084a(this);

        /* JADX INFO: renamed from: e */
        public final ArrayMap<String, C2095l> f7221e = new ArrayMap<>();

        /* JADX INFO: renamed from: f */
        public int f7222f;

        /* JADX INFO: renamed from: g */
        public C2094k f7223g;

        /* JADX INFO: renamed from: h */
        public Messenger f7224h;

        /* JADX INFO: renamed from: i */
        public MediaSessionCompat.Token f7225i;

        /* JADX INFO: renamed from: j */
        public Bundle f7226j;

        public C2089f(Context context, ComponentName componentName, C2085b c2085b, Bundle bundle) {
            this.f7217a = context;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            this.f7219c = bundle2;
            bundle2.putInt(MediaBrowserProtocol.EXTRA_CLIENT_VERSION, 1);
            bundle2.putInt(MediaBrowserProtocol.EXTRA_CALLING_PID, Process.myPid());
            c2085b.setInternalConnectionCallback(this);
            this.f7218b = new MediaBrowser(context, componentName, c2085b.mConnectionCallbackFwk, bundle2);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC2088e
        @NonNull
        /* JADX INFO: renamed from: a */
        public MediaSessionCompat.Token mo9014a() {
            if (this.f7225i == null) {
                this.f7225i = MediaSessionCompat.Token.m9088a(this.f7218b.getSessionToken());
            }
            return this.f7225i;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC2092i
        /* JADX INFO: renamed from: c */
        public void mo9018c(Messenger messenger, String str, List<MediaItem> list, Bundle bundle, Bundle bundle2) {
            if (this.f7224h != messenger) {
                return;
            }
            C2095l c2095l = this.f7221e.get(str);
            if (c2095l == null) {
                if (MediaBrowserCompat.f7200b) {
                    Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + str);
                    return;
                }
                return;
            }
            AbstractC2096m abstractC2096mM9025a = c2095l.m9025a(bundle);
            if (abstractC2096mM9025a != null) {
                if (bundle == null) {
                    if (list == null) {
                        abstractC2096mM9025a.m9030c(str);
                        return;
                    }
                    this.f7226j = bundle2;
                    abstractC2096mM9025a.m9028a(str, list);
                    this.f7226j = null;
                    return;
                }
                if (list == null) {
                    abstractC2096mM9025a.m9031d(str, bundle);
                    return;
                }
                this.f7226j = bundle2;
                abstractC2096mM9025a.m9029b(str, list, bundle);
                this.f7226j = null;
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C2085b.b
        /* JADX INFO: renamed from: d */
        public void mo9006d() {
            this.f7223g = null;
            this.f7224h = null;
            this.f7225i = null;
            this.f7220d.m9005a(null);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC2088e
        /* JADX INFO: renamed from: e */
        public void mo9015e() {
            Messenger messenger;
            C2094k c2094k = this.f7223g;
            if (c2094k != null && (messenger = this.f7224h) != null) {
                try {
                    c2094k.m9024c(messenger);
                } catch (RemoteException unused) {
                    Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
                }
            }
            this.f7218b.disconnect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC2088e
        /* JADX INFO: renamed from: f */
        public void mo9016f() {
            this.f7218b.connect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C2085b.b
        /* JADX INFO: renamed from: h */
        public void mo9007h() {
            try {
                Bundle extras = this.f7218b.getExtras();
                if (extras == null) {
                    return;
                }
                this.f7222f = extras.getInt(MediaBrowserProtocol.EXTRA_SERVICE_VERSION, 0);
                IBinder binder = BundleCompat.getBinder(extras, MediaBrowserProtocol.EXTRA_MESSENGER_BINDER);
                if (binder != null) {
                    this.f7223g = new C2094k(binder, this.f7219c);
                    Messenger messenger = new Messenger(this.f7220d);
                    this.f7224h = messenger;
                    this.f7220d.m9005a(messenger);
                    try {
                        this.f7223g.m9022a(this.f7217a, this.f7224h);
                    } catch (RemoteException unused) {
                        Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
                    }
                }
                IMediaSession iMediaSessionM9149n0 = IMediaSession.a.m9149n0(BundleCompat.getBinder(extras, MediaBrowserProtocol.EXTRA_SESSION_BINDER));
                if (iMediaSessionM9149n0 != null) {
                    this.f7225i = MediaSessionCompat.Token.m9089b(this.f7218b.getSessionToken(), iMediaSessionM9149n0);
                }
            } catch (IllegalStateException e9) {
                SentryLogcatAdapter.m16947e("MediaBrowserCompat", "Unexpected IllegalStateException", e9);
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C2085b.b
        /* JADX INFO: renamed from: i */
        public void mo9008i() {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC2092i
        /* JADX INFO: renamed from: g */
        public void mo9019g(Messenger messenger) {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC2092i
        /* JADX INFO: renamed from: b */
        public void mo9017b(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle) {
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$d */
    public static abstract class AbstractC2087d {

        /* JADX INFO: renamed from: a */
        public final MediaBrowser.ItemCallback f7215a = new a();

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$d$a */
        @RequiresApi(23)
        public class a extends MediaBrowser.ItemCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.ItemCallback
            public void onError(@NonNull String str) {
                AbstractC2087d.this.m9012a(str);
            }

            @Override // android.media.browse.MediaBrowser.ItemCallback
            public void onItemLoaded(MediaBrowser.MediaItem mediaItem) {
                AbstractC2087d.this.m9013b(MediaItem.m9001a(mediaItem));
            }
        }

        /* JADX INFO: renamed from: a */
        public void m9012a(@NonNull String str) {
        }

        /* JADX INFO: renamed from: b */
        public void m9013b(MediaItem mediaItem) {
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$m */
    public static abstract class AbstractC2096m {

        /* JADX INFO: renamed from: c */
        public WeakReference<C2095l> f7233c;

        /* JADX INFO: renamed from: b */
        public final IBinder f7232b = new Binder();

        /* JADX INFO: renamed from: a */
        public final MediaBrowser.SubscriptionCallback f7231a = new b();

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$m$a */
        @RequiresApi(21)
        public class a extends MediaBrowser.SubscriptionCallback {
            public a() {
            }

            /* JADX INFO: renamed from: a */
            public List<MediaItem> m9032a(List<MediaItem> list, Bundle bundle) {
                if (list == null) {
                    return null;
                }
                int i9 = bundle.getInt("android.media.browse.extra.PAGE", -1);
                int i10 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                if (i9 == -1 && i10 == -1) {
                    return list;
                }
                int i11 = i10 * i9;
                int size = i11 + i10;
                if (i9 < 0 || i10 < 1 || i11 >= list.size()) {
                    return Collections.emptyList();
                }
                if (size > list.size()) {
                    size = list.size();
                }
                return list.subList(i11, size);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onChildrenLoaded(@NonNull String str, List<MediaBrowser.MediaItem> list) {
                WeakReference<C2095l> weakReference = AbstractC2096m.this.f7233c;
                C2095l c2095l = weakReference == null ? null : weakReference.get();
                if (c2095l == null) {
                    AbstractC2096m.this.m9028a(str, MediaItem.m9002b(list));
                    return;
                }
                List<MediaItem> listM9002b = MediaItem.m9002b(list);
                List<AbstractC2096m> listM9026b = c2095l.m9026b();
                List<Bundle> listM9027c = c2095l.m9027c();
                for (int i9 = 0; i9 < listM9026b.size(); i9++) {
                    Bundle bundle = listM9027c.get(i9);
                    if (bundle == null) {
                        AbstractC2096m.this.m9028a(str, listM9002b);
                    } else {
                        AbstractC2096m.this.m9029b(str, m9032a(listM9002b, bundle), bundle);
                    }
                }
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onError(@NonNull String str) {
                AbstractC2096m.this.m9030c(str);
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
                MediaSessionCompat.m9079a(bundle);
                AbstractC2096m.this.m9029b(str, MediaItem.m9002b(list), bundle);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onError(@NonNull String str, @NonNull Bundle bundle) {
                MediaSessionCompat.m9079a(bundle);
                AbstractC2096m.this.m9031d(str, bundle);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m9030c(@NonNull String str) {
        }

        /* JADX INFO: renamed from: a */
        public void m9028a(@NonNull String str, @NonNull List<MediaItem> list) {
        }

        /* JADX INFO: renamed from: d */
        public void m9031d(@NonNull String str, @NonNull Bundle bundle) {
        }

        /* JADX INFO: renamed from: b */
        public void m9029b(@NonNull String str, @NonNull List<MediaItem> list, @NonNull Bundle bundle) {
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$j */
    public static abstract class AbstractC2093j {
        /* JADX INFO: renamed from: a */
        public void m9020a(@NonNull String str, Bundle bundle) {
        }

        /* JADX INFO: renamed from: b */
        public void m9021b(@NonNull String str, Bundle bundle, @NonNull List<MediaItem> list) {
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$c */
    public static abstract class AbstractC2086c {
        /* JADX INFO: renamed from: a */
        public void m9009a(String str, Bundle bundle, Bundle bundle2) {
        }

        /* JADX INFO: renamed from: b */
        public void m9010b(String str, Bundle bundle, Bundle bundle2) {
        }

        /* JADX INFO: renamed from: c */
        public void m9011c(String str, Bundle bundle, Bundle bundle2) {
        }
    }
}
