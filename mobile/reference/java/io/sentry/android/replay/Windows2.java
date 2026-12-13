package io.sentry.android.replay;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.replay.m, reason: use source file name */
/* JADX INFO: compiled from: Windows.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR$\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"Lio/sentry/android/replay/m;", "", "<init>", "()V", DateTokenConverter.CONVERTER_KEY, "()Lio/sentry/android/replay/m;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lio/sentry/android/replay/d;", "b", "Ljava/util/concurrent/CopyOnWriteArrayList;", "c", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "listeners", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "delegatingViewList", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Windows2 {

    /* JADX INFO: renamed from: a */
    public static final Windows2 f34975a = new Windows2();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final CopyOnWriteArrayList<Windows> listeners = new c();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final ArrayList<View> delegatingViewList = new a();

    /* JADX INFO: renamed from: io.sentry.android.replay.m$a */
    /* JADX INFO: compiled from: Windows.kt */
    @Metadata(m34208d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"io/sentry/android/replay/m$a", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "", "elements", "", "addAll", "(Ljava/util/Collection;)Z", "element", "a", "(Landroid/view/View;)Z", "", "index", "j", "(I)Landroid/view/View;", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class a extends ArrayList<View> {
        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(View element) {
            Intrinsics3.m34267g(element, "element");
            Iterator<T> it = Windows2.f34975a.m31346c().iterator();
            while (it.hasNext()) {
                ((Windows) it.next()).mo31308f(element, true);
            }
            return super.add(element);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection<? extends View> elements) {
            Intrinsics3.m34267g(elements, "elements");
            for (Windows windows : Windows2.f34975a.m31346c()) {
                Iterator<T> it = elements.iterator();
                while (it.hasNext()) {
                    windows.mo31308f((View) it.next(), true);
                }
            }
            return super.addAll(elements);
        }

        /* JADX INFO: renamed from: b */
        public /* bridge */ boolean m31349b(View view) {
            return super.contains(view);
        }

        /* JADX INFO: renamed from: c */
        public /* bridge */ int m31350c() {
            return super.size();
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof View) {
                return m31349b((View) obj);
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public /* bridge */ int m31351d(View view) {
            return super.indexOf(view);
        }

        /* JADX INFO: renamed from: e */
        public /* bridge */ int m31352e(View view) {
            return super.lastIndexOf(view);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final /* bridge */ View remove(int i10) {
            return m31355j(i10);
        }

        /* JADX INFO: renamed from: h */
        public /* bridge */ boolean m31354h(View view) {
            return super.remove(view);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof View) {
                return m31351d((View) obj);
            }
            return -1;
        }

        /* JADX INFO: renamed from: j */
        public View m31355j(int index) {
            Object objRemove = super.remove(index);
            Intrinsics3.m34266f(objRemove, "super.removeAt(index)");
            View view = (View) objRemove;
            Iterator<T> it = Windows2.f34975a.m31346c().iterator();
            while (it.hasNext()) {
                ((Windows) it.next()).mo31308f(view, false);
            }
            return view;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof View) {
                return m31352e((View) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ int size() {
            return m31350c();
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean remove(Object obj) {
            if (obj instanceof View) {
                return m31354h((View) obj);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.m$b */
    /* JADX INFO: compiled from: Windows.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "mViews", "a", "(Ljava/util/ArrayList;)Ljava/util/ArrayList;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class b extends Lambda implements Function1<ArrayList<View>, ArrayList<View>> {

        /* JADX INFO: renamed from: e */
        public static final b f34978e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrayList<View> invoke(ArrayList<View> mViews) {
            Intrinsics3.m34267g(mViews, "mViews");
            ArrayList<View> arrayList = Windows2.delegatingViewList;
            arrayList.addAll(mViews);
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.m$c */
    /* JADX INFO: compiled from: Windows.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"io/sentry/android/replay/m$c", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lio/sentry/android/replay/d;", "element", "", "a", "(Lio/sentry/android/replay/d;)Z", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class c extends CopyOnWriteArrayList<Windows> {
        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Windows element) {
            for (View view : Windows2.delegatingViewList) {
                if (element != null) {
                    element.mo31308f(view, true);
                }
            }
            return super.add(element);
        }

        /* JADX INFO: renamed from: b */
        public /* bridge */ boolean m31358b(Windows windows) {
            return super.contains(windows);
        }

        /* JADX INFO: renamed from: c */
        public /* bridge */ int m31359c() {
            return super.size();
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null || (obj instanceof Windows)) {
                return m31358b((Windows) obj);
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public /* bridge */ int m31360d(Windows windows) {
            return super.indexOf(windows);
        }

        /* JADX INFO: renamed from: e */
        public /* bridge */ int m31361e(Windows windows) {
            return super.lastIndexOf(windows);
        }

        /* JADX INFO: renamed from: g */
        public /* bridge */ boolean m31362g(Windows windows) {
            return super.remove(windows);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj == null || (obj instanceof Windows)) {
                return m31360d((Windows) obj);
            }
            return -1;
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj == null || (obj instanceof Windows)) {
                return m31361e((Windows) obj);
            }
            return -1;
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public final /* bridge */ boolean remove(Object obj) {
            if (obj == null || (obj instanceof Windows)) {
                return m31362g((Windows) obj);
            }
            return false;
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return m31359c();
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m31345e() {
        Windows3.f35022a.m31405e(b.f34978e);
    }

    /* JADX INFO: renamed from: c */
    public final CopyOnWriteArrayList<Windows> m31346c() {
        return listeners;
    }

    /* JADX INFO: renamed from: d */
    public final Windows2 m31347d() {
        new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new Runnable() { // from class: io.sentry.android.replay.l
            @Override // java.lang.Runnable
            public final void run() {
                Windows2.m31345e();
            }
        });
        return this;
    }
}
