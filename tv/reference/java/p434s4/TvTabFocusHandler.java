package p434s4;

import android.view.View;
import androidx.core.view.ViewGroup2;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.view.p277tv.TvFocusDistributingLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p188U7._Sequences;
import p376m6.Unit;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.j, reason: use source file name */
/* JADX INFO: compiled from: TvTabFocusHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\rJ!\u0010\u0012\u001a\u00020\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u001c\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\u001bR.\u0010$\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R<\u0010(\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u00100%j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u0010`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001d0)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, m19802d2 = {"Ls4/j;", "", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout;", "viewGroup", "<init>", "(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout;)V", "", "h", "()Z", "", "index", "Lm6/E;", IntegerTokenConverter.CONVERTER_KEY, "(I)V", "destinationId", "j", "Lkotlin/Function1;", "listener", "b", "(Lkotlin/jvm/functions/Function1;)V", "f", "()V", "a", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout;", "Z", "c", "k", "(Z)V", "hasFocus", "Landroid/view/View;", "value", "Landroid/view/View;", DateTokenConverter.CONVERTER_KEY, "()Landroid/view/View;", "l", "(Landroid/view/View;)V", "selectedDestination", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "destinationChangedListeners", "", "e", "()Ljava/util/List;", "tabs", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvTabFocusHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final TvFocusDistributingLayout viewGroup;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean hasFocus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public View selectedDestination;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ArrayList<Function1<Integer, Unit>> destinationChangedListeners;

    public TvTabFocusHandler(TvFocusDistributingLayout viewGroup) {
        Intrinsics.m19859f(viewGroup, "viewGroup");
        this.viewGroup = viewGroup;
        this.selectedDestination = (View) _Collections.m21925o0(m23884e());
        this.destinationChangedListeners = new ArrayList<>();
        viewGroup.setTabFocusHandler(this);
        m23885f();
    }

    /* JADX INFO: renamed from: g */
    public static final void m23880g(TvTabFocusHandler this$0, View view, boolean z9) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.hasFocus = z9;
        this$0.m23890l(view);
    }

    /* JADX INFO: renamed from: b */
    public final void m23881b(Function1<? super Integer, Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        this.destinationChangedListeners.add(listener);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getHasFocus() {
        return this.hasFocus;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final View getSelectedDestination() {
        return this.selectedDestination;
    }

    /* JADX INFO: renamed from: e */
    public final List<View> m23884e() {
        return _Sequences.m6910E(ViewGroup2.getChildren(this.viewGroup));
    }

    /* JADX INFO: renamed from: f */
    public final void m23885f() {
        for (View view : m23884e()) {
            view.setOnFocusChangeListener(null);
            view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: s4.i
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z9) {
                    TvTabFocusHandler.m23880g(this.f20214e, view2, z9);
                }
            });
        }
        if (this.selectedDestination == null) {
            m23890l((View) _Collections.m21925o0(m23884e()));
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m23886h() {
        if (Intrinsics.m19854a(this.selectedDestination, _Collections.m21925o0(m23884e()))) {
            return false;
        }
        m23890l((View) _Collections.m21925o0(m23884e()));
        View view = this.selectedDestination;
        if (view == null) {
            return true;
        }
        view.requestFocus();
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m23887i(int index) {
        if (index < 0 || index >= m23884e().size()) {
            m23886h();
            return;
        }
        m23890l(m23884e().get(index));
        View view = this.selectedDestination;
        if (view != null) {
            view.requestFocus();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m23888j(int destinationId) {
        Object next;
        Iterator<T> it = m23884e().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((View) next).getId() != destinationId);
        View view = (View) next;
        if (view == null) {
            return;
        }
        m23890l(view);
        View view2 = this.selectedDestination;
        if (view2 != null) {
            view2.requestFocus();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m23889k(boolean z9) {
        this.hasFocus = z9;
    }

    /* JADX INFO: renamed from: l */
    public final void m23890l(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        View view2 = this.selectedDestination;
        if (!Intrinsics.m19854a(numValueOf, view2 != null ? Integer.valueOf(view2.getId()) : null)) {
            if ((view != null ? Integer.valueOf(view.getId()) : null) != null) {
                Iterator<T> it = this.destinationChangedListeners.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(Integer.valueOf(view.getId()));
                }
            }
        }
        View view3 = this.selectedDestination;
        if (view3 != null) {
            view3.setSelected(false);
        }
        this.selectedDestination = view;
        if (view == null) {
            return;
        }
        view.setSelected(true);
    }
}
