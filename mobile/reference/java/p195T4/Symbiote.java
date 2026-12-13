package p195T4;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T4.a, reason: use source file name */
/* JADX INFO: compiled from: Symbiote.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0003\b\u0018\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, m34209d2 = {"LT4/a;", "", "<init>", "()V", "LT4/d;", "activity", "Landroid/content/Context;", "baseContext", "a", "(LT4/d;Landroid/content/Context;)Landroid/content/Context;", "LT4/a$a;", DateTokenConverter.CONVERTER_KEY, "(LT4/d;)LT4/a$a;", "Landroid/os/Bundle;", "savedInstanceState", "LT4/a$c;", "f", "(LT4/d;Landroid/os/Bundle;)LT4/a$c;", "LT4/a$b;", "e", "(LT4/d;Landroid/os/Bundle;)LT4/a$b;", "Landroid/content/Intent;", "intent", "Le7/E;", "b", "(LT4/d;Landroid/content/Intent;)V", "g", "(LT4/d;)V", "c", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class Symbiote {

    /* JADX INFO: renamed from: T4.a$a */
    /* JADX INFO: compiled from: Symbiote.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"LT4/a$a;", "", "a", "b", "LT4/a$a$a;", "LT4/a$a$b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface a {

        /* JADX INFO: renamed from: T4.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Symbiote.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, m34209d2 = {"LT4/a$a$a;", "LT4/a$a;", "Lkotlin/Function0;", "Le7/E;", "a", "Lt7/a;", "()Lt7/a;", "payload", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10985a implements a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final InterfaceC10177a<Unit> payload;

            /* JADX INFO: renamed from: a */
            public final InterfaceC10177a<Unit> m11494a() {
                return this.payload;
            }
        }

        /* JADX INFO: renamed from: T4.a$a$b */
        /* JADX INFO: compiled from: Symbiote.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LT4/a$a$b;", "LT4/a$a;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements a {

            /* JADX INFO: renamed from: a */
            public static final b f9985a = new b();
        }
    }

    /* JADX INFO: renamed from: T4.a$b */
    /* JADX INFO: compiled from: Symbiote.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"LT4/a$b;", "", "a", "b", "LT4/a$b$a;", "LT4/a$b$b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: T4.a$b$a */
        /* JADX INFO: compiled from: Symbiote.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, m34209d2 = {"LT4/a$b$a;", "LT4/a$b;", "Lkotlin/Function0;", "Le7/E;", "a", "Lt7/a;", "()Lt7/a;", "payload", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final InterfaceC10177a<Unit> payload;

            /* JADX INFO: renamed from: a */
            public final InterfaceC10177a<Unit> m11495a() {
                return this.payload;
            }
        }

        /* JADX INFO: renamed from: T4.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Symbiote.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LT4/a$b$b;", "LT4/a$b;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10986b implements b {

            /* JADX INFO: renamed from: a */
            public static final C10986b f9987a = new C10986b();
        }
    }

    /* JADX INFO: renamed from: T4.a$c */
    /* JADX INFO: compiled from: Symbiote.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"LT4/a$c;", "", "a", "b", "LT4/a$c$a;", "LT4/a$c$b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface c {

        /* JADX INFO: renamed from: T4.a$c$a */
        /* JADX INFO: compiled from: Symbiote.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, m34209d2 = {"LT4/a$c$a;", "LT4/a$c;", "Lkotlin/Function0;", "Le7/E;", "a", "Lt7/a;", "()Lt7/a;", "payload", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final InterfaceC10177a<Unit> payload;

            /* JADX INFO: renamed from: a */
            public final InterfaceC10177a<Unit> m11496a() {
                return this.payload;
            }
        }

        /* JADX INFO: renamed from: T4.a$c$b */
        /* JADX INFO: compiled from: Symbiote.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LT4/a$c$b;", "LT4/a$c;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements c {

            /* JADX INFO: renamed from: a */
            public static final b f9989a = new b();
        }
    }

    /* JADX INFO: renamed from: a */
    public Context mo1108a(SymbioticActivity activity, Context baseContext) {
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(baseContext, "baseContext");
        return baseContext;
    }

    /* JADX INFO: renamed from: b */
    public void mo1110b(SymbioticActivity activity, Intent intent) {
        Intrinsics3.m34267g(activity, "activity");
    }

    /* JADX INFO: renamed from: c */
    public void m11491c(SymbioticActivity activity) {
        Intrinsics3.m34267g(activity, "activity");
    }

    /* JADX INFO: renamed from: d */
    public a m11492d(SymbioticActivity activity) {
        Intrinsics3.m34267g(activity, "activity");
        return a.b.f9985a;
    }

    /* JADX INFO: renamed from: e */
    public b mo1111e(SymbioticActivity activity, Bundle savedInstanceState) {
        Intrinsics3.m34267g(activity, "activity");
        return b.C10986b.f9987a;
    }

    /* JADX INFO: renamed from: f */
    public c m11493f(SymbioticActivity activity, Bundle savedInstanceState) {
        Intrinsics3.m34267g(activity, "activity");
        return c.b.f9989a;
    }

    /* JADX INFO: renamed from: g */
    public void mo1109g(SymbioticActivity activity) {
        Intrinsics3.m34267g(activity, "activity");
    }
}
