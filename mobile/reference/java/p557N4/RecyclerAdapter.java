package p557N4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p129M8.Sequence2;
import p129M8._Sequences;
import p145O4.RecyclerDataManager;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.PrimitiveIterators;
import p334f7._Collections;
import p407m3.SerialWorkExecutor;
import p407m3.SerialWorkExecutor2;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p552z7.PrimitiveRanges2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: N4.P, reason: use source file name */
/* JADX INFO: compiled from: RecyclerAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¡\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001I\u0018\u0000 32\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004@BCFBU\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0018\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00070\u000e¢\u0006\u0004\b\u0010\u0010\u0011BC\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 J-\u0010%\u001a\u00020\u00072\u0012\u0010\"\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J#\u0010%\u001a\u00020\u00072\u0012\u0010\"\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0018\u00010!H\u0016¢\u0006\u0004\b%\u0010'J3\u0010+\u001a\u00020\u00072\u0010\u0010)\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020(2\u0010\u0010*\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020(H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\u00072\u0010\u0010-\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020!¢\u0006\u0004\b.\u0010'J\u0017\u00101\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0015H\u0000¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0007H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u0015*\u0006\u0012\u0002\b\u00030\u0002H\u0002¢\u0006\u0004\b7\u00108J+\u00109\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0018\u00010!*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0018\u00010!H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010<\u001a\u00020\u0007*\u00020\u00032\n\u0010;\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0002¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010AR&\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u00060ER\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010JR\u0017\u0010O\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b<\u0010L\u001a\u0004\bM\u0010NR\u001b\u0010T\u001a\u00060PR\u00020\u00008\u0006¢\u0006\f\n\u0004\b1\u0010Q\u001a\u0004\bR\u0010SR0\u0010X\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150Uj\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015`V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010WR\u0016\u0010[\u001a\u0004\u0018\u00010Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010ZR\u0014\u0010_\u001a\u00020\\8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^¨\u0006`"}, m34209d2 = {"LN4/P;", "Landroidx/recyclerview/widget/ListAdapter;", "LN4/S;", "LN4/e0;", "LO4/c;", "recyclerDataManager", "Lkotlin/Function0;", "Le7/E;", "updateDividers", "LM8/h;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getViewHoldersToRebind", "", "addAnchor", "Lkotlin/Function1;", "runOnMain", "<init>", "(LO4/c;Lt7/a;Lt7/a;ZLkotlin/jvm/functions/Function1;)V", "Lm3/L;", "main", "(LO4/c;Lt7/a;Lt7/a;ZLm3/L;)V", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "n", "(Landroid/view/ViewGroup;I)LN4/e0;", "holder", "m", "(LN4/e0;I)V", "", "list", "Ljava/lang/Runnable;", "commitCallback", "submitList", "(Ljava/util/List;Ljava/lang/Runnable;)V", "(Ljava/util/List;)V", "", "previousList", "currentList", "onCurrentListChanged", "(Ljava/util/List;Ljava/util/List;)V", "entities", "q", "", "query", "h", "(Ljava/lang/CharSequence;)V", "k", "()I", "o", "()V", "p", "(LN4/S;)I", "f", "(Ljava/util/List;)Ljava/util/List;", "entity", "g", "(LN4/e0;LN4/S;)V", "a", "LO4/c;", "b", "Lt7/a;", "c", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "LN4/P$e;", "e", "LN4/P$e;", "filter", "N4/P$c$a", "LN4/P$c$a;", "entitiesDiffer", "Z", "j", "()Z", "hasAnchor", "LN4/P$d;", "LN4/P$d;", IntegerTokenConverter.CONVERTER_KEY, "()LN4/P$d;", "assistant", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "entityTypes", "LN4/b;", "LN4/b;", "anchorEntity", "", "l", "()Ljava/lang/String;", "typesKeys", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RecyclerAdapter extends ListAdapter<AbstractC1350S<?>, UniversalViewHolder> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l */
    public static final AsyncLoggerDecorator f7440l = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(RecyclerAdapter.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final RecyclerDataManager recyclerDataManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC10177a<Unit> updateDividers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC10177a<Sequence2<RecyclerView.ViewHolder>> getViewHoldersToRebind;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<InterfaceC10177a<Unit>, Unit> runOnMain;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final e filter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Companion.a entitiesDiffer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean hasAnchor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final d assistant;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final HashMap<Integer, Integer> entityTypes;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final C1360b anchorEntity;

    /* JADX INFO: renamed from: N4.P$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "it", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Function0 extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SerialWorkExecutor f7451e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Function0(SerialWorkExecutor serialWorkExecutor) {
            super(1);
            this.f7451e = serialWorkExecutor;
        }

        /* JADX INFO: renamed from: a */
        public final void m8627a(InterfaceC10177a<Unit> it) {
            Intrinsics3.m34267g(it, "it");
            SerialWorkExecutor2.m34952a(this.f7451e, it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m8627a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N4.P$b */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b\u0096\u0004\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u00020\u00042\n\u0010\r\u001a\u00060\u000bR\u00020\f2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u00020\u00042\n\u0010\r\u001a\u00060\u000bR\u00020\f2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ%\u0010\u0011\u001a\u00020\u00042\n\u0010\r\u001a\u00060\u000bR\u00020\f2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007¢\u0006\u0004\b\u0011\u0010\u000fJ+\u0010\u0014\u001a\u00020\u00042\n\u0010\r\u001a\u00060\u000bR\u00020\f2\u0010\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00042\n\u0010\r\u001a\u00060\u000bR\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00042\n\u0010\r\u001a\u00060\u000bR\u00020\f¢\u0006\u0004\b\u0018\u0010\u0017J!\u0010\u001b\u001a\u00020\u00042\n\u0010\r\u001a\u00060\u000bR\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001e\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u001d\u001a\u00020\u0019H\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010 \u001a\u00020\u00042\u0010\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00122\u0006\u0010\u001d\u001a\u00020\u0019H\u0004¢\u0006\u0004\b \u0010!J#\u0010\"\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u001d\u001a\u00020\u0019H\u0004¢\u0006\u0004\b\"\u0010\u001fJ\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\u0019H\u0004¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\u0019H\u0004¢\u0006\u0004\b'\u0010&J\u001f\u0010(\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0004¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u0019H\u0002¢\u0006\u0004\b*\u0010+J%\u0010,\u001a\u00020\u0019*\u00020\u00192\u0010\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0012H\u0002¢\u0006\u0004\b,\u0010-¨\u0006."}, m34209d2 = {"LN4/P$b;", "", "<init>", "(LN4/P;)V", "Le7/E;", "q", "()V", "LN4/S;", "entity", "f", "(LN4/S;)V", "LN4/e0$a;", "LN4/e0;", "holderAssistant", "c", "(LN4/e0$a;LN4/S;)V", "e", "p", "", "entities", DateTokenConverter.CONVERTER_KEY, "(LN4/e0$a;Ljava/util/List;)V", "l", "(LN4/e0$a;)V", "n", "", "count", "m", "(LN4/e0$a;I)V", "position", "a", "(LN4/S;I)V", "b", "(Ljava/util/List;I)V", "o", "positionInShownEntities", "LN4/I;", "g", "(I)LN4/I;", "j", "k", "(II)V", "h", "(I)LN4/S;", IntegerTokenConverter.CONVERTER_KEY, "(ILjava/util/List;)I", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public class b {

        /* JADX INFO: renamed from: N4.P$b$a */
        /* JADX INFO: compiled from: RecyclerAdapter.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RecyclerAdapter f7453e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RecyclerAdapter recyclerAdapter) {
                super(0);
                this.f7453e = recyclerAdapter;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                RecyclerAdapter recyclerAdapter = this.f7453e;
                recyclerAdapter.notifyItemRangeChanged(0, recyclerAdapter.getCurrentList().size());
            }
        }

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final void m8628a(AbstractC1350S<?> entity, int position) {
            Intrinsics3.m34267g(entity, "entity");
            RecyclerAdapter.this.recyclerDataManager.m9203d(entity, m8635h(position));
            RecyclerAdapter recyclerAdapter = RecyclerAdapter.this;
            recyclerAdapter.m8626q(recyclerAdapter.recyclerDataManager.m9207h());
        }

        /* JADX INFO: renamed from: b */
        public final void m8629b(List<? extends AbstractC1350S<?>> entities, int position) {
            Intrinsics3.m34267g(entities, "entities");
            RecyclerAdapter.this.recyclerDataManager.m9201b(entities, m8635h(position));
            RecyclerAdapter recyclerAdapter = RecyclerAdapter.this;
            recyclerAdapter.m8626q(recyclerAdapter.recyclerDataManager.m9207h());
        }

        /* JADX INFO: renamed from: c */
        public final void m8630c(UniversalViewHolder.a holderAssistant, AbstractC1350S<?> entity) {
            Intrinsics3.m34267g(holderAssistant, "holderAssistant");
            Intrinsics3.m34267g(entity, "entity");
            m8628a(entity, holderAssistant.m8777a());
        }

        /* JADX INFO: renamed from: d */
        public final void m8631d(UniversalViewHolder.a holderAssistant, List<? extends AbstractC1350S<?>> entities) {
            Intrinsics3.m34267g(holderAssistant, "holderAssistant");
            Intrinsics3.m34267g(entities, "entities");
            m8629b(entities, holderAssistant.m8777a());
        }

        /* JADX INFO: renamed from: e */
        public final void m8632e(UniversalViewHolder.a holderAssistant, AbstractC1350S<?> entity) {
            Intrinsics3.m34267g(holderAssistant, "holderAssistant");
            Intrinsics3.m34267g(entity, "entity");
            m8628a(entity, holderAssistant.m8777a() - 1);
        }

        /* JADX INFO: renamed from: f */
        public final void m8633f(AbstractC1350S<?> entity) {
            Intrinsics3.m34267g(entity, "entity");
            m8628a(entity, Integer.MAX_VALUE);
        }

        /* JADX INFO: renamed from: g */
        public final EntityPositionInfo m8634g(int positionInShownEntities) {
            int iM9208i;
            AbstractC1350S<?> abstractC1350SM8635h = m8635h(positionInShownEntities);
            if (abstractC1350SM8635h == null || (iM9208i = RecyclerAdapter.this.recyclerDataManager.m9208i(abstractC1350SM8635h)) == -1) {
                return null;
            }
            RecyclerAdapter recyclerAdapter = RecyclerAdapter.this;
            recyclerAdapter.m8626q(recyclerAdapter.recyclerDataManager.m9207h());
            return new EntityPositionInfo(abstractC1350SM8635h, iM9208i);
        }

        /* JADX INFO: renamed from: h */
        public final AbstractC1350S<?> m8635h(int position) {
            List<AbstractC1350S<?>> currentList = RecyclerAdapter.this.getCurrentList();
            Intrinsics3.m34266f(currentList, "getCurrentList(...)");
            List<AbstractC1350S<?>> currentList2 = RecyclerAdapter.this.getCurrentList();
            Intrinsics3.m34266f(currentList2, "getCurrentList(...)");
            return (AbstractC1350S) _Collections.m28217o0(currentList, m8636i(position, currentList2));
        }

        /* JADX INFO: renamed from: i */
        public final int m8636i(int i10, List<? extends AbstractC1350S<?>> list) {
            if (i10 >= list.size()) {
                return Collections4.m28626o(list);
            }
            if (i10 < 0) {
                return -1;
            }
            return i10;
        }

        /* JADX INFO: renamed from: j */
        public final EntityPositionInfo m8637j(int positionInShownEntities) {
            int iM9210k;
            AbstractC1350S<?> abstractC1350SM8635h = m8635h(positionInShownEntities);
            if (abstractC1350SM8635h == null || (iM9210k = RecyclerAdapter.this.recyclerDataManager.m9210k(abstractC1350SM8635h)) == -1) {
                return null;
            }
            RecyclerAdapter recyclerAdapter = RecyclerAdapter.this;
            recyclerAdapter.m8626q(recyclerAdapter.recyclerDataManager.m9207h());
            return new EntityPositionInfo(abstractC1350SM8635h, iM9210k);
        }

        /* JADX INFO: renamed from: k */
        public final void m8638k(int positionInShownEntities, int count) {
            PrimitiveRanges2 primitiveRanges2M40833q = _Ranges.m40833q(0, count);
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = primitiveRanges2M40833q.iterator();
            while (it.hasNext()) {
                AbstractC1350S<?> abstractC1350SM8635h = m8635h(((PrimitiveIterators) it).nextInt() + positionInShownEntities);
                if (abstractC1350SM8635h != null) {
                    arrayList.add(abstractC1350SM8635h);
                }
            }
            if (RecyclerAdapter.this.recyclerDataManager.m9209j(arrayList)) {
                RecyclerAdapter recyclerAdapter = RecyclerAdapter.this;
                recyclerAdapter.m8626q(recyclerAdapter.recyclerDataManager.m9207h());
            }
        }

        /* JADX INFO: renamed from: l */
        public final void m8639l(UniversalViewHolder.a holderAssistant) {
            Intrinsics3.m34267g(holderAssistant, "holderAssistant");
            m8637j(holderAssistant.m8777a());
        }

        /* JADX INFO: renamed from: m */
        public final void m8640m(UniversalViewHolder.a holderAssistant, int count) {
            Intrinsics3.m34267g(holderAssistant, "holderAssistant");
            m8638k(holderAssistant.m8777a() + 1, count);
        }

        /* JADX INFO: renamed from: n */
        public final void m8641n(UniversalViewHolder.a holderAssistant) {
            Intrinsics3.m34267g(holderAssistant, "holderAssistant");
            m8637j(holderAssistant.m8777a() - 1);
        }

        /* JADX INFO: renamed from: o */
        public final void m8642o(AbstractC1350S<?> entity, int position) {
            Intrinsics3.m34267g(entity, "entity");
            AbstractC1350S<?> abstractC1350SM8635h = m8635h(position);
            if (abstractC1350SM8635h == null) {
                return;
            }
            RecyclerAdapter.this.recyclerDataManager.m9211l(entity, abstractC1350SM8635h);
            RecyclerAdapter recyclerAdapter = RecyclerAdapter.this;
            recyclerAdapter.m8626q(recyclerAdapter.recyclerDataManager.m9207h());
        }

        /* JADX INFO: renamed from: p */
        public final void m8643p(UniversalViewHolder.a holderAssistant, AbstractC1350S<?> entity) {
            Intrinsics3.m34267g(holderAssistant, "holderAssistant");
            Intrinsics3.m34267g(entity, "entity");
            m8642o(entity, holderAssistant.m8777a() - 1);
        }

        /* JADX INFO: renamed from: q */
        public final void m8644q() {
            RecyclerAdapter.this.runOnMain.invoke(new a(RecyclerAdapter.this));
        }
    }

    /* JADX INFO: renamed from: N4.P$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m34208d1 = {"\u0000\u001b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LN4/P$c;", "", "<init>", "()V", "N4/P$c$a", "b", "()LN4/P$c$a;", "LC3/a;", "LOG", "LC3/a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: N4.P$c$a */
        /* JADX INFO: compiled from: RecyclerAdapter.kt */
        @Metadata(m34208d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001J'\u0010\u0006\u001a\u00020\u00052\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\b\u001a\u00020\u00052\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, m34209d2 = {"N4/P$c$a", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "LN4/S;", "oldItem", "newItem", "", "b", "(LN4/S;LN4/S;)Z", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends DiffUtil.ItemCallback<AbstractC1350S<?>> {
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean areContentsTheSame(AbstractC1350S<?> oldItem, AbstractC1350S<?> newItem) {
                Function1<T, Boolean> function1M8659c;
                Intrinsics3.m34267g(oldItem, "oldItem");
                Intrinsics3.m34267g(newItem, "newItem");
                Companion unused = RecyclerAdapter.INSTANCE;
                try {
                    if (oldItem.m8659c() == null || newItem == null || (function1M8659c = oldItem.m8659c()) == 0) {
                        return true;
                    }
                    return function1M8659c.invoke(newItem).booleanValue();
                } catch (Throwable unused2) {
                    return true;
                }
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002b A[PHI: r2
  0x002b: PHI (r2v2 'oldItem' java.lang.Object) = (r2v1 'oldItem' ??), (r2v0 'oldItem' N4.S<?>), (r2v0 'oldItem' N4.S<?>) binds: [B:13:0x002b, B:4:0x0011, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
            /* JADX WARN: Type inference failed for: r2v7 */
            /* JADX WARN: Type inference failed for: r2v8 */
            /* JADX WARN: Type inference failed for: r2v9 */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002b -> B:14:0x002f). Please report as a decompilation issue!!! */
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public boolean areItemsTheSame(AbstractC1350S<?> oldItem, AbstractC1350S<?> newItem) {
                Intrinsics3.m34267g(oldItem, "oldItem");
                Intrinsics3.m34267g(newItem, "newItem");
                Companion unused = RecyclerAdapter.INSTANCE;
                try {
                    if (oldItem.m8660d() == null) {
                        oldItem = Intrinsics3.m34262b(oldItem, newItem);
                    } else if (newItem == null) {
                        oldItem = Intrinsics3.m34262b(oldItem, newItem);
                    } else {
                        Function1 function1M8660d = oldItem.m8660d();
                        if (function1M8660d != null) {
                            oldItem = ((Boolean) function1M8660d.invoke(newItem)).booleanValue();
                        } else {
                            oldItem = Intrinsics3.m34262b(oldItem, newItem);
                        }
                    }
                } catch (Throwable unused2) {
                }
                return oldItem;
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final a m8646b() {
            return new a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: N4.P$d */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u0004\u0018\u00010\u00052\n\u0010\f\u001a\u00060\nR\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\u0010\f\u001a\u00060\nR\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u001b\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"LN4/P$d;", "LN4/P$b;", "LN4/P;", "<init>", "(LN4/P;)V", "LN4/I;", "entityPositionInfo", "Le7/E;", "r", "(LN4/I;)V", "LN4/e0$a;", "LN4/e0;", "holderAssistant", "u", "(LN4/e0$a;)LN4/I;", "s", "", "position", "LN4/S;", "t", "(I)LN4/S;", "v", "(I)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class d extends b {
        public d() {
            super();
        }

        /* JADX INFO: renamed from: r */
        public final void m8649r(EntityPositionInfo entityPositionInfo) {
            Intrinsics3.m34267g(entityPositionInfo, "entityPositionInfo");
            RecyclerAdapter.this.recyclerDataManager.m9202c(entityPositionInfo.m8579a(), entityPositionInfo.getEntityPosition());
            RecyclerAdapter recyclerAdapter = RecyclerAdapter.this;
            recyclerAdapter.m8626q(recyclerAdapter.recyclerDataManager.m9207h());
        }

        /* JADX INFO: renamed from: s */
        public final EntityPositionInfo m8650s(UniversalViewHolder.a holderAssistant) {
            Intrinsics3.m34267g(holderAssistant, "holderAssistant");
            return m8634g(holderAssistant.m8777a());
        }

        /* JADX INFO: renamed from: t */
        public final AbstractC1350S<?> m8651t(int position) {
            List<AbstractC1350S<?>> currentList = RecyclerAdapter.this.getCurrentList();
            Intrinsics3.m34266f(currentList, "getCurrentList(...)");
            return (AbstractC1350S) _Collections.m28217o0(currentList, position);
        }

        /* JADX INFO: renamed from: u */
        public final EntityPositionInfo m8652u(UniversalViewHolder.a holderAssistant) {
            Intrinsics3.m34267g(holderAssistant, "holderAssistant");
            return m8637j(holderAssistant.m8777a());
        }

        /* JADX INFO: renamed from: v */
        public final void m8653v(int position) {
            RecyclerAdapter.this.notifyItemChanged(position);
        }
    }

    /* JADX INFO: renamed from: N4.P$e */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LN4/P$e;", "Landroid/widget/Filter;", "<init>", "(LN4/P;)V", "", "constraint", "Landroid/widget/Filter$FilterResults;", "performFiltering", "(Ljava/lang/CharSequence;)Landroid/widget/Filter$FilterResults;", "results", "Le7/E;", "publishResults", "(Ljava/lang/CharSequence;Landroid/widget/Filter$FilterResults;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class e extends Filter {
        public e() {
        }

        @Override // android.widget.Filter
        public Filter.FilterResults performFiltering(CharSequence constraint) {
            List<AbstractC1350S<?>> listM9207h = RecyclerAdapter.this.recyclerDataManager.m9207h();
            Filter.FilterResults filterResults = new Filter.FilterResults();
            filterResults.values = listM9207h;
            filterResults.count = listM9207h.size();
            return filterResults;
        }

        @Override // android.widget.Filter
        public void publishResults(CharSequence constraint, Filter.FilterResults results) {
            Object obj = results != null ? results.values : null;
            List<? extends AbstractC1350S<?>> list = obj instanceof List ? (List) obj : null;
            if (list != null) {
                RecyclerAdapter.this.m8626q(list);
            }
        }
    }

    /* JADX INFO: renamed from: N4.P$f */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class f extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CharSequence f7456e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(CharSequence charSequence) {
            super(0);
            this.f7456e = charSequence;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Request 'filter' received, the query: '" + ((Object) this.f7456e) + "'";
        }
    }

    /* JADX INFO: renamed from: N4.P$g */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"N4/P$g", "Landroidx/core/view/AccessibilityDelegateCompat;", "Landroid/view/View;", "host", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "info", "Le7/E;", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class g extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC1350S<?> f7457a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RecyclerAdapter f7458b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ UniversalViewHolder f7459c;

        public g(AbstractC1350S<?> abstractC1350S, RecyclerAdapter recyclerAdapter, UniversalViewHolder universalViewHolder) {
            this.f7457a = abstractC1350S;
            this.f7458b = recyclerAdapter;
            this.f7459c = universalViewHolder;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            if (!this.f7457a.getIsVisibleForTalkBack()) {
                info.setCollectionItemInfo(null);
                return;
            }
            AccessibilityNodeInfoCompat.CollectionItemInfoCompat collectionItemInfo = info.getCollectionItemInfo();
            if (collectionItemInfo != null) {
                List<AbstractC1350S<?>> listSubList = this.f7458b.getCurrentList().subList(0, this.f7459c.getAdapterPosition());
                ArrayList arrayList = new ArrayList();
                for (Object obj : listSubList) {
                    if (((AbstractC1350S) obj).getIsVisibleForTalkBack()) {
                        arrayList.add(obj);
                    }
                }
                info.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(arrayList.size(), collectionItemInfo.getRowSpan(), collectionItemInfo.getColumnIndex(), collectionItemInfo.getColumnSpan(), info.isHeading(), collectionItemInfo.isSelected()));
            }
        }
    }

    /* JADX INFO: renamed from: N4.P$h */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "it", "LN4/e0;", "a", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)LN4/e0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<RecyclerView.ViewHolder, UniversalViewHolder> {

        /* JADX INFO: renamed from: e */
        public static final h f7460e = new h();

        public h() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UniversalViewHolder invoke(RecyclerView.ViewHolder it) {
            Intrinsics3.m34267g(it, "it");
            if (it instanceof UniversalViewHolder) {
                return (UniversalViewHolder) it;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: N4.P$i */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LN4/e0;", "it", "", "a", "(LN4/e0;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<UniversalViewHolder, Boolean> {
        public i() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(UniversalViewHolder it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(RecyclerAdapter.this.anchorEntity != null && it.m8776c().m1369a() == RecyclerAdapter.this.anchorEntity);
        }
    }

    /* JADX INFO: renamed from: N4.P$j */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LN4/e0;", "it", "", "a", "(LN4/e0;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<UniversalViewHolder, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final j f7462e = new j();

        public j() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(UniversalViewHolder it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(it.getAdapterPosition() == -1);
        }
    }

    /* JADX INFO: renamed from: N4.P$k */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/Integer;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function1<Integer, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final k f7463e = new k();

        public k() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Integer it) {
            Intrinsics3.m34267g(it, "it");
            return String.valueOf(it.intValue());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerAdapter(RecyclerDataManager recyclerDataManager, InterfaceC10177a<Unit> interfaceC10177a, InterfaceC10177a<? extends Sequence2<? extends RecyclerView.ViewHolder>> interfaceC10177a2, boolean z9, Function1<? super InterfaceC10177a<Unit>, Unit> function1) {
        Companion companion = INSTANCE;
        super(companion.m8646b());
        this.recyclerDataManager = recyclerDataManager;
        this.updateDividers = interfaceC10177a;
        this.getViewHoldersToRebind = interfaceC10177a2;
        this.runOnMain = function1;
        this.filter = new e();
        this.entitiesDiffer = companion.m8646b();
        this.hasAnchor = z9;
        this.assistant = new d();
        this.entityTypes = new HashMap<>();
        this.anchorEntity = z9 ? new C1360b() : null;
        submitList(recyclerDataManager.m9207h());
    }

    /* JADX INFO: renamed from: r */
    public static final void m8614r(RecyclerAdapter this$0) {
        Intrinsics3.m34267g(this$0, "this$0");
        AsyncLoggerDecorator asyncLoggerDecorator = f7440l;
        try {
            this$0.updateDividers.invoke();
        } catch (Throwable th) {
            asyncLoggerDecorator.error("The error occurred while updating dividers", th);
        }
        AsyncLoggerDecorator asyncLoggerDecorator2 = f7440l;
        try {
            this$0.m8624o();
        } catch (Throwable th2) {
            asyncLoggerDecorator2.error("The error occurred while rebinding view holders ", th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final List<AbstractC1350S<?>> m8615f(List<? extends AbstractC1350S<?>> list) {
        if (list == 0 || list.isEmpty() || this.anchorEntity == null) {
            return list;
        }
        List<AbstractC1350S<?>> listM28198b1 = _Collections.m28198b1(list);
        listM28198b1.add(0, this.anchorEntity);
        return listM28198b1;
    }

    /* JADX INFO: renamed from: g */
    public final void m8616g(UniversalViewHolder universalViewHolder, AbstractC1350S<?> abstractC1350S) {
        universalViewHolder.m8776c().m1370b(abstractC1350S);
        InterfaceC10191o<UniversalViewHolder.a, View, b, Unit> interfaceC10191oM8661e = abstractC1350S.m8661e();
        UniversalViewHolder.a aVarM8775b = universalViewHolder.getAssistant();
        View itemView = universalViewHolder.itemView;
        Intrinsics3.m34266f(itemView, "itemView");
        interfaceC10191oM8661e.invoke(aVarM8775b, itemView, this.assistant);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        List<AbstractC1350S<?>> currentList = getCurrentList();
        Intrinsics3.m34266f(currentList, "getCurrentList(...)");
        AbstractC1350S<?> abstractC1350S = (AbstractC1350S) _Collections.m28217o0(currentList, position);
        if (abstractC1350S != null) {
            return m8625p(abstractC1350S);
        }
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m8617h(CharSequence query) {
        f7440l.mo1131o(new f(query));
        this.filter.filter(query);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final d getAssistant() {
        return this.assistant;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getHasAnchor() {
        return this.hasAnchor;
    }

    /* JADX INFO: renamed from: k */
    public final int m8620k() {
        List<AbstractC1350S<?>> currentList = getCurrentList();
        Intrinsics3.m34266f(currentList, "getCurrentList(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : currentList) {
            if (((AbstractC1350S) obj).getIsVisibleForTalkBack()) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    /* JADX INFO: renamed from: l */
    public final String m8621l() {
        Set<Integer> setKeySet = this.entityTypes.keySet();
        Intrinsics3.m34266f(setKeySet, "<get-keys>(...)");
        return _Collections.m28223u0(setKeySet, null, null, null, 0, null, k.f7463e, 31, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(UniversalViewHolder holder, int position) {
        Intrinsics3.m34267g(holder, "holder");
        List<AbstractC1350S<?>> currentList = getCurrentList();
        Intrinsics3.m34266f(currentList, "getCurrentList(...)");
        AbstractC1350S<?> abstractC1350S = (AbstractC1350S) _Collections.m28217o0(currentList, position);
        if (abstractC1350S != null) {
            m8616g(holder, abstractC1350S);
            ViewCompat.setAccessibilityDelegate(holder.itemView, new g(abstractC1350S, this, holder));
            return;
        }
        f7440l.warn("The recycler entity not found by position " + position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public UniversalViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics3.m34267g(parent, "parent");
        Integer num = this.entityTypes.get(Integer.valueOf(viewType));
        if (num != null) {
            return new UniversalViewHolder(parent, num.intValue());
        }
        throw new RuntimeException("Entity type not found by its ID " + viewType + ", current type IDs: " + m8621l());
    }

    /* JADX INFO: renamed from: o */
    public final void m8624o() {
        AbstractC1350S<?> abstractC1350SM1369a;
        for (UniversalViewHolder universalViewHolder : _Sequences.m8230p(_Sequences.m8230p(_Sequences.m8240z(this.getViewHoldersToRebind.invoke(), h.f7460e), new i()), j.f7462e)) {
            List<AbstractC1350S<?>> currentList = getCurrentList();
            Intrinsics3.m34266f(currentList, "getCurrentList(...)");
            AbstractC1350S<?> abstractC1350S = (AbstractC1350S) _Collections.m28217o0(currentList, universalViewHolder.getAdapterPosition());
            if (abstractC1350S != null && (abstractC1350SM1369a = universalViewHolder.m8776c().m1369a()) != null && abstractC1350SM1369a != abstractC1350S && this.entitiesDiffer.areContentsTheSame(abstractC1350SM1369a, abstractC1350S)) {
                m8616g(universalViewHolder, abstractC1350S);
            }
        }
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    public void onCurrentListChanged(List<AbstractC1350S<?>> previousList, List<AbstractC1350S<?>> currentList) {
        Intrinsics3.m34267g(previousList, "previousList");
        Intrinsics3.m34267g(currentList, "currentList");
        super.onCurrentListChanged(previousList, currentList);
    }

    /* JADX INFO: renamed from: p */
    public final int m8625p(AbstractC1350S<?> abstractC1350S) {
        int iHashCode = abstractC1350S.getClass().hashCode();
        this.entityTypes.put(Integer.valueOf(iHashCode), Integer.valueOf(abstractC1350S.getItemLayoutId()));
        return iHashCode;
    }

    /* JADX INFO: renamed from: q */
    public final void m8626q(List<? extends AbstractC1350S<?>> entities) {
        Intrinsics3.m34267g(entities, "entities");
        submitList(entities, new Runnable() { // from class: N4.O
            @Override // java.lang.Runnable
            public final void run() {
                RecyclerAdapter.m8614r(this.f7438e);
            }
        });
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    public void submitList(List<AbstractC1350S<?>> list, Runnable commitCallback) {
        super.submitList(m8615f(list), commitCallback);
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    public void submitList(List<AbstractC1350S<?>> list) {
        super.submitList(m8615f(list));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecyclerAdapter(RecyclerDataManager recyclerDataManager, InterfaceC10177a<Unit> updateDividers, InterfaceC10177a<? extends Sequence2<? extends RecyclerView.ViewHolder>> getViewHoldersToRebind, boolean z9, SerialWorkExecutor main) {
        this(recyclerDataManager, updateDividers, getViewHoldersToRebind, z9, new Function0(main));
        Intrinsics3.m34267g(recyclerDataManager, "recyclerDataManager");
        Intrinsics3.m34267g(updateDividers, "updateDividers");
        Intrinsics3.m34267g(getViewHoldersToRebind, "getViewHoldersToRebind");
        Intrinsics3.m34267g(main, "main");
    }
}
