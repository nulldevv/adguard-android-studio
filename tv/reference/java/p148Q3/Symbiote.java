package p148Q3;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q3.a, reason: use source file name */
/* JADX INFO: compiled from: Symbiote.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0003\b\u0018\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, m19802d2 = {"LQ3/a;", "", "<init>", "()V", "LQ3/d;", "activity", "Landroid/content/Context;", "baseContext", "a", "(LQ3/d;Landroid/content/Context;)Landroid/content/Context;", "LQ3/a$a;", DateTokenConverter.CONVERTER_KEY, "(LQ3/d;)LQ3/a$a;", "Landroid/os/Bundle;", "savedInstanceState", "LQ3/a$c;", "f", "(LQ3/d;Landroid/os/Bundle;)LQ3/a$c;", "LQ3/a$b;", "e", "(LQ3/d;Landroid/os/Bundle;)LQ3/a$b;", "Landroid/content/Intent;", "intent", "Lm6/E;", "b", "(LQ3/d;Landroid/content/Intent;)V", "g", "(LQ3/d;)V", "c", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class Symbiote {

    /* JADX INFO: renamed from: Q3.a$a */
    /* JADX INFO: compiled from: Symbiote.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m19802d2 = {"LQ3/a$a;", "", "a", "b", "LQ3/a$a$a;", "LQ3/a$a$b;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface a {

        /* JADX INFO: renamed from: Q3.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Symbiote.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, m19802d2 = {"LQ3/a$a$a;", "LQ3/a$a;", "Lkotlin/Function0;", "Lm6/E;", "a", "LB6/a;", "()LB6/a;", "payload", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class C7713a implements a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final InterfaceC0107a<Unit> payload;

            /* JADX INFO: renamed from: a */
            public final InterfaceC0107a<Unit> m5402a() {
                return this.payload;
            }
        }

        /* JADX INFO: renamed from: Q3.a$a$b */
        /* JADX INFO: compiled from: Symbiote.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LQ3/a$a$b;", "LQ3/a$a;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b implements a {

            /* JADX INFO: renamed from: a */
            public static final b f4712a = new b();
        }
    }

    /* JADX INFO: renamed from: Q3.a$b */
    /* JADX INFO: compiled from: Symbiote.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m19802d2 = {"LQ3/a$b;", "", "a", "b", "LQ3/a$b$a;", "LQ3/a$b$b;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: Q3.a$b$a */
        /* JADX INFO: compiled from: Symbiote.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, m19802d2 = {"LQ3/a$b$a;", "LQ3/a$b;", "Lkotlin/Function0;", "Lm6/E;", "a", "LB6/a;", "()LB6/a;", "payload", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final InterfaceC0107a<Unit> payload;

            /* JADX INFO: renamed from: a */
            public final InterfaceC0107a<Unit> m5403a() {
                return this.payload;
            }
        }

        /* JADX INFO: renamed from: Q3.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Symbiote.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LQ3/a$b$b;", "LQ3/a$b;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class C7714b implements b {

            /* JADX INFO: renamed from: a */
            public static final C7714b f4714a = new C7714b();
        }
    }

    /* JADX INFO: renamed from: Q3.a$c */
    /* JADX INFO: compiled from: Symbiote.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m19802d2 = {"LQ3/a$c;", "", "a", "b", "LQ3/a$c$a;", "LQ3/a$c$b;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface c {

        /* JADX INFO: renamed from: Q3.a$c$a */
        /* JADX INFO: compiled from: Symbiote.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, m19802d2 = {"LQ3/a$c$a;", "LQ3/a$c;", "Lkotlin/Function0;", "Lm6/E;", "a", "LB6/a;", "()LB6/a;", "payload", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final InterfaceC0107a<Unit> payload;

            /* JADX INFO: renamed from: a */
            public final InterfaceC0107a<Unit> m5404a() {
                return this.payload;
            }
        }

        /* JADX INFO: renamed from: Q3.a$c$b */
        /* JADX INFO: compiled from: Symbiote.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LQ3/a$c$b;", "LQ3/a$c;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b implements c {

            /* JADX INFO: renamed from: a */
            public static final b f4716a = new b();
        }
    }

    /* JADX INFO: renamed from: a */
    public Context mo5395a(SymbioticActivity activity, Context baseContext) {
        Intrinsics.m19859f(activity, "activity");
        Intrinsics.m19859f(baseContext, "baseContext");
        return baseContext;
    }

    /* JADX INFO: renamed from: b */
    public void mo5396b(SymbioticActivity activity, Intent intent) {
        Intrinsics.m19859f(activity, "activity");
    }

    /* JADX INFO: renamed from: c */
    public void m5397c(SymbioticActivity activity) {
        Intrinsics.m19859f(activity, "activity");
    }

    /* JADX INFO: renamed from: d */
    public a m5398d(SymbioticActivity activity) {
        Intrinsics.m19859f(activity, "activity");
        return a.b.f4712a;
    }

    /* JADX INFO: renamed from: e */
    public b mo5399e(SymbioticActivity activity, Bundle savedInstanceState) {
        Intrinsics.m19859f(activity, "activity");
        return b.C7714b.f4714a;
    }

    /* JADX INFO: renamed from: f */
    public c m5400f(SymbioticActivity activity, Bundle savedInstanceState) {
        Intrinsics.m19859f(activity, "activity");
        return c.b.f4716a;
    }

    /* JADX INFO: renamed from: g */
    public void mo5401g(SymbioticActivity activity) {
        Intrinsics.m19859f(activity, "activity");
    }
}
