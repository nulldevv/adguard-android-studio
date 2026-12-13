package p567g4;

import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p331f4.StorageBootstrapper;
import p397l4.InterfaceC9496e;
import p407m3.C9591k;
import p407m3.Threading;
import p452q4.InterfaceC9980a;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: g4.c, reason: use source file name */
/* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 42\u00020\u0001:\u00014B3\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\b&\u0010'J#\u0010*\u001a\u00028\u0000\"\u0004\b\u0000\u0010(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0004¢\u0006\u0004\b*\u0010+R\u001a\u0010\u0002\u001a\u00020\u00018\u0004X\u0084\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, m34209d2 = {"Lg4/c;", "Lq4/a;", "_adapter", "Lf4/a;", "bootstrapper", "Lkotlin/Function1;", "Lkotlin/Function0;", "Le7/E;", "runBootstrap", "<init>", "(Lq4/a;Lf4/a;Lkotlin/jvm/functions/Function1;)V", "Lm3/N;", "threading", "(Lq4/a;Lf4/a;Lm3/N;)V", "Ll4/e;", "url", "", "p", "(Ll4/e;)Ljava/lang/String;", "", "t", "(Ll4/e;)Ljava/util/List;", "content", "", "j", "(Ll4/e;Ljava/lang/String;)Z", "", "h", "(Ll4/e;[B)Z", "f", "(Ll4/e;)Ll4/e;", "g", "m", "(Ll4/e;)Z", "o", "s", "()Ll4/e;", "absolutePath", "k", "(Ljava/lang/String;)Ll4/e;", "R", "block", "y", "(Lt7/a;)Ljava/lang/Object;", "a", "Lq4/a;", "z", "()Lq4/a;", "Lm3/k;", "b", "Lm3/k;", "latch", "c", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class UserFileSystemAdapterBootstrapDecoratorCommonImpl implements InterfaceC9980a {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f32310d = LoggerFactory.f756a.m1215b(Reflection.m34216b(UserFileSystemAdapterBootstrapDecoratorCommonImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9980a _adapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final C9591k latch;

    /* JADX INFO: renamed from: g4.c$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "it", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Function0 extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Threading f32313e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Function0(Threading threading) {
            super(1);
            this.f32313e = threading;
        }

        /* JADX INFO: renamed from: a */
        public final void m28994a(InterfaceC10177a<Unit> it) {
            Intrinsics3.m34267g(it, "it");
            this.f32313e.getBackground().mo34931d(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m28994a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: g4.c$b */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StorageBootstrapper f32314e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserFileSystemAdapterBootstrapDecoratorCommonImpl f32315i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(StorageBootstrapper storageBootstrapper, UserFileSystemAdapterBootstrapDecoratorCommonImpl userFileSystemAdapterBootstrapDecoratorCommonImpl) {
            super(0);
            this.f32314e = storageBootstrapper;
            this.f32315i = userFileSystemAdapterBootstrapDecoratorCommonImpl;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserFileSystemAdapterBootstrapDecoratorCommonImpl.f32310d.info("Initializing user file system adapter decorator...");
            this.f32314e.mo28160a();
            this.f32315i.latch.m35028c();
        }
    }

    /* JADX INFO: renamed from: g4.c$d */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ll4/e;", "a", "()Ll4/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<InterfaceC9496e> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC9496e f32317i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC9496e interfaceC9496e) {
            super(0);
            this.f32317i = interfaceC9496e;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC9496e invoke() {
            return UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo9409f(this.f32317i);
        }
    }

    /* JADX INFO: renamed from: g4.c$e */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ll4/e;", "a", "()Ll4/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<InterfaceC9496e> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC9496e f32319i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC9496e interfaceC9496e) {
            super(0);
            this.f32319i = interfaceC9496e;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC9496e invoke() {
            return UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo9410g(this.f32319i);
        }
    }

    /* JADX INFO: renamed from: g4.c$f */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class f extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC9496e f32321i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC9496e interfaceC9496e) {
            super(0);
            this.f32321i = interfaceC9496e;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo9418o(this.f32321i));
        }
    }

    /* JADX INFO: renamed from: g4.c$g */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ll4/e;", "a", "()Ll4/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<InterfaceC9496e> {
        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC9496e invoke() {
            return UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().getVirtualRootDir();
        }
    }

    /* JADX INFO: renamed from: g4.c$h */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ll4/e;", "a", "()Ll4/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<InterfaceC9496e> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f32324i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(0);
            this.f32324i = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC9496e invoke() {
            return UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo9414k(this.f32324i);
        }
    }

    /* JADX INFO: renamed from: g4.c$i */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class i extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC9496e f32326i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC9496e interfaceC9496e) {
            super(0);
            this.f32326i = interfaceC9496e;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo9419p(this.f32326i);
        }
    }

    /* JADX INFO: renamed from: g4.c$j */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class j extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC9496e f32328i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC9496e interfaceC9496e) {
            super(0);
            this.f32328i = interfaceC9496e;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo9423t(this.f32328i);
        }
    }

    /* JADX INFO: renamed from: g4.c$k */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class k extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC9496e f32330i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(InterfaceC9496e interfaceC9496e) {
            super(0);
            this.f32330i = interfaceC9496e;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo9416m(this.f32330i));
        }
    }

    /* JADX INFO: renamed from: g4.c$l */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class l extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC9496e f32332i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f32333j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC9496e interfaceC9496e, String str) {
            super(0);
            this.f32332i = interfaceC9496e;
            this.f32333j = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo9413j(this.f32332i, this.f32333j));
        }
    }

    /* JADX INFO: renamed from: g4.c$m */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class m extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC9496e f32335i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ byte[] f32336j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC9496e interfaceC9496e, byte[] bArr) {
            super(0);
            this.f32335i = interfaceC9496e;
            this.f32336j = bArr;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo9411h(this.f32335i, this.f32336j));
        }
    }

    public UserFileSystemAdapterBootstrapDecoratorCommonImpl(InterfaceC9980a interfaceC9980a, StorageBootstrapper storageBootstrapper, Function1<? super InterfaceC10177a<Unit>, Unit> function1) {
        this._adapter = interfaceC9980a;
        this.latch = new C9591k(1);
        function1.invoke(new b(storageBootstrapper, this));
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: f */
    public InterfaceC9496e mo9409f(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return (InterfaceC9496e) m28992y(new d(url));
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: g */
    public InterfaceC9496e mo9410g(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return (InterfaceC9496e) m28992y(new e(url));
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: h */
    public boolean mo9411h(InterfaceC9496e url, byte[] content) {
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(content, "content");
        return ((Boolean) m28992y(new m(url, content))).booleanValue();
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: j */
    public boolean mo9413j(InterfaceC9496e url, String content) {
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(content, "content");
        return ((Boolean) m28992y(new l(url, content))).booleanValue();
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: k */
    public InterfaceC9496e mo9414k(String absolutePath) {
        Intrinsics3.m34267g(absolutePath, "absolutePath");
        return (InterfaceC9496e) m28992y(new h(absolutePath));
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: m */
    public boolean mo9416m(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return ((Boolean) m28992y(new k(url))).booleanValue();
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: o */
    public boolean mo9418o(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return ((Boolean) m28992y(new f(url))).booleanValue();
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: p */
    public String mo9419p(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return (String) m28992y(new i(url));
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: s */
    public InterfaceC9496e getVirtualRootDir() {
        return (InterfaceC9496e) m28992y(new g());
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: t */
    public List<String> mo9423t(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return (List) m28992y(new j(url));
    }

    /* JADX INFO: renamed from: y */
    public final <R> R m28992y(InterfaceC10177a<? extends R> block) {
        Intrinsics3.m34267g(block, "block");
        this.latch.m35026a();
        return block.invoke();
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final InterfaceC9980a get_adapter() {
        return this._adapter;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserFileSystemAdapterBootstrapDecoratorCommonImpl(InterfaceC9980a _adapter, StorageBootstrapper bootstrapper, Threading threading) {
        this(_adapter, bootstrapper, new Function0(threading));
        Intrinsics3.m34267g(_adapter, "_adapter");
        Intrinsics3.m34267g(bootstrapper, "bootstrapper");
        Intrinsics3.m34267g(threading, "threading");
    }
}
