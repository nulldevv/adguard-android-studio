package p195T4;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.CallSuper;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p334f7.Collections4;
import p334f7.Iterables2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T4.b, reason: use source file name */
/* JADX INFO: compiled from: SymbioteCommander.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0018\u0010\u0016J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b \u0010\u001fR(\u0010'\u001a\b\u0012\u0004\u0012\u00020!0\u000e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\f\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0005\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, m34209d2 = {"LT4/b;", "", "<init>", "()V", "LT4/f;", "configuration", "j", "(LT4/f;)LT4/b;", "LT4/d;", "activity", "Landroid/content/Context;", "newBase", "a", "(LT4/d;Landroid/content/Context;)Landroid/content/Context;", "", "LT4/a$a;", DateTokenConverter.CONVERTER_KEY, "(LT4/d;)Ljava/util/List;", "Landroid/os/Bundle;", "savedInstanceState", "LT4/a$c;", "f", "(LT4/d;Landroid/os/Bundle;)Ljava/util/List;", "LT4/a$b;", "e", "Landroid/content/Intent;", "intent", "Le7/E;", "b", "(LT4/d;Landroid/content/Intent;)V", "g", "(LT4/d;)V", "c", "LT4/a;", "Ljava/util/List;", "getSymbiotes", "()Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/List;)V", "symbiotes", "LT4/f;", "getConfiguration", "()LT4/f;", "h", "(LT4/f;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class SymbioteCommander2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public List<? extends Symbiote> symbiotes = Collections4.m28624m();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public SymbioticConfiguration2 configuration = new a();

    /* JADX INFO: renamed from: T4.b$a */
    /* JADX INFO: compiled from: SymbioteCommander.kt */
    @Metadata(m34208d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m34209d2 = {"T4/b$a", "LT4/f;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a implements SymbioticConfiguration2 {
    }

    /* JADX INFO: renamed from: a */
    public final Context m11497a(SymbioticActivity activity, Context newBase) {
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(newBase, "newBase");
        Iterator<T> it = this.symbiotes.iterator();
        while (it.hasNext()) {
            newBase = ((Symbiote) it.next()).mo1108a(activity, newBase);
            if (newBase == null) {
                return null;
            }
        }
        return newBase;
    }

    /* JADX INFO: renamed from: b */
    public final void m11498b(SymbioticActivity activity, Intent intent) {
        Intrinsics3.m34267g(activity, "activity");
        Iterator<T> it = this.symbiotes.iterator();
        while (it.hasNext()) {
            ((Symbiote) it.next()).mo1110b(activity, intent);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11499c(SymbioticActivity activity) {
        Intrinsics3.m34267g(activity, "activity");
        Iterator<T> it = this.symbiotes.iterator();
        while (it.hasNext()) {
            ((Symbiote) it.next()).m11491c(activity);
        }
    }

    /* JADX INFO: renamed from: d */
    public final List<Symbiote.a> m11500d(SymbioticActivity activity) {
        Intrinsics3.m34267g(activity, "activity");
        List<? extends Symbiote> list = this.symbiotes;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Symbiote) it.next()).m11492d(activity));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final List<Symbiote.b> m11501e(SymbioticActivity activity, Bundle savedInstanceState) {
        Intrinsics3.m34267g(activity, "activity");
        List<? extends Symbiote> list = this.symbiotes;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Symbiote) it.next()).mo1111e(activity, savedInstanceState));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final List<Symbiote.c> m11502f(SymbioticActivity activity, Bundle savedInstanceState) {
        Intrinsics3.m34267g(activity, "activity");
        List<? extends Symbiote> list = this.symbiotes;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Symbiote) it.next()).m11493f(activity, savedInstanceState));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final void m11503g(SymbioticActivity activity) {
        Intrinsics3.m34267g(activity, "activity");
        Iterator<T> it = this.symbiotes.iterator();
        while (it.hasNext()) {
            ((Symbiote) it.next()).mo1109g(activity);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m11504h(SymbioticConfiguration2 symbioticConfiguration2) {
        Intrinsics3.m34267g(symbioticConfiguration2, "<set-?>");
        this.configuration = symbioticConfiguration2;
    }

    /* JADX INFO: renamed from: i */
    public final void m11505i(List<? extends Symbiote> list) {
        Intrinsics3.m34267g(list, "<set-?>");
        this.symbiotes = list;
    }

    @CallSuper
    /* JADX INFO: renamed from: j */
    public SymbioteCommander2 mo1112j(SymbioticConfiguration2 configuration) {
        Intrinsics3.m34267g(configuration, "configuration");
        this.configuration = configuration;
        return this;
    }
}
