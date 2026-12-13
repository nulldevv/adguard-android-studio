package p521j3;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import p016B6.InterfaceC0107a;
import p333i3.StorageBootstrapper;
import p393o3.InterfaceC6792c;
import p402p2.Threading;
import p443t3.InterfaceC7168a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: j3.b, reason: use source file name */
/* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001d2\u0006\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010%¨\u0006&"}, m19802d2 = {"Lj3/b;", "Lj3/c;", "Lt3/a;", "adapter", "Li3/a;", "bootstrapper", "Lp2/M;", "threading", "<init>", "(Lt3/a;Li3/a;Lp2/M;)V", "Lo3/c;", "b", "()Lo3/c;", "e", "Landroid/net/Uri;", "uri", "Ljava/io/OutputStream;", "s", "(Landroid/net/Uri;)Ljava/io/OutputStream;", "Ljava/io/InputStream;", DateTokenConverter.CONVERTER_KEY, "(Landroid/net/Uri;)Ljava/io/InputStream;", "url", "h", "(Lo3/c;)Ljava/io/InputStream;", "", "f", "(Landroid/net/Uri;)Ljava/lang/String;", "directory", "", "c", "(Lo3/c;)Ljava/util/List;", "", "k", "(Lo3/c;)J", "", "t", "(Lo3/c;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class UserFileSystemAdapterBootstrapDecoratorAndroidImpl extends UserFileSystemAdapterBootstrapDecoratorCommonImpl {

    /* JADX INFO: renamed from: j3.b$a */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lo3/c;", "a", "()Lo3/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<InterfaceC6792c> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC6792c invoke() {
            return UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo18807b();
        }
    }

    /* JADX INFO: renamed from: j3.b$b */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lo3/c;", "a", "()Lo3/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<InterfaceC6792c> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC6792c invoke() {
            return UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo18810e();
        }
    }

    /* JADX INFO: renamed from: j3.b$c */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Uri f16238i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Uri uri) {
            super(0);
            this.f16238i = uri;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo18811f(this.f16238i);
        }
    }

    /* JADX INFO: renamed from: j3.b$d */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"", "a", "()Ljava/lang/Long;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Long> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC6792c f16240i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC6792c interfaceC6792c) {
            super(0);
            this.f16240i = interfaceC6792c;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo18813k(this.f16240i));
        }
    }

    /* JADX INFO: renamed from: j3.b$e */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ljava/io/InputStream;", "a", "()Ljava/io/InputStream;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<InputStream> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Uri f16242i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Uri uri) {
            super(0);
            this.f16242i = uri;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InputStream invoke() {
            return UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo18809d(this.f16242i);
        }
    }

    /* JADX INFO: renamed from: j3.b$f */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ljava/io/InputStream;", "a", "()Ljava/io/InputStream;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<InputStream> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC6792c f16244i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC6792c interfaceC6792c) {
            super(0);
            this.f16244i = interfaceC6792c;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InputStream invoke() {
            return UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo18812h(this.f16244i);
        }
    }

    /* JADX INFO: renamed from: j3.b$g */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ljava/io/OutputStream;", "a", "()Ljava/io/OutputStream;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<OutputStream> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Uri f16246i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Uri uri) {
            super(0);
            this.f16246i = uri;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OutputStream invoke() {
            return UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo18814s(this.f16246i);
        }
    }

    /* JADX INFO: renamed from: j3.b$h */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class h extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC6792c f16248i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC6792c interfaceC6792c) {
            super(0);
            this.f16248i = interfaceC6792c;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo18815t(this.f16248i));
        }
    }

    /* JADX INFO: renamed from: j3.b$i */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "Lo3/c;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC0107a<List<? extends InterfaceC6792c>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC6792c f16250i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC6792c interfaceC6792c) {
            super(0);
            this.f16250i = interfaceC6792c;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends InterfaceC6792c> invoke() {
            return UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo18808c(this.f16250i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserFileSystemAdapterBootstrapDecoratorAndroidImpl(InterfaceC7168a adapter, StorageBootstrapper bootstrapper, Threading threading) {
        super(adapter, bootstrapper, threading);
        Intrinsics.m19859f(adapter, "adapter");
        Intrinsics.m19859f(bootstrapper, "bootstrapper");
        Intrinsics.m19859f(threading, "threading");
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: b */
    public InterfaceC6792c mo18807b() {
        return (InterfaceC6792c) m18834w(new a());
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: c */
    public List<InterfaceC6792c> mo18808c(InterfaceC6792c directory) {
        Intrinsics.m19859f(directory, "directory");
        return (List) m18834w(new i(directory));
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: d */
    public InputStream mo18809d(Uri uri) {
        Intrinsics.m19859f(uri, "uri");
        return (InputStream) m18834w(new e(uri));
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: e */
    public InterfaceC6792c mo18810e() {
        return (InterfaceC6792c) m18834w(new b());
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: f */
    public String mo18811f(Uri uri) {
        Intrinsics.m19859f(uri, "uri");
        return (String) m18834w(new c(uri));
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: h */
    public InputStream mo18812h(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return (InputStream) m18834w(new f(url));
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: k */
    public long mo18813k(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return ((Number) m18834w(new d(url))).longValue();
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: s */
    public OutputStream mo18814s(Uri uri) {
        Intrinsics.m19859f(uri, "uri");
        return (OutputStream) m18834w(new g(uri));
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: t */
    public boolean mo18815t(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return ((Boolean) m18834w(new h(url))).booleanValue();
    }
}
