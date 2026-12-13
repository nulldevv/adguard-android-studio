package p567g4;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import p331f4.StorageBootstrapper;
import p397l4.FileDescriptor;
import p397l4.InterfaceC9496e;
import p407m3.Threading;
import p452q4.InterfaceC9980a;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: g4.b, reason: use source file name */
/* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001d2\u0006\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010(\u001a\u00020\u0019H\u0016¢\u0006\u0004\b*\u0010+¨\u0006,"}, m34209d2 = {"Lg4/b;", "Lg4/c;", "Lq4/a;", "adapter", "Lf4/a;", "bootstrapper", "Lm3/N;", "threading", "<init>", "(Lq4/a;Lf4/a;Lm3/N;)V", "Ll4/e;", "b", "()Ll4/e;", DateTokenConverter.CONVERTER_KEY, "Landroid/net/Uri;", "uri", "Ljava/io/OutputStream;", "u", "(Landroid/net/Uri;)Ljava/io/OutputStream;", "Ljava/io/InputStream;", "c", "(Landroid/net/Uri;)Ljava/io/InputStream;", "url", "n", "(Ll4/e;)Ljava/io/InputStream;", "", "e", "(Landroid/net/Uri;)Ljava/lang/String;", "directory", "", "r", "(Ll4/e;)Ljava/util/List;", "", "q", "(Ll4/e;)J", "", "l", "(Landroid/net/Uri;)Z", IntegerTokenConverter.CONVERTER_KEY, "(Ll4/e;)Z", "path", "Ll4/a;", "v", "(Ljava/lang/String;)Ll4/a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UserFileSystemAdapterBootstrapDecoratorAndroidImpl extends UserFileSystemAdapterBootstrapDecoratorCommonImpl {

    /* JADX INFO: renamed from: g4.b$a */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ll4/e;", "a", "()Ll4/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<InterfaceC9496e> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC9496e invoke() {
            return UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo9405b();
        }
    }

    /* JADX INFO: renamed from: g4.b$b */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ll4/e;", "a", "()Ll4/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<InterfaceC9496e> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC9496e invoke() {
            return UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo9407d();
        }
    }

    /* JADX INFO: renamed from: g4.b$c */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ll4/a;", "a", "()Ll4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<FileDescriptor> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f32292i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f32292i = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FileDescriptor invoke() {
            return UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo9425v(this.f32292i);
        }
    }

    /* JADX INFO: renamed from: g4.b$d */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Uri f32294i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Uri uri) {
            super(0);
            this.f32294i = uri;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo9408e(this.f32294i);
        }
    }

    /* JADX INFO: renamed from: g4.b$e */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Long> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC9496e f32296i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC9496e interfaceC9496e) {
            super(0);
            this.f32296i = interfaceC9496e;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo9420q(this.f32296i));
        }
    }

    /* JADX INFO: renamed from: g4.b$f */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ljava/io/InputStream;", "a", "()Ljava/io/InputStream;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<InputStream> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Uri f32298i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Uri uri) {
            super(0);
            this.f32298i = uri;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InputStream invoke() {
            return UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo9406c(this.f32298i);
        }
    }

    /* JADX INFO: renamed from: g4.b$g */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ljava/io/InputStream;", "a", "()Ljava/io/InputStream;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<InputStream> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC9496e f32300i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC9496e interfaceC9496e) {
            super(0);
            this.f32300i = interfaceC9496e;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InputStream invoke() {
            return UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo9417n(this.f32300i);
        }
    }

    /* JADX INFO: renamed from: g4.b$h */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ljava/io/OutputStream;", "a", "()Ljava/io/OutputStream;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<OutputStream> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Uri f32302i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Uri uri) {
            super(0);
            this.f32302i = uri;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OutputStream invoke() {
            return UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo9424u(this.f32302i);
        }
    }

    /* JADX INFO: renamed from: g4.b$i */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class i extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC9496e f32304i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC9496e interfaceC9496e) {
            super(0);
            this.f32304i = interfaceC9496e;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo9412i(this.f32304i));
        }
    }

    /* JADX INFO: renamed from: g4.b$j */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "Ll4/e;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<List<? extends InterfaceC9496e>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC9496e f32306i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC9496e interfaceC9496e) {
            super(0);
            this.f32306i = interfaceC9496e;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends InterfaceC9496e> invoke() {
            return UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo9421r(this.f32306i);
        }
    }

    /* JADX INFO: renamed from: g4.b$k */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class k extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Uri f32308i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Uri uri) {
            super(0);
            this.f32308i = uri;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(UserFileSystemAdapterBootstrapDecoratorAndroidImpl.this.get_adapter().mo9415l(this.f32308i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserFileSystemAdapterBootstrapDecoratorAndroidImpl(InterfaceC9980a adapter, StorageBootstrapper bootstrapper, Threading threading) {
        super(adapter, bootstrapper, threading);
        Intrinsics3.m34267g(adapter, "adapter");
        Intrinsics3.m34267g(bootstrapper, "bootstrapper");
        Intrinsics3.m34267g(threading, "threading");
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: b */
    public InterfaceC9496e mo9405b() {
        return (InterfaceC9496e) m28992y(new a());
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: c */
    public InputStream mo9406c(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        return (InputStream) m28992y(new f(uri));
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: d */
    public InterfaceC9496e mo9407d() {
        return (InterfaceC9496e) m28992y(new b());
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: e */
    public String mo9408e(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        return (String) m28992y(new d(uri));
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: i */
    public boolean mo9412i(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return ((Boolean) m28992y(new i(url))).booleanValue();
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: l */
    public boolean mo9415l(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        return ((Boolean) m28992y(new k(uri))).booleanValue();
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: n */
    public InputStream mo9417n(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return (InputStream) m28992y(new g(url));
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: q */
    public long mo9420q(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return ((Number) m28992y(new e(url))).longValue();
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: r */
    public List<InterfaceC9496e> mo9421r(InterfaceC9496e directory) {
        Intrinsics3.m34267g(directory, "directory");
        return (List) m28992y(new j(directory));
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: u */
    public OutputStream mo9424u(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        return (OutputStream) m28992y(new h(uri));
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: v */
    public FileDescriptor mo9425v(String path) {
        Intrinsics3.m34267g(path, "path");
        return (FileDescriptor) m28992y(new c(path));
    }
}
