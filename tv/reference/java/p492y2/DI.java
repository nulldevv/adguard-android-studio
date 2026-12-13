package p492y2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.HashMap;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: y2.d, reason: use source file name */
/* JADX INFO: compiled from: DI.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJE\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0016\u001a\u00028\u0000\"\b\b\u0000\u0010\u0014*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0018\u001a\u00028\u0000\"\b\b\u0000\u0010\u0014*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0018\u0010\u0017J+\u0010\u0019\u001a\u00028\u0000\"\b\b\u0000\u0010\u0014*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0019\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010 R\u0014\u0010#\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\"R0\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0$j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010)¨\u0006*"}, m19802d2 = {"Ly2/d;", "", "<init>", "()V", "Ly2/h;", "runtime", "Lm6/E;", IntegerTokenConverter.CONVERTER_KEY, "(Ly2/h;)V", "Ly2/g;", "requisite", "", "scopeName", "", "overrideExistingDependencies", "Lkotlin/Function2;", "Ly2/e;", "block", "g", "(Ly2/g;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;)V", "T", "type", "f", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "c", "b", "j", "(Ljava/lang/String;)Ljava/lang/String;", "Ly2/l;", "e", "(Ljava/lang/String;)Ly2/l;", "Ly2/i;", "Ly2/i;", "runtimeHolder", "Ljava/lang/String;", "rootScopeName", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/HashMap;", "scopes", "()Ly2/h;", "di_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DI {

    /* JADX INFO: renamed from: a */
    public static final DI f21784a = new DI();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final DIRuntimeHolder runtimeHolder = new DIRuntimeHolder();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final String rootScopeName = "root";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final HashMap<String, DIScope> scopes = new HashMap<>();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: y2.d$a */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a<T> extends Lambda implements InterfaceC0107a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21788e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Object f21789i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Object obj) {
            super(0);
            this.f21788e = str;
            this.f21789i = obj;
        }

        @Override // p016B6.InterfaceC0107a
        public final T invoke() {
            return (T) DI.f21784a.m26162e(this.f21788e).m26181d(this.f21789i);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: y2.d$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b<T> extends Lambda implements InterfaceC0107a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21790e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Object f21791i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Object obj) {
            super(0);
            this.f21790e = str;
            this.f21791i = obj;
        }

        @Override // p016B6.InterfaceC0107a
        public final T invoke() {
            return (T) DI.f21784a.m26162e(this.f21790e).m26182e(this.f21791i);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: y2.d$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c<T> extends Lambda implements InterfaceC0107a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21792e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Object f21793i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Object obj) {
            super(0);
            this.f21792e = str;
            this.f21793i = obj;
        }

        @Override // p016B6.InterfaceC0107a
        public final T invoke() {
            return (T) DI.f21784a.m26162e(this.f21792e).m26184g(this.f21793i);
        }
    }

    /* JADX INFO: renamed from: y2.d$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21794e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DIDependencyBundle f21795i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f21796j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, DIDependencyBundle dIDependencyBundle, boolean z9) {
            super(0);
            this.f21794e = str;
            this.f21795i = dIDependencyBundle;
            this.f21796j = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DI.f21784a.m26162e(this.f21794e).m26185h(this.f21795i.m26169c(), this.f21796j);
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m26158h(DI di, C7566g c7566g, String str, boolean z9, Function2 function2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            str = null;
        }
        if ((i9 & 4) != 0) {
            z9 = false;
        }
        di.m26164g(c7566g, str, z9, function2);
    }

    /* JADX INFO: renamed from: b */
    public final <T> T m26159b(Object type, String scopeName) {
        Intrinsics.m19859f(type, "type");
        return (T) DIRuntime2.m26177a(m26161d(), this, new a(scopeName, type));
    }

    /* JADX INFO: renamed from: c */
    public final <T> T m26160c(Object type, String scopeName) {
        Intrinsics.m19859f(type, "type");
        return (T) DIRuntime2.m26177a(m26161d(), this, new b(scopeName, type));
    }

    /* JADX INFO: renamed from: d */
    public final DIRuntime m26161d() {
        return runtimeHolder.m26175a();
    }

    /* JADX INFO: renamed from: e */
    public final DIScope m26162e(String scopeName) {
        String strM26166j = m26166j(scopeName);
        HashMap<String, DIScope> map = scopes;
        DIScope dIScope = map.get(strM26166j);
        if (dIScope == null) {
            dIScope = new DIScope(strM26166j, new HashMap());
            map.put(strM26166j, dIScope);
        }
        return dIScope;
    }

    /* JADX INFO: renamed from: f */
    public final <T> T m26163f(Object type, String scopeName) {
        Intrinsics.m19859f(type, "type");
        return (T) DIRuntime2.m26177a(m26161d(), this, new c(scopeName, type));
    }

    /* JADX INFO: renamed from: g */
    public final void m26164g(C7566g requisite, String scopeName, boolean overrideExistingDependencies, Function2<? super DIDependencyBundle, ? super C7566g, Unit> block) {
        Intrinsics.m19859f(requisite, "requisite");
        Intrinsics.m19859f(block, "block");
        DIDependencyBundle dIDependencyBundle = new DIDependencyBundle();
        block.mo26418invoke(dIDependencyBundle, requisite);
        DIRuntime2.m26177a(m26161d(), this, new d(scopeName, dIDependencyBundle, overrideExistingDependencies));
    }

    /* JADX INFO: renamed from: i */
    public final void m26165i(DIRuntime runtime) {
        Intrinsics.m19859f(runtime, "runtime");
        runtimeHolder.m26176b(runtime);
    }

    /* JADX INFO: renamed from: j */
    public final String m26166j(String scopeName) {
        return scopeName == null ? rootScopeName : scopeName;
    }
}
