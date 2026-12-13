package p148Q3;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.CallSuper;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p386n6.Collections5;
import p386n6.Iterables2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q3.b, reason: use source file name */
/* JADX INFO: compiled from: SymbioteCommander.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0018\u0010\u0016J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b \u0010\u001fR(\u0010'\u001a\b\u0012\u0004\u0012\u00020!0\u000e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\f\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0005\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, m19802d2 = {"LQ3/b;", "", "<init>", "()V", "LQ3/f;", "configuration", "j", "(LQ3/f;)LQ3/b;", "LQ3/d;", "activity", "Landroid/content/Context;", "newBase", "a", "(LQ3/d;Landroid/content/Context;)Landroid/content/Context;", "", "LQ3/a$a;", DateTokenConverter.CONVERTER_KEY, "(LQ3/d;)Ljava/util/List;", "Landroid/os/Bundle;", "savedInstanceState", "LQ3/a$c;", "f", "(LQ3/d;Landroid/os/Bundle;)Ljava/util/List;", "LQ3/a$b;", "e", "Landroid/content/Intent;", "intent", "Lm6/E;", "b", "(LQ3/d;Landroid/content/Intent;)V", "g", "(LQ3/d;)V", "c", "LQ3/a;", "Ljava/util/List;", "getSymbiotes", "()Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/List;)V", "symbiotes", "LQ3/f;", "getConfiguration", "()LQ3/f;", "h", "(LQ3/f;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class SymbioteCommander {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public List<? extends Symbiote> symbiotes = Collections5.m22325m();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public SymbioticConfiguration configuration = new a();

    /* JADX INFO: renamed from: Q3.b$a */
    /* JADX INFO: compiled from: SymbioteCommander.kt */
    @Metadata(m19801d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m19802d2 = {"Q3/b$a", "LQ3/f;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a implements SymbioticConfiguration {
    }

    /* JADX INFO: renamed from: a */
    public final Context m5405a(SymbioticActivity activity, Context newBase) {
        Intrinsics.m19859f(activity, "activity");
        Intrinsics.m19859f(newBase, "newBase");
        Iterator<T> it = this.symbiotes.iterator();
        while (it.hasNext()) {
            newBase = ((Symbiote) it.next()).mo5395a(activity, newBase);
            if (newBase == null) {
                return null;
            }
        }
        return newBase;
    }

    /* JADX INFO: renamed from: b */
    public final void m5406b(SymbioticActivity activity, Intent intent) {
        Intrinsics.m19859f(activity, "activity");
        Iterator<T> it = this.symbiotes.iterator();
        while (it.hasNext()) {
            ((Symbiote) it.next()).mo5396b(activity, intent);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5407c(SymbioticActivity activity) {
        Intrinsics.m19859f(activity, "activity");
        Iterator<T> it = this.symbiotes.iterator();
        while (it.hasNext()) {
            ((Symbiote) it.next()).m5397c(activity);
        }
    }

    /* JADX INFO: renamed from: d */
    public final List<Symbiote.a> m5408d(SymbioticActivity activity) {
        Intrinsics.m19859f(activity, "activity");
        List<? extends Symbiote> list = this.symbiotes;
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Symbiote) it.next()).m5398d(activity));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final List<Symbiote.b> m5409e(SymbioticActivity activity, Bundle savedInstanceState) {
        Intrinsics.m19859f(activity, "activity");
        List<? extends Symbiote> list = this.symbiotes;
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Symbiote) it.next()).mo5399e(activity, savedInstanceState));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final List<Symbiote.c> m5410f(SymbioticActivity activity, Bundle savedInstanceState) {
        Intrinsics.m19859f(activity, "activity");
        List<? extends Symbiote> list = this.symbiotes;
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Symbiote) it.next()).m5400f(activity, savedInstanceState));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final void m5411g(SymbioticActivity activity) {
        Intrinsics.m19859f(activity, "activity");
        Iterator<T> it = this.symbiotes.iterator();
        while (it.hasNext()) {
            ((Symbiote) it.next()).mo5401g(activity);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m5412h(SymbioticConfiguration symbioticConfiguration) {
        Intrinsics.m19859f(symbioticConfiguration, "<set-?>");
        this.configuration = symbioticConfiguration;
    }

    /* JADX INFO: renamed from: i */
    public final void m5413i(List<? extends Symbiote> list) {
        Intrinsics.m19859f(list, "<set-?>");
        this.symbiotes = list;
    }

    @CallSuper
    /* JADX INFO: renamed from: j */
    public SymbioteCommander mo5414j(SymbioticConfiguration configuration) {
        Intrinsics.m19859f(configuration, "configuration");
        this.configuration = configuration;
        return this;
    }
}
