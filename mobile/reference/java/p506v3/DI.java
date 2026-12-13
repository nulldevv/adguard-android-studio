package p506v3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.HashMap;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: v3.d, reason: use source file name */
/* JADX INFO: compiled from: DI.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJE\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0016\u001a\u00028\u0000\"\b\b\u0000\u0010\u0014*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0018\u001a\u00028\u0000\"\b\b\u0000\u0010\u0014*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0018\u0010\u0017J+\u0010\u0019\u001a\u00028\u0000\"\b\b\u0000\u0010\u0014*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0019\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010 R\u0014\u0010#\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\"R0\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0$j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010)¨\u0006*"}, m34209d2 = {"Lv3/d;", "", "<init>", "()V", "Lv3/h;", "runtime", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(Lv3/h;)V", "Lv3/g;", "requisite", "", "scopeName", "", "overrideExistingDependencies", "Lkotlin/Function2;", "Lv3/e;", "block", "g", "(Lv3/g;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;)V", "T", "type", "f", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "c", "b", "j", "(Ljava/lang/String;)Ljava/lang/String;", "Lv3/l;", "e", "(Ljava/lang/String;)Lv3/l;", "Lv3/i;", "Lv3/i;", "runtimeHolder", "Ljava/lang/String;", "rootScopeName", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/HashMap;", "scopes", "()Lv3/h;", "di_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DI {

    /* JADX INFO: renamed from: a */
    public static final DI f41138a = new DI();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final DIRuntimeHolder runtimeHolder = new DIRuntimeHolder();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final String rootScopeName = "root";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final HashMap<String, DIScope> scopes = new HashMap<>();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: v3.d$a */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a<T> extends Lambda implements InterfaceC10177a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f41142e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Object f41143i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Object obj) {
            super(0);
            this.f41142e = str;
            this.f41143i = obj;
        }

        @Override // p488t7.InterfaceC10177a
        public final T invoke() {
            return (T) DI.f41138a.m39275e(this.f41142e).m39295d(this.f41143i);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: v3.d$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b<T> extends Lambda implements InterfaceC10177a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f41144e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Object f41145i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Object obj) {
            super(0);
            this.f41144e = str;
            this.f41145i = obj;
        }

        @Override // p488t7.InterfaceC10177a
        public final T invoke() {
            return (T) DI.f41138a.m39275e(this.f41144e).m39296e(this.f41145i);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: v3.d$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c<T> extends Lambda implements InterfaceC10177a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f41146e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Object f41147i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Object obj) {
            super(0);
            this.f41146e = str;
            this.f41147i = obj;
        }

        @Override // p488t7.InterfaceC10177a
        public final T invoke() {
            return (T) DI.f41138a.m39275e(this.f41146e).m39298g(this.f41147i);
        }
    }

    /* JADX INFO: renamed from: v3.d$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f41148e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DIDependencyBundle f41149i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f41150j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, DIDependencyBundle dIDependencyBundle, boolean z9) {
            super(0);
            this.f41148e = str;
            this.f41149i = dIDependencyBundle;
            this.f41150j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DI.f41138a.m39275e(this.f41148e).m39299h(this.f41149i.m39283d(), this.f41150j);
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m39271h(DI di, C10450g c10450g, String str, boolean z9, Function2 function2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        di.m39277g(c10450g, str, z9, function2);
    }

    /* JADX INFO: renamed from: b */
    public final <T> T m39272b(Object type, String scopeName) {
        Intrinsics3.m34267g(type, "type");
        return (T) DIRuntime2.m39291a(m39274d(), this, new a(scopeName, type));
    }

    /* JADX INFO: renamed from: c */
    public final <T> T m39273c(Object type, String scopeName) {
        Intrinsics3.m34267g(type, "type");
        return (T) DIRuntime2.m39291a(m39274d(), this, new b(scopeName, type));
    }

    /* JADX INFO: renamed from: d */
    public final DIRuntime m39274d() {
        return runtimeHolder.m39289a();
    }

    /* JADX INFO: renamed from: e */
    public final DIScope m39275e(String scopeName) {
        String strM39279j = m39279j(scopeName);
        HashMap<String, DIScope> map = scopes;
        DIScope dIScope = map.get(strM39279j);
        if (dIScope == null) {
            dIScope = new DIScope(strM39279j, new HashMap());
            map.put(strM39279j, dIScope);
        }
        return dIScope;
    }

    /* JADX INFO: renamed from: f */
    public final <T> T m39276f(Object type, String scopeName) {
        Intrinsics3.m34267g(type, "type");
        return (T) DIRuntime2.m39291a(m39274d(), this, new c(scopeName, type));
    }

    /* JADX INFO: renamed from: g */
    public final void m39277g(C10450g requisite, String scopeName, boolean overrideExistingDependencies, Function2<? super DIDependencyBundle, ? super C10450g, Unit> block) {
        Intrinsics3.m34267g(requisite, "requisite");
        Intrinsics3.m34267g(block, "block");
        DIDependencyBundle dIDependencyBundle = new DIDependencyBundle();
        block.mo40893invoke(dIDependencyBundle, requisite);
        DIRuntime2.m39291a(m39274d(), this, new d(scopeName, dIDependencyBundle, overrideExistingDependencies));
    }

    /* JADX INFO: renamed from: i */
    public final void m39278i(DIRuntime runtime) {
        Intrinsics3.m34267g(runtime, "runtime");
        runtimeHolder.m39290b(runtime);
    }

    /* JADX INFO: renamed from: j */
    public final String m39279j(String scopeName) {
        return scopeName == null ? rootScopeName : scopeName;
    }
}
