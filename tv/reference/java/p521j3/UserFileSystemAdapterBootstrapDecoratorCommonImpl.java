package p521j3;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p016B6.InterfaceC0107a;
import p333i3.StorageBootstrapper;
import p376m6.Unit;
import p393o3.InterfaceC6792c;
import p402p2.C6869j;
import p402p2.Threading;
import p443t3.InterfaceC7168a;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: j3.c, reason: use source file name */
/* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 42\u00020\u0001:\u00014B3\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\b&\u0010'J#\u0010*\u001a\u00028\u0000\"\u0004\b\u0000\u0010(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0004¢\u0006\u0004\b*\u0010+R\u001a\u0010\u0002\u001a\u00020\u00018\u0004X\u0084\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, m19802d2 = {"Lj3/c;", "Lt3/a;", "_adapter", "Li3/a;", "bootstrapper", "Lkotlin/Function1;", "Lkotlin/Function0;", "Lm6/E;", "runBootstrap", "<init>", "(Lt3/a;Li3/a;Lkotlin/jvm/functions/Function1;)V", "Lp2/M;", "threading", "(Lt3/a;Li3/a;Lp2/M;)V", "Lo3/c;", "url", "", "g", "(Lo3/c;)Ljava/lang/String;", "", "p", "(Lo3/c;)Ljava/util/List;", "content", "", "l", "(Lo3/c;Ljava/lang/String;)Z", "", "o", "(Lo3/c;[B)Z", "n", "(Lo3/c;)Lo3/c;", IntegerTokenConverter.CONVERTER_KEY, "m", "(Lo3/c;)Z", "r", "q", "()Lo3/c;", "absolutePath", "j", "(Ljava/lang/String;)Lo3/c;", "R", "block", "w", "(LB6/a;)Ljava/lang/Object;", "a", "Lt3/a;", "x", "()Lt3/a;", "Lp2/j;", "b", "Lp2/j;", "latch", "c", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class UserFileSystemAdapterBootstrapDecoratorCommonImpl implements InterfaceC7168a {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f16252d = LoggerFactory.f1319a.m1582b(Reflection.m19809b(UserFileSystemAdapterBootstrapDecoratorCommonImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC7168a _adapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final C6869j latch;

    /* JADX INFO: renamed from: j3.c$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lkotlin/Function0;", "Lm6/E;", "it", "a", "(LB6/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class Function0 extends Lambda implements Function1<InterfaceC0107a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Threading f16255e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Function0(Threading threading) {
            super(1);
            this.f16255e = threading;
        }

        /* JADX INFO: renamed from: a */
        public final void m18836a(InterfaceC0107a<Unit> it) {
            Intrinsics.m19859f(it, "it");
            this.f16255e.getBackground().mo22949a(it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC0107a<? extends Unit> interfaceC0107a) {
            m18836a(interfaceC0107a);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: j3.c$b */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StorageBootstrapper f16256e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserFileSystemAdapterBootstrapDecoratorCommonImpl f16257i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(StorageBootstrapper storageBootstrapper, UserFileSystemAdapterBootstrapDecoratorCommonImpl userFileSystemAdapterBootstrapDecoratorCommonImpl) {
            super(0);
            this.f16256e = storageBootstrapper;
            this.f16257i = userFileSystemAdapterBootstrapDecoratorCommonImpl;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserFileSystemAdapterBootstrapDecoratorCommonImpl.f16252d.info("Initializing user file system adapter decorator...");
            this.f16256e.mo15617a();
            this.f16257i.latch.m23045c();
        }
    }

    /* JADX INFO: renamed from: j3.c$d */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lo3/c;", "a", "()Lo3/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<InterfaceC6792c> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC6792c f16259i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC6792c interfaceC6792c) {
            super(0);
            this.f16259i = interfaceC6792c;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC6792c invoke() {
            return UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo18829n(this.f16259i);
        }
    }

    /* JADX INFO: renamed from: j3.c$e */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lo3/c;", "a", "()Lo3/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<InterfaceC6792c> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC6792c f16261i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC6792c interfaceC6792c) {
            super(0);
            this.f16261i = interfaceC6792c;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC6792c invoke() {
            return UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo18825i(this.f16261i);
        }
    }

    /* JADX INFO: renamed from: j3.c$f */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class f extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC6792c f16263i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC6792c interfaceC6792c) {
            super(0);
            this.f16263i = interfaceC6792c;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo18833r(this.f16263i));
        }
    }

    /* JADX INFO: renamed from: j3.c$g */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lo3/c;", "a", "()Lo3/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<InterfaceC6792c> {
        public g() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC6792c invoke() {
            return UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo18832q();
        }
    }

    /* JADX INFO: renamed from: j3.c$h */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lo3/c;", "a", "()Lo3/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<InterfaceC6792c> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f16266i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(0);
            this.f16266i = str;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC6792c invoke() {
            return UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo18826j(this.f16266i);
        }
    }

    /* JADX INFO: renamed from: j3.c$i */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class i extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC6792c f16268i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC6792c interfaceC6792c) {
            super(0);
            this.f16268i = interfaceC6792c;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo18824g(this.f16268i);
        }
    }

    /* JADX INFO: renamed from: j3.c$j */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class j extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC6792c f16270i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC6792c interfaceC6792c) {
            super(0);
            this.f16270i = interfaceC6792c;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo18831p(this.f16270i);
        }
    }

    /* JADX INFO: renamed from: j3.c$k */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class k extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC6792c f16272i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(InterfaceC6792c interfaceC6792c) {
            super(0);
            this.f16272i = interfaceC6792c;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo18828m(this.f16272i));
        }
    }

    /* JADX INFO: renamed from: j3.c$l */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class l extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC6792c f16274i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f16275j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC6792c interfaceC6792c, String str) {
            super(0);
            this.f16274i = interfaceC6792c;
            this.f16275j = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo18827l(this.f16274i, this.f16275j));
        }
    }

    /* JADX INFO: renamed from: j3.c$m */
    /* JADX INFO: compiled from: UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class m extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC6792c f16277i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ byte[] f16278j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC6792c interfaceC6792c, byte[] bArr) {
            super(0);
            this.f16277i = interfaceC6792c;
            this.f16278j = bArr;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(UserFileSystemAdapterBootstrapDecoratorCommonImpl.this.get_adapter().mo18830o(this.f16277i, this.f16278j));
        }
    }

    public UserFileSystemAdapterBootstrapDecoratorCommonImpl(InterfaceC7168a interfaceC7168a, StorageBootstrapper storageBootstrapper, Function1<? super InterfaceC0107a<Unit>, Unit> function1) {
        this._adapter = interfaceC7168a;
        this.latch = new C6869j(1);
        function1.invoke(new b(storageBootstrapper, this));
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: g */
    public String mo18824g(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return (String) m18834w(new i(url));
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: i */
    public InterfaceC6792c mo18825i(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return (InterfaceC6792c) m18834w(new e(url));
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: j */
    public InterfaceC6792c mo18826j(String absolutePath) {
        Intrinsics.m19859f(absolutePath, "absolutePath");
        return (InterfaceC6792c) m18834w(new h(absolutePath));
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: l */
    public boolean mo18827l(InterfaceC6792c url, String content) {
        Intrinsics.m19859f(url, "url");
        Intrinsics.m19859f(content, "content");
        return ((Boolean) m18834w(new l(url, content))).booleanValue();
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: m */
    public boolean mo18828m(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return ((Boolean) m18834w(new k(url))).booleanValue();
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: n */
    public InterfaceC6792c mo18829n(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return (InterfaceC6792c) m18834w(new d(url));
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: o */
    public boolean mo18830o(InterfaceC6792c url, byte[] content) {
        Intrinsics.m19859f(url, "url");
        Intrinsics.m19859f(content, "content");
        return ((Boolean) m18834w(new m(url, content))).booleanValue();
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: p */
    public List<String> mo18831p(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return (List) m18834w(new j(url));
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: q */
    public InterfaceC6792c mo18832q() {
        return (InterfaceC6792c) m18834w(new g());
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: r */
    public boolean mo18833r(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return ((Boolean) m18834w(new f(url))).booleanValue();
    }

    /* JADX INFO: renamed from: w */
    public final <R> R m18834w(InterfaceC0107a<? extends R> block) {
        Intrinsics.m19859f(block, "block");
        this.latch.m23043a();
        return block.invoke();
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final InterfaceC7168a get_adapter() {
        return this._adapter;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserFileSystemAdapterBootstrapDecoratorCommonImpl(InterfaceC7168a _adapter, StorageBootstrapper bootstrapper, Threading threading) {
        this(_adapter, bootstrapper, new Function0(threading));
        Intrinsics.m19859f(_adapter, "_adapter");
        Intrinsics.m19859f(bootstrapper, "bootstrapper");
        Intrinsics.m19859f(threading, "threading");
    }
}
