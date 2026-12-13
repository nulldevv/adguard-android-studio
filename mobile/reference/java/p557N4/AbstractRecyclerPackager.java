package p557N4;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewGroup2;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager;
import com.adguard.mobile.multikit.common.p300ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager;
import com.adguard.mobile.multikit.common.p300ui.dsl.recycler.layoutmanager.RecyclerLayoutManager;
import com.adguard.mobile.multikit.common.p300ui.dsl.recycler.lifecycle.LifecycleOwnerManager;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.google.android.material.snackbar.Snackbar;
import java.util.ArrayList;
import java.util.List;
import p026C5.OptionalHolder;
import p129M8.Sequence2;
import p129M8._Sequences;
import p145O4.PrimaryTransformStrategy;
import p145O4.RecyclerDataManager;
import p145O4.SpaceId;
import p145O4.SpaceIdFactory;
import p145O4.SpaceSettings;
import p155P4.StrategicDividerDecoration;
import p165Q4.EventsBundle;
import p175R4.CustomSwipeItemTouchHelper;
import p175R4.CustomSwipeStrategy;
import p175R4.SwipeToEditItemTouchHelper;
import p175R4.SwipeToRemoveItemTouchHelper;
import p225W4.ShadowExtensions2;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7._Collections;
import p374j3.CacheBox;
import p407m3.Bus;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: N4.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000*\f\b\u0000\u0010\u0003*\u00020\u0001*\u00020\u00022\u00020\u0004B\u0019\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJA\u0010\u0012\u001a\u00020\u00112\u0016\u0010\u000e\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f0\u000b2\u0018\u0010\u0010\u001a\u0014\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0017J!\u0010\u001e\u001a\u00020\u001d2\u0010\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\u001d2\u0010\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u001bH\u0002¢\u0006\u0004\b \u0010\u001fJ)\u0010#\u001a\u00020\u001d2\u0010\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u001b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J9\u0010%\u001a\u0014\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f\u0018\u00010\u000f2\u0016\u0010\u000e\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f0\u000bH\u0002¢\u0006\u0004\b%\u0010&J1\u0010)\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00012\u0018\u0010(\u001a\u0014\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f\u0018\u00010\u000fH\u0002¢\u0006\u0004\b)\u0010*J'\u0010.\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u00112\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0019\u00101\u001a\u0004\u0018\u000100*\u0006\u0012\u0002\b\u00030\u000fH\u0002¢\u0006\u0004\b1\u00102J\u0019\u00106\u001a\u0004\u0018\u0001052\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b6\u00107J\u0013\u00108\u001a\u00020\u0015*\u00020\u0005H\u0002¢\u0006\u0004\b8\u00109J\u001f\u0010=\u001a\u00020\u0015*\u00020\u00052\n\u0010<\u001a\u00060:R\u00020;H\u0002¢\u0006\u0004\b=\u0010>J?\u0010C\u001a\u0004\u0018\u00010\u0015*\u00020\u00052\n\u0010<\u001a\u00060:R\u00020;2\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u00150?2\b\u0010B\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\bC\u0010DJ;\u0010G\u001a\u00020F*\u00020E2\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010<\u001a\u00060:R\u00020;2\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u00150?H\u0002¢\u0006\u0004\bG\u0010HJ;\u0010K\u001a\u00020J*\u00020I2\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010<\u001a\u00060:R\u00020;2\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u00150?H\u0002¢\u0006\u0004\bK\u0010LJ;\u0010O\u001a\u00020N*\u00020M2\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010<\u001a\u00060:R\u00020;2\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u00150?H\u0002¢\u0006\u0004\bO\u0010PJC\u0010T\u001a\u0010\u0012\u0004\u0012\u00020R\u0012\u0006\u0012\u0004\u0018\u00010S0?2\n\u0010<\u001a\u00060:R\u00020;2\u0018\u0010Q\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0004\u0012\u00020\u0015\u0018\u00010?H\u0002¢\u0006\u0004\bT\u0010UJI\u0010X\u001a\u0016\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020\u0015\u0018\u00010W2\n\u0010<\u001a\u00060:R\u00020;2\u0018\u0010V\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0004\u0012\u00020\u0015\u0018\u00010?H\u0002¢\u0006\u0004\bX\u0010YJC\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020R\u0012\u0006\u0012\u0004\u0018\u00010S0?2\n\u0010<\u001a\u00060:R\u00020;2\u0018\u0010Q\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0004\u0012\u00020\u0015\u0018\u00010?H\u0002¢\u0006\u0004\bZ\u0010UJI\u0010[\u001a\u0016\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020\u0015\u0018\u00010W2\n\u0010<\u001a\u00060:R\u00020;2\u0018\u0010V\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0004\u0012\u00020\u0015\u0018\u00010?H\u0002¢\u0006\u0004\b[\u0010YJA\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\\0?2\n\u0010<\u001a\u00060:R\u00020;2\u0018\u0010]\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0004\u0012\u00020\\\u0018\u00010?H\u0002¢\u0006\u0004\b^\u0010UJ\u0015\u0010a\u001a\u0004\u0018\u00010`*\u00020_H\u0002¢\u0006\u0004\ba\u0010bJ\u001b\u0010d\u001a\u00020\u0015*\u00020\u00052\u0006\u0010c\u001a\u00020;H\u0002¢\u0006\u0004\bd\u0010eJ\u0017\u0010f\u001a\u00028\u00002\u0006\u0010c\u001a\u00020;H$¢\u0006\u0004\bf\u0010gJ+\u0010i\u001a\u00020\u00152\u001c\u0010h\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u001b\u0012\u0004\u0012\u00020\u00150?¢\u0006\u0004\bi\u0010jJ!\u0010m\u001a\u00020\u00152\u0012\u0010l\u001a\u000e\u0012\u0004\u0012\u00020k\u0012\u0004\u0012\u00020\u00150?¢\u0006\u0004\bm\u0010jJ!\u0010p\u001a\u00020\u00152\u0012\u0010o\u001a\u000e\u0012\u0004\u0012\u00020n\u0012\u0004\u0012\u00020\u00150?¢\u0006\u0004\bp\u0010jJ!\u0010r\u001a\u00020\u00152\u0012\u0010h\u001a\u000e\u0012\u0004\u0012\u00020q\u0012\u0004\u0012\u00020\u00150?¢\u0006\u0004\br\u0010jJ+\u0010w\u001a\u00020\u00152\u0006\u0010t\u001a\u00020s2\u0012\u0010v\u001a\u000e\u0012\u0004\u0012\u00020u\u0012\u0004\u0012\u00020\u00150?H\u0007¢\u0006\u0004\bw\u0010xJ+\u0010{\u001a\u00020\u00152\u0006\u0010z\u001a\u00020y2\u0012\u0010v\u001a\u000e\u0012\u0004\u0012\u00020u\u0012\u0004\u0012\u00020\u00150?H\u0007¢\u0006\u0004\b{\u0010|J0\u0010\u007f\u001a\u00020\u00152\n\u0010}\u001a\u0006\u0012\u0002\b\u00030\r2\u0012\u0010h\u001a\u000e\u0012\u0004\u0012\u00020~\u0012\u0004\u0012\u00020\u00150?H\u0007¢\u0006\u0005\b\u007f\u0010\u0080\u0001J&\u0010\u0082\u0001\u001a\u00020\u00152\u0013\u0010h\u001a\u000f\u0012\u0005\u0012\u00030\u0081\u0001\u0012\u0004\u0012\u00020\u00150?H\u0007¢\u0006\u0005\b\u0082\u0001\u0010jJ\u0013\u0010\u0084\u0001\u001a\u00030\u0083\u0001H\u0000¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0016\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0017\u0010\u008c\u0001\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R1\u0010\u008f\u0001\u001a\u001a\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u001b\u0012\u0004\u0012\u00020\u0015\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001c\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001c\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001b\u0010\u009e\u0001\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010¢\u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R1\u0010¤\u0001\u001a\u001a\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u001b\u0012\u0004\u0012\u00020\u0015\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010\u008e\u0001¨\u0006¥\u0001"}, m34209d2 = {"LN4/a;", "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Lm3/e;", "bus", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Lm3/e;)V", "LC5/b;", "", "LN4/S;", "entitiesToTransformHolder", "Lj3/a;", "transformCacheBox", "LO4/c;", "m", "(LC5/b;Lj3/a;)LO4/c;", "Lkotlin/Function0;", "Le7/E;", "o", "()Lt7/a;", "LM8/h;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "t", "", "entities", "", "O", "(Ljava/util/List;)I", "Q", "LN4/h;", "handler", "P", "(Ljava/util/List;LN4/h;)I", "n", "(LC5/b;)Lj3/a;", "layoutManager", "cacheBox", "E", "(Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;Lj3/a;)V", "recyclerDataManager", "LN4/X;", "snackBehaviorManager", "D", "(Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;LO4/c;LN4/X;)V", "LQ4/a;", "R", "(Lj3/a;)LQ4/a;", "Landroid/view/View;", "view", "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;", "l", "(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;", "G", "(Landroidx/recyclerview/widget/RecyclerView;)V", "LN4/P$d;", "LN4/P;", "assistant", "F", "(Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;)V", "Lkotlin/Function1;", "Lcom/google/android/material/snackbar/Snackbar;", "snackCreated", "lifecycleOwnerManager", "H", "(Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;)Le7/E;", "LN4/m;", "LR4/k;", "C", "(LN4/m;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/k;", "LN4/l;", "LR4/j;", "B", "(LN4/l;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/j;", "LN4/f;", "LR4/b;", "A", "(LN4/f;Landroidx/recyclerview/widget/RecyclerView;LN4/P$d;Lkotlin/jvm/functions/Function1;)LR4/b;", "action", "LN4/e0;", "LN4/I;", "L", "(LN4/P$d;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "undo", "Lkotlin/Function2;", "M", "(LN4/P$d;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function2;", "J", "K", "", "swipeIf", "I", "Landroid/content/Context;", "Landroidx/lifecycle/LifecycleOwner;", "s", "(Landroid/content/Context;)Landroidx/lifecycle/LifecycleOwner;", "adapter", "u", "(Landroidx/recyclerview/widget/RecyclerView;LN4/P;)V", "k", "(LN4/P;)Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "block", "r", "(Lkotlin/jvm/functions/Function1;)V", "LN4/W;", "setUpShadows", "N", "LN4/H;", "setUpDividerHandler", "q", "LN4/b0;", "v", "Landroid/widget/EditText;", "searchView", "LN4/U;", "searchHandlerLambda", "y", "(Landroid/widget/EditText;Lkotlin/jvm/functions/Function1;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "searchInput", "z", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;)V", "placeholderEntity", "LN4/L;", "x", "(LN4/S;Lkotlin/jvm/functions/Function1;)V", "LN4/F;", "p", "LN4/Q;", "w", "()LN4/Q;", "a", "Landroidx/recyclerview/widget/RecyclerView;", "b", "Lm3/e;", "c", "LN4/W;", "shadows", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "getEntities", "LN4/g;", "e", "LN4/g;", "dividerHandler", "LN4/k;", "f", "LN4/k;", "swipeHandlersGroup", "LN4/i;", "g", "LN4/i;", "searchHandler", "h", "LN4/h;", "placeholder", "LN4/e;", IntegerTokenConverter.CONVERTER_KEY, "LN4/e;", "customSettingsHandler", "j", "beforeStockSaving", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractRecyclerPackager<T extends RecyclerView.LayoutManager & RecyclerLayoutManager> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final RecyclerView recycler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Shadows shadows;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Function1<? super List<AbstractC1350S<?>>, Unit> getEntities;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public DividerHandlers2 dividerHandler;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public SwipeHandlerGroups2 swipeHandlersGroup;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public SearchHandlers2 searchHandler;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public PlaceholderHandler2 placeholder;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final CustomSettingsHandler3 customSettingsHandler;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Function1<? super List<AbstractC1350S<?>>, Unit> beforeStockSaving;

    /* JADX INFO: renamed from: N4.a$a */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7493a;

        static {
            int[] iArr = new int[CustomSwipeStrategy.values().length];
            try {
                iArr[CustomSwipeStrategy.Remove.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CustomSwipeStrategy.Edit.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f7493a = iArr;
        }
    }

    /* JADX INFO: renamed from: N4.a$b */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "", "LN4/S;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<List<? extends AbstractC1350S<?>>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f7494e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractRecyclerPackager<T> abstractRecyclerPackager) {
            super(0);
            this.f7494e = abstractRecyclerPackager;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends AbstractC1350S<?>> invoke() {
            ArrayList arrayList = new ArrayList();
            Function1 function1 = this.f7494e.getEntities;
            if (function1 != null) {
                function1.invoke(arrayList);
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: N4.a$c */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "", "LN4/S;", "cachedList", "a", "(Ljava/util/List;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<List<? extends AbstractC1350S<?>>, List<? extends AbstractC1350S<?>>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f7495e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractRecyclerPackager<T> abstractRecyclerPackager) {
            super(1);
            this.f7495e = abstractRecyclerPackager;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<AbstractC1350S<?>> invoke(List<? extends AbstractC1350S<?>> cachedList) {
            Intrinsics3.m34267g(cachedList, "cachedList");
            ArrayList arrayList = new ArrayList(cachedList);
            this.f7495e.m8709O(arrayList);
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: N4.a$d */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "", "LN4/S;", "cachedList", "a", "(Ljava/util/List;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<List<? extends AbstractC1350S<?>>, List<? extends AbstractC1350S<?>>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f7496e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<String> f7497i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CacheBox<List<AbstractC1350S<?>>> f7498j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ OptionalHolder<List<AbstractC1350S<?>>> f7499k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractRecyclerPackager<T> abstractRecyclerPackager, InterfaceC10177a<String> interfaceC10177a, CacheBox<List<AbstractC1350S<?>>> cacheBox, OptionalHolder<List<AbstractC1350S<?>>> optionalHolder) {
            super(1);
            this.f7496e = abstractRecyclerPackager;
            this.f7497i = interfaceC10177a;
            this.f7498j = cacheBox;
            this.f7499k = optionalHolder;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<AbstractC1350S<?>> invoke(List<? extends AbstractC1350S<?>> cachedList) {
            Function2<AbstractC1350S<?>, String, Boolean> function2M8793m;
            Function1<List<AbstractC1350S<?>>, Unit> function1M8795o;
            Intrinsics3.m34267g(cachedList, "cachedList");
            SearchHandlers2 searchHandlers2 = this.f7496e.searchHandler;
            if (searchHandlers2 == null || (function2M8793m = searchHandlers2.m8793m()) == null) {
                return cachedList;
            }
            String strInvoke = this.f7497i.invoke();
            CacheBox<List<AbstractC1350S<?>>> cacheBox = this.f7498j;
            OptionalHolder<List<AbstractC1350S<?>>> optionalHolder = this.f7499k;
            Iterable iterable = cachedList;
            if (cacheBox != null) {
                optionalHolder.m1367e(cachedList);
                Iterable iterable2 = (List) cacheBox.m33053b();
                iterable = cachedList;
                if (iterable2 != null) {
                    iterable = iterable2;
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (function2M8793m.mo40893invoke((AbstractC1350S) obj, strInvoke).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            this.f7496e.m8711Q(arrayList);
            SearchHandlers2 searchHandlers3 = this.f7496e.searchHandler;
            if (searchHandlers3 != null && (function1M8795o = searchHandlers3.m8795o()) != null) {
                function1M8795o.invoke(arrayList);
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: N4.a$e */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "LO4/e;", "a", "()LO4/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<SpaceId> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f7500e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SpaceId f7501i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SpaceId f7502j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractRecyclerPackager<T> abstractRecyclerPackager, SpaceId spaceId, SpaceId spaceId2) {
            super(0);
            this.f7500e = abstractRecyclerPackager;
            this.f7501i = spaceId;
            this.f7502j = spaceId2;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SpaceId invoke() {
            SearchHandlers2 searchHandlers2 = this.f7500e.searchHandler;
            String strM8792l = searchHandlers2 != null ? searchHandlers2.m8792l() : null;
            return (strM8792l == null || strM8792l.length() == 0) ? this.f7501i : this.f7502j;
        }
    }

    /* JADX INFO: renamed from: N4.a$f */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "", "invoke", "()Ljava/lang/String;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f7503e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractRecyclerPackager<T> abstractRecyclerPackager) {
            super(0);
            this.f7503e = abstractRecyclerPackager;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            String strM8792l;
            SearchHandlers2 searchHandlers2 = this.f7503e.searchHandler;
            return (searchHandlers2 == null || (strM8792l = searchHandlers2.m8792l()) == null) ? "" : strM8792l;
        }
    }

    /* JADX INFO: renamed from: N4.a$g */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u00010\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "", "LN4/S;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<List<? extends AbstractC1350S<?>>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<List<AbstractC1350S<?>>> f7504e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<List<? extends AbstractC1350S<?>>, List<AbstractC1350S<?>>> f7505i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(OptionalHolder<List<AbstractC1350S<?>>> optionalHolder, Function1<? super List<? extends AbstractC1350S<?>>, ? extends List<? extends AbstractC1350S<?>>> function1) {
            super(0);
            this.f7504e = optionalHolder;
            this.f7505i = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends AbstractC1350S<?>> invoke() {
            List<AbstractC1350S<?>> listM1363a = this.f7504e.m1363a();
            if (listM1363a != null) {
                return this.f7505i.invoke(listM1363a);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: N4.a$h */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f7506e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(AbstractRecyclerPackager<T> abstractRecyclerPackager) {
            super(0);
            this.f7506e = abstractRecyclerPackager;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f7506e.recycler.invalidateItemDecorations();
        }
    }

    /* JADX INFO: renamed from: N4.a$i */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "LM8/h;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "kotlin.jvm.PlatformType", "a", "()LM8/h;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Sequence2<? extends RecyclerView.ViewHolder>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f7507e;

        /* JADX INFO: renamed from: N4.a$i$a */
        /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Landroid/view/View;", "it", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "kotlin.jvm.PlatformType", "a", "(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<View, RecyclerView.ViewHolder> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractRecyclerPackager<T> f7508e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractRecyclerPackager<T> abstractRecyclerPackager) {
                super(1);
                this.f7508e = abstractRecyclerPackager;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RecyclerView.ViewHolder invoke(View it) {
                Intrinsics3.m34267g(it, "it");
                return this.f7508e.recycler.getChildViewHolder(it);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(AbstractRecyclerPackager<T> abstractRecyclerPackager) {
            super(0);
            this.f7507e = abstractRecyclerPackager;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Sequence2<RecyclerView.ViewHolder> invoke() {
            return _Sequences.m8239y(ViewGroup2.getChildren(this.f7507e.recycler), new a(this.f7507e));
        }
    }

    /* JADX INFO: renamed from: N4.a$j */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"N4/a$j", "Landroidx/recyclerview/widget/RecyclerViewAccessibilityDelegate;", "Landroid/view/View;", "host", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "info", "Le7/E;", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class j extends RecyclerViewAccessibilityDelegate {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RecyclerAdapter f7509a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(RecyclerView recyclerView, RecyclerAdapter recyclerAdapter) {
            super(recyclerView);
            this.f7509a = recyclerAdapter;
        }

        @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate, androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            AccessibilityNodeInfoCompat.CollectionInfoCompat collectionInfo = info.getCollectionInfo();
            if (collectionInfo != null) {
                info.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(this.f7509a.m8620k(), collectionInfo.getColumnCount(), collectionInfo.isHierarchical(), collectionInfo.getSelectionMode()));
            }
        }
    }

    /* JADX INFO: renamed from: N4.a$k */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "", "text", "Le7/E;", "a", "(Ljava/lang/CharSequence;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function1<CharSequence, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RecyclerDataManager f7510e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerAdapter f7511i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(RecyclerDataManager recyclerDataManager, RecyclerAdapter recyclerAdapter) {
            super(1);
            this.f7510e = recyclerDataManager;
            this.f7511i = recyclerAdapter;
        }

        /* JADX INFO: renamed from: a */
        public final void m8733a(CharSequence charSequence) {
            this.f7510e.m9205f();
            this.f7511i.m8617h(charSequence);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CharSequence charSequence) {
            m8733a(charSequence);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N4.a$l */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class l extends FunctionReferenceImpl implements Function1<Snackbar, Unit> {
        public l(Object obj) {
            super(1, obj, SnackBehaviorManager.class, "processOnSnackCreated", "processOnSnackCreated(Lcom/google/android/material/snackbar/Snackbar;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m8734b(Snackbar p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((SnackBehaviorManager) this.receiver).m8684b(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Snackbar snackbar) {
            m8734b(snackbar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N4.a$m */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RecyclerDataManager f7512e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerAdapter f7513i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(RecyclerDataManager recyclerDataManager, RecyclerAdapter recyclerAdapter) {
            super(0);
            this.f7512e = recyclerDataManager;
            this.f7513i = recyclerAdapter;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f7512e.m9212m();
            this.f7512e.m9205f();
            this.f7513i.m8626q(this.f7512e.m9207h());
        }
    }

    /* JADX INFO: renamed from: N4.a$n */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SnackBehaviorManager f7514e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(SnackBehaviorManager snackBehaviorManager) {
            super(0);
            this.f7514e = snackBehaviorManager;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f7514e.m8683a();
        }
    }

    /* JADX INFO: renamed from: N4.a$o */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SnackBehaviorManager f7515e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(SnackBehaviorManager snackBehaviorManager) {
            super(0);
            this.f7515e = snackBehaviorManager;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f7515e.m8683a();
        }
    }

    /* JADX INFO: renamed from: N4.a$p */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EventsBundle f7516e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(EventsBundle eventsBundle) {
            super(0);
            this.f7516e = eventsBundle;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f7516e.m10227b();
        }
    }

    /* JADX INFO: renamed from: N4.a$q */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EventsBundle f7517e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(EventsBundle eventsBundle) {
            super(0);
            this.f7517e = eventsBundle;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f7517e.m10229d();
        }
    }

    /* JADX INFO: renamed from: N4.a$r */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "", "position", "LN4/S;", "a", "(I)LN4/S;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements Function1<Integer, AbstractC1350S<?>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RecyclerAdapter.d f7518e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(RecyclerAdapter.d dVar) {
            super(1);
            this.f7518e = dVar;
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC1350S<?> m8735a(int i10) {
            return this.f7518e.m8651t(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AbstractC1350S<?> invoke(Integer num) {
            return m8735a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: N4.a$s */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "LN4/S;", "", "it", "", "a", "(LN4/S;I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements Function2<AbstractC1350S<?>, Integer, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f7519e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(AbstractRecyclerPackager<T> abstractRecyclerPackager) {
            super(2);
            this.f7519e = abstractRecyclerPackager;
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m8736a(AbstractC1350S<?> $receiver, int i10) {
            boolean zBooleanValue;
            Function2<AbstractC1350S<?>, Integer, Boolean> function2M8788f;
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            DividerHandlers2 dividerHandlers2 = this.f7519e.dividerHandler;
            if (dividerHandlers2 == null || (function2M8788f = dividerHandlers2.m8788f()) == null) {
                zBooleanValue = false;
            } else {
                if (this.f7519e.customSettingsHandler.getAddAnchor()) {
                    i10--;
                }
                zBooleanValue = function2M8788f.mo40893invoke($receiver, Integer.valueOf(i10)).booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, Integer num) {
            return m8736a(abstractC1350S, num.intValue());
        }
    }

    /* JADX INFO: renamed from: N4.a$t */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "LN4/a0;", "handler", "Le7/E;", "a", "(LN4/a0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements Function1<SwipeHandlers3, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f7520e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f7521i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerAdapter.d f7522j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function1<Snackbar, Unit> f7523k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ LifecycleOwnerManager f7524l;

        /* JADX INFO: renamed from: N4.a$t$a */
        /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SwipeToRemoveItemTouchHelper f7525e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SwipeToRemoveItemTouchHelper swipeToRemoveItemTouchHelper) {
                super(0);
                this.f7525e = swipeToRemoveItemTouchHelper;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f7525e.m10333c(false);
            }
        }

        /* JADX INFO: renamed from: N4.a$t$b */
        /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SwipeToRemoveItemTouchHelper f7526e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(SwipeToRemoveItemTouchHelper swipeToRemoveItemTouchHelper) {
                super(0);
                this.f7526e = swipeToRemoveItemTouchHelper;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f7526e.m10333c(true);
            }
        }

        /* JADX INFO: renamed from: N4.a$t$c */
        /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SwipeToEditItemTouchHelper f7527e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(SwipeToEditItemTouchHelper swipeToEditItemTouchHelper) {
                super(0);
                this.f7527e = swipeToEditItemTouchHelper;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f7527e.m10330a(false);
            }
        }

        /* JADX INFO: renamed from: N4.a$t$d */
        /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SwipeToEditItemTouchHelper f7528e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(SwipeToEditItemTouchHelper swipeToEditItemTouchHelper) {
                super(0);
                this.f7528e = swipeToEditItemTouchHelper;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f7528e.m10330a(true);
            }
        }

        /* JADX INFO: renamed from: N4.a$t$e */
        /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CustomSwipeItemTouchHelper f7529e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(CustomSwipeItemTouchHelper customSwipeItemTouchHelper) {
                super(0);
                this.f7529e = customSwipeItemTouchHelper;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f7529e.m10315a(false);
            }
        }

        /* JADX INFO: renamed from: N4.a$t$f */
        /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CustomSwipeItemTouchHelper f7530e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(CustomSwipeItemTouchHelper customSwipeItemTouchHelper) {
                super(0);
                this.f7530e = customSwipeItemTouchHelper;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f7530e.m10315a(true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public t(AbstractRecyclerPackager<T> abstractRecyclerPackager, RecyclerView recyclerView, RecyclerAdapter.d dVar, Function1<? super Snackbar, Unit> function1, LifecycleOwnerManager lifecycleOwnerManager) {
            super(1);
            this.f7520e = abstractRecyclerPackager;
            this.f7521i = recyclerView;
            this.f7522j = dVar;
            this.f7523k = function1;
            this.f7524l = lifecycleOwnerManager;
        }

        /* JADX INFO: renamed from: a */
        public final void m8737a(SwipeHandlers3 handler) {
            Intrinsics3.m34267g(handler, "handler");
            if (handler instanceof SwipeHandlers8) {
                SwipeToRemoveItemTouchHelper swipeToRemoveItemTouchHelperM8697C = this.f7520e.m8697C((SwipeHandlers8) handler, this.f7521i, this.f7522j, this.f7523k);
                LifecycleOwnerManager lifecycleOwnerManager = this.f7524l;
                if (lifecycleOwnerManager != null) {
                    lifecycleOwnerManager.m23958a(new a(swipeToRemoveItemTouchHelperM8697C));
                }
                if (lifecycleOwnerManager != null) {
                    lifecycleOwnerManager.m23959b(new b(swipeToRemoveItemTouchHelperM8697C));
                    return;
                }
                return;
            }
            if (handler instanceof SwipeHandlers7) {
                SwipeToEditItemTouchHelper swipeToEditItemTouchHelperM8696B = this.f7520e.m8696B((SwipeHandlers7) handler, this.f7521i, this.f7522j, this.f7523k);
                LifecycleOwnerManager lifecycleOwnerManager2 = this.f7524l;
                if (lifecycleOwnerManager2 != null) {
                    lifecycleOwnerManager2.m23958a(new c(swipeToEditItemTouchHelperM8696B));
                }
                if (lifecycleOwnerManager2 != null) {
                    lifecycleOwnerManager2.m23959b(new d(swipeToEditItemTouchHelperM8696B));
                    return;
                }
                return;
            }
            if (handler instanceof SwipeHandlers6) {
                CustomSwipeItemTouchHelper customSwipeItemTouchHelperM8695A = this.f7520e.m8695A((SwipeHandlers6) handler, this.f7521i, this.f7522j, this.f7523k);
                LifecycleOwnerManager lifecycleOwnerManager3 = this.f7524l;
                if (lifecycleOwnerManager3 != null) {
                    lifecycleOwnerManager3.m23958a(new e(customSwipeItemTouchHelperM8695A));
                }
                if (lifecycleOwnerManager3 != null) {
                    lifecycleOwnerManager3.m23959b(new f(customSwipeItemTouchHelperM8695A));
                }
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlers3 swipeHandlers3) {
            m8737a(swipeHandlers3);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N4.a$u */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "", "position", "", "a", "(I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements Function1<Integer, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RecyclerAdapter.d f7531e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<AbstractC1350S<?>, Boolean> f7532i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public u(RecyclerAdapter.d dVar, Function1<? super AbstractC1350S<?>, Boolean> function1) {
            super(1);
            this.f7531e = dVar;
            this.f7532i = function1;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001b  */
        /* JADX INFO: renamed from: a */
        public final Boolean m8738a(int i10) {
            boolean zBooleanValue;
            AbstractC1350S<?> abstractC1350SM8651t = this.f7531e.m8651t(i10);
            if (abstractC1350SM8651t == null) {
                zBooleanValue = true;
            } else {
                Function1<AbstractC1350S<?>, Boolean> function1 = this.f7532i;
                Boolean boolInvoke = function1 != null ? function1.invoke(abstractC1350SM8651t) : null;
                if (boolInvoke != null) {
                    zBooleanValue = boolInvoke.booleanValue();
                } else {
                    zBooleanValue = true;
                }
            }
            return Boolean.valueOf(zBooleanValue);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
            return m8738a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: N4.a$v */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "LN4/e0;", "holder", "LN4/I;", "a", "(LN4/e0;)LN4/I;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements Function1<UniversalViewHolder, EntityPositionInfo> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RecyclerAdapter.d f7533e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<AbstractC1350S<?>, Unit> f7534i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public v(RecyclerAdapter.d dVar, Function1<? super AbstractC1350S<?>, Unit> function1) {
            super(1);
            this.f7533e = dVar;
            this.f7534i = function1;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EntityPositionInfo invoke(UniversalViewHolder holder) {
            Intrinsics3.m34267g(holder, "holder");
            EntityPositionInfo entityPositionInfoM8650s = this.f7533e.m8650s(holder.getAssistant());
            if (entityPositionInfoM8650s == null) {
                return null;
            }
            Function1<AbstractC1350S<?>, Unit> function1 = this.f7534i;
            if (function1 == null) {
                return entityPositionInfoM8650s;
            }
            function1.invoke(entityPositionInfoM8650s.m8579a());
            return entityPositionInfoM8650s;
        }
    }

    /* JADX INFO: renamed from: N4.a$w */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "LN4/e0;", "LN4/I;", "info", "Le7/E;", "a", "(LN4/e0;LN4/I;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w extends Lambda implements Function2<UniversalViewHolder, EntityPositionInfo, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<AbstractC1350S<?>, Unit> f7535e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerAdapter.d f7536i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public w(Function1<? super AbstractC1350S<?>, Unit> function1, RecyclerAdapter.d dVar) {
            super(2);
            this.f7535e = function1;
            this.f7536i = dVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m8740a(UniversalViewHolder universalViewHolder, EntityPositionInfo info) {
            Intrinsics3.m34267g(universalViewHolder, "$this$null");
            Intrinsics3.m34267g(info, "info");
            this.f7535e.invoke(info.m8579a());
            this.f7536i.m8653v(info.getEntityPosition());
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(UniversalViewHolder universalViewHolder, EntityPositionInfo entityPositionInfo) {
            m8740a(universalViewHolder, entityPositionInfo);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N4.a$x */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "LN4/e0;", "holder", "LN4/I;", "a", "(LN4/e0;)LN4/I;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements Function1<UniversalViewHolder, EntityPositionInfo> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RecyclerAdapter.d f7537e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<AbstractC1350S<?>, Unit> f7538i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public x(RecyclerAdapter.d dVar, Function1<? super AbstractC1350S<?>, Unit> function1) {
            super(1);
            this.f7537e = dVar;
            this.f7538i = function1;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EntityPositionInfo invoke(UniversalViewHolder holder) {
            Intrinsics3.m34267g(holder, "holder");
            EntityPositionInfo entityPositionInfoM8652u = this.f7537e.m8652u(holder.getAssistant());
            if (entityPositionInfoM8652u == null) {
                return null;
            }
            Function1<AbstractC1350S<?>, Unit> function1 = this.f7538i;
            if (function1 == null) {
                return entityPositionInfoM8652u;
            }
            function1.invoke(entityPositionInfoM8652u.m8579a());
            return entityPositionInfoM8652u;
        }
    }

    /* JADX INFO: renamed from: N4.a$y */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "LN4/e0;", "LN4/I;", "info", "Le7/E;", "a", "(LN4/e0;LN4/I;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y extends Lambda implements Function2<UniversalViewHolder, EntityPositionInfo, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<AbstractC1350S<?>, Unit> f7539e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerAdapter.d f7540i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public y(Function1<? super AbstractC1350S<?>, Unit> function1, RecyclerAdapter.d dVar) {
            super(2);
            this.f7539e = function1;
            this.f7540i = dVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m8742a(UniversalViewHolder universalViewHolder, EntityPositionInfo info) {
            Intrinsics3.m34267g(universalViewHolder, "$this$null");
            Intrinsics3.m34267g(info, "info");
            this.f7539e.invoke(info.m8579a());
            this.f7540i.m8649r(info);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(UniversalViewHolder universalViewHolder, EntityPositionInfo entityPositionInfo) {
            m8742a(universalViewHolder, entityPositionInfo);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N4.a$z */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CacheBox<?> f7541e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(CacheBox<?> cacheBox) {
            super(0);
            this.f7541e = cacheBox;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f7541e.m33058g();
        }
    }

    public AbstractRecyclerPackager(RecyclerView recycler, Bus bus) {
        Intrinsics3.m34267g(recycler, "recycler");
        Intrinsics3.m34267g(bus, "bus");
        this.recycler = recycler;
        this.bus = bus;
        this.shadows = new Shadows();
        this.customSettingsHandler = new CustomSettingsHandler3();
    }

    /* JADX INFO: renamed from: A */
    public final CustomSwipeItemTouchHelper m8695A(SwipeHandlers6 swipeHandlers6, RecyclerView recyclerView, RecyclerAdapter.d dVar, Function1<? super Snackbar, Unit> function1) {
        Function1<UniversalViewHolder, EntityPositionInfo> function1M8706L;
        Function2<UniversalViewHolder, EntityPositionInfo, Unit> function2M8707M;
        Function1<Integer, Boolean> function1M8703I;
        int i10 = a.f7493a[swipeHandlers6.getCustomSwipeStrategy().ordinal()];
        if (i10 == 1) {
            function1M8706L = m8706L(dVar, swipeHandlers6.m8782l());
            function2M8707M = m8707M(dVar, swipeHandlers6.m8787q());
            function1M8703I = m8703I(dVar, swipeHandlers6.m8786p());
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            function1M8706L = m8704J(dVar, swipeHandlers6.m8782l());
            function2M8707M = m8705K(dVar, swipeHandlers6.m8787q());
            function1M8703I = m8703I(dVar, swipeHandlers6.m8786p());
        }
        return swipeHandlers6.m8781k(recyclerView, function1M8706L, function2M8707M, function1M8703I, function1);
    }

    /* JADX INFO: renamed from: B */
    public final SwipeToEditItemTouchHelper m8696B(SwipeHandlers7 swipeHandlers7, RecyclerView recyclerView, RecyclerAdapter.d dVar, Function1<? super Snackbar, Unit> function1) {
        return swipeHandlers7.m8799o(recyclerView, m8704J(dVar, swipeHandlers7.m8800p()), m8705K(dVar, swipeHandlers7.m8802r()), m8703I(dVar, swipeHandlers7.m8801q()), function1);
    }

    /* JADX INFO: renamed from: C */
    public final SwipeToRemoveItemTouchHelper m8697C(SwipeHandlers8 swipeHandlers8, RecyclerView recyclerView, RecyclerAdapter.d dVar, Function1<? super Snackbar, Unit> function1) {
        return swipeHandlers8.m8803o(recyclerView, m8706L(dVar, swipeHandlers8.m8804p()), m8707M(dVar, swipeHandlers8.m8806r()), m8703I(dVar, swipeHandlers8.m8805q()), function1);
    }

    /* JADX INFO: renamed from: D */
    public final void m8698D(RecyclerLayoutManager layoutManager, RecyclerDataManager recyclerDataManager, SnackBehaviorManager snackBehaviorManager) {
        recyclerDataManager.m9204e(new n(snackBehaviorManager));
        layoutManager.mo23941b(new o(snackBehaviorManager));
    }

    /* JADX INFO: renamed from: E */
    public final void m8699E(RecyclerLayoutManager layoutManager, CacheBox<List<AbstractC1350S<?>>> cacheBox) {
        EventsBundle eventsBundleM8712R;
        if (cacheBox == null || (eventsBundleM8712R = m8712R(cacheBox)) == null) {
            return;
        }
        layoutManager.mo23940a(new p(eventsBundleM8712R));
        layoutManager.mo23941b(new q(eventsBundleM8712R));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX INFO: renamed from: F */
    public final void m8700F(RecyclerView recyclerView, RecyclerAdapter.d dVar) {
        List listM28616e;
        Holders hideBetweenTypes;
        Holders2<AbstractC1350S<?>> holders2M8576c;
        Holders2<AbstractC1350S<?>> holders2M8577d;
        Context context = recyclerView.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        r rVar = new r(dVar);
        DividerHandlers2 dividerHandlers2 = this.dividerHandler;
        if (dividerHandlers2 != null && (holders2M8577d = dividerHandlers2.m8577d()) != null && (listM28616e = (List) holders2M8577d.m1363a()) != null) {
            if (this.customSettingsHandler.getAddAnchor()) {
                listM28616e = _Collections.m28175I0(listM28616e, C1360b.class);
            }
            if (listM28616e == null) {
                if (this.customSettingsHandler.getAddAnchor()) {
                    listM28616e = CollectionsJVM.m28616e(C1360b.class);
                } else {
                    listM28616e = null;
                }
            }
        } else if (this.customSettingsHandler.getAddAnchor()) {
            listM28616e = CollectionsJVM.m28616e(C1360b.class);
        } else {
            listM28616e = null;
        }
        DividerHandlers2 dividerHandlers3 = this.dividerHandler;
        List list = (dividerHandlers3 == null || (holders2M8576c = dividerHandlers3.m8576c()) == null) ? null : (List) holders2M8576c.m1363a();
        DividerHandlers2 dividerHandlers4 = this.dividerHandler;
        recyclerView.addItemDecoration(new StrategicDividerDecoration(context, rVar, listM28616e, list, (dividerHandlers4 == null || (hideBetweenTypes = dividerHandlers4.getHideBetweenTypes()) == null) ? null : hideBetweenTypes.m1363a(), new s(this)));
    }

    /* JADX INFO: renamed from: G */
    public final void m8701G(RecyclerView recyclerView) {
        if (this.shadows.getTop() && this.shadows.getBottom()) {
            ShadowExtensions2.m13027j(recyclerView, new View[0], null, 2, null);
        } else if (this.shadows.getTop()) {
            ShadowExtensions2.m13025h(recyclerView, new View[0], null, 2, null);
        } else if (this.shadows.getBottom()) {
            ShadowExtensions2.m13023f(recyclerView, new View[0], null, 2, null);
        }
    }

    /* JADX INFO: renamed from: H */
    public final Unit m8702H(RecyclerView recyclerView, RecyclerAdapter.d dVar, Function1<? super Snackbar, Unit> function1, LifecycleOwnerManager lifecycleOwnerManager) {
        SwipeHandlerGroups2 swipeHandlerGroups2 = this.swipeHandlersGroup;
        if (swipeHandlerGroups2 == null) {
            return null;
        }
        swipeHandlerGroups2.m8798d(new t(this, recyclerView, dVar, function1, lifecycleOwnerManager));
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: I */
    public final Function1<Integer, Boolean> m8703I(RecyclerAdapter.d assistant, Function1<? super AbstractC1350S<?>, Boolean> swipeIf) {
        return new u(assistant, swipeIf);
    }

    /* JADX INFO: renamed from: J */
    public final Function1<UniversalViewHolder, EntityPositionInfo> m8704J(RecyclerAdapter.d assistant, Function1<? super AbstractC1350S<?>, Unit> action) {
        return new v(assistant, action);
    }

    /* JADX INFO: renamed from: K */
    public final Function2<UniversalViewHolder, EntityPositionInfo, Unit> m8705K(RecyclerAdapter.d assistant, Function1<? super AbstractC1350S<?>, Unit> undo) {
        if (undo != null) {
            return new w(undo, assistant);
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    public final Function1<UniversalViewHolder, EntityPositionInfo> m8706L(RecyclerAdapter.d assistant, Function1<? super AbstractC1350S<?>, Unit> action) {
        return new x(assistant, action);
    }

    /* JADX INFO: renamed from: M */
    public final Function2<UniversalViewHolder, EntityPositionInfo, Unit> m8707M(RecyclerAdapter.d assistant, Function1<? super AbstractC1350S<?>, Unit> undo) {
        if (undo != null) {
            return new y(undo, assistant);
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    public final void m8708N(Function1<? super Shadows, Unit> setUpShadows) {
        Intrinsics3.m34267g(setUpShadows, "setUpShadows");
        setUpShadows.invoke(this.shadows);
    }

    /* JADX INFO: renamed from: O */
    public final int m8709O(List<AbstractC1350S<?>> entities) {
        PlaceholderHandler2 placeholderHandler2 = this.placeholder;
        if (placeholderHandler2 != null) {
            return m8710P(entities, placeholderHandler2);
        }
        return -1;
    }

    /* JADX INFO: renamed from: P */
    public final int m8710P(List<AbstractC1350S<?>> entities, PlaceholderHandler2 handler) {
        if (handler.m8789d().invoke(entities).booleanValue() && entities.add(handler.mo8587a())) {
            return Collections4.m28626o(entities);
        }
        return -1;
    }

    /* JADX INFO: renamed from: Q */
    public final int m8711Q(List<AbstractC1350S<?>> entities) {
        PlaceholderHandler2 placeholderHandler2M8794n;
        SearchHandlers2 searchHandlers2 = this.searchHandler;
        if (searchHandlers2 == null || (placeholderHandler2M8794n = searchHandlers2.m8794n()) == null) {
            return -1;
        }
        return m8710P(entities, placeholderHandler2M8794n);
    }

    /* JADX INFO: renamed from: R */
    public final EventsBundle m8712R(CacheBox<?> cacheBox) {
        SearchTransformHandlers2 searchTransformHandlers2M8796p;
        List list;
        SearchHandlers2 searchHandlers2 = this.searchHandler;
        if (searchHandlers2 == null || (searchTransformHandlers2M8796p = searchHandlers2.m8796p()) == null || (list = (List) searchTransformHandlers2M8796p.m8676b().m1363a()) == null) {
            return null;
        }
        return new EventsBundle(list, this.bus, new z(cacheBox));
    }

    /* JADX INFO: renamed from: k */
    public abstract T mo8582k(RecyclerAdapter adapter);

    /* JADX INFO: renamed from: l */
    public final LifecycleOwnerManager m8713l(View view) {
        Context context = view.getContext();
        ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
        if (contextWrapper == null) {
            return null;
        }
        LifecycleOwner lifecycleOwnerM8720s = m8720s(contextWrapper);
        if (lifecycleOwnerM8720s == null) {
            Context baseContext = contextWrapper.getBaseContext();
            Intrinsics3.m34266f(baseContext, "getBaseContext(...)");
            lifecycleOwnerM8720s = m8720s(baseContext);
        }
        if (lifecycleOwnerM8720s != null) {
            return new LifecycleOwnerManager(lifecycleOwnerM8720s);
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final RecyclerDataManager m8714m(OptionalHolder<List<AbstractC1350S<?>>> entitiesToTransformHolder, CacheBox<List<AbstractC1350S<?>>> transformCacheBox) {
        SpaceIdFactory spaceIdFactoryM9229a = SpaceIdFactory.INSTANCE.m9229a();
        SpaceId spaceIdM9228a = spaceIdFactoryM9229a.m9228a();
        SpaceId spaceIdM9228a2 = spaceIdFactoryM9229a.m9228a();
        f fVar = new f(this);
        b bVar = new b(this);
        SpaceSettings spaceSettings = new SpaceSettings(spaceIdM9228a, "Not in filtering", this.customSettingsHandler.getPrimaryTransformStrategy(), this.beforeStockSaving, new c(this), this.customSettingsHandler.getSynchronizationAllowed(), this.customSettingsHandler.getResetCacheWhenSpaceBecomeInactive());
        PrimaryTransformStrategy primaryTransformStrategy = this.customSettingsHandler.m8773k().getPrimaryTransformStrategy();
        SearchHandlers2 searchHandlers2 = this.searchHandler;
        return new RecyclerDataManager(bVar, Collections4.m28627p(spaceSettings, new SpaceSettings(spaceIdM9228a2, "In filtering", primaryTransformStrategy, searchHandlers2 != null ? searchHandlers2.m8791k() : null, new d(this, fVar, transformCacheBox, entitiesToTransformHolder), this.customSettingsHandler.m8773k().getSynchronizationAllowed(), this.customSettingsHandler.getResetCacheWhenSpaceBecomeInactive())), new e(this, spaceIdM9228a, spaceIdM9228a2));
    }

    /* JADX INFO: renamed from: n */
    public final CacheBox<List<AbstractC1350S<?>>> m8715n(OptionalHolder<List<AbstractC1350S<?>>> entitiesToTransformHolder) {
        SearchTransformHandlers2 searchTransformHandlers2M8796p;
        Function1<List<? extends AbstractC1350S<?>>, List<AbstractC1350S<?>>> function1M8797e;
        SearchHandlers2 searchHandlers2 = this.searchHandler;
        if (searchHandlers2 == null || (searchTransformHandlers2M8796p = searchHandlers2.m8796p()) == null || (function1M8797e = searchTransformHandlers2M8796p.m8797e()) == null) {
            return null;
        }
        return new CacheBox<>(searchTransformHandlers2M8796p.getCacheTime(), false, false, new g(entitiesToTransformHolder, function1M8797e), 6, null);
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC10177a<Unit> m8716o() {
        return new h(this);
    }

    /* JADX INFO: renamed from: p */
    public final void m8717p(Function1<? super CustomSettingsHandler, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        block.invoke(this.customSettingsHandler);
    }

    /* JADX INFO: renamed from: q */
    public final void m8718q(Function1<? super DividerHandlers, Unit> setUpDividerHandler) {
        Intrinsics3.m34267g(setUpDividerHandler, "setUpDividerHandler");
        DividerHandlers2 dividerHandlers2 = new DividerHandlers2();
        setUpDividerHandler.invoke(dividerHandlers2);
        this.dividerHandler = dividerHandlers2;
    }

    /* JADX INFO: renamed from: r */
    public final void m8719r(Function1<? super List<AbstractC1350S<?>>, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        this.getEntities = block;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public final LifecycleOwner m8720s(Context context) {
        LifecycleOwner viewLifecycleOwner;
        if (!(context instanceof FragmentActivity)) {
            if (context instanceof AppCompatActivity) {
                return (LifecycleOwner) context;
            }
            return null;
        }
        List<Fragment> fragments = ((FragmentActivity) context).getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments, "getFragments(...)");
        Fragment fragment = (Fragment) _Collections.m28227y0(fragments);
        try {
            if (fragment instanceof NavHostFragment) {
                List<Fragment> fragments2 = ((NavHostFragment) fragment).getChildFragmentManager().getFragments();
                Intrinsics3.m34266f(fragments2, "getFragments(...)");
                Fragment fragment2 = (Fragment) _Collections.m28227y0(fragments2);
                if (fragment2 != null) {
                    viewLifecycleOwner = fragment2.getViewLifecycleOwner();
                    if (viewLifecycleOwner == null) {
                    }
                }
                return fragment;
            }
            viewLifecycleOwner = fragment != null ? fragment.getViewLifecycleOwner() : (LifecycleOwner) context;
            return viewLifecycleOwner;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final InterfaceC10177a<Sequence2<RecyclerView.ViewHolder>> m8721t() {
        return new i(this);
    }

    /* JADX INFO: renamed from: u */
    public final void m8722u(RecyclerView recyclerView, RecyclerAdapter recyclerAdapter) {
        recyclerView.setAccessibilityDelegateCompat(new j(recyclerView, recyclerAdapter));
    }

    /* JADX INFO: renamed from: v */
    public final void m8723v(Function1<? super SwipeHandlerGroups, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        Context context = this.recycler.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        SwipeHandlerGroups2 swipeHandlerGroups2 = new SwipeHandlerGroups2(context);
        block.invoke(swipeHandlerGroups2);
        this.swipeHandlersGroup = swipeHandlerGroups2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: w */
    public final RecyclerAssistant m8724w() {
        OptionalHolder<List<AbstractC1350S<?>>> optionalHolder = new OptionalHolder<>(null, 1, null);
        CacheBox<List<AbstractC1350S<?>>> cacheBoxM8715n = m8715n(optionalHolder);
        RecyclerDataManager recyclerDataManagerM8714m = m8714m(optionalHolder, cacheBoxM8715n);
        recyclerDataManagerM8714m.m9205f();
        RecyclerAdapter recyclerAdapter = new RecyclerAdapter(recyclerDataManagerM8714m, m8716o(), m8721t(), this.customSettingsHandler.getAddAnchor(), ((Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null)).mo34953a());
        RecyclerView.LayoutManager layoutManagerMo8582k = mo8582k(recyclerAdapter);
        if (layoutManagerMo8582k instanceof LinearRecyclerLayoutManager) {
            ((LinearRecyclerLayoutManager) layoutManagerMo8582k).m23953j(this.customSettingsHandler.getImmediateScrollOnFocus());
        } else if (layoutManagerMo8582k instanceof GridRecyclerLayoutManager) {
            ((GridRecyclerLayoutManager) layoutManagerMo8582k).m23947h(this.customSettingsHandler.getImmediateScrollOnFocus());
        }
        SearchHandlers2 searchHandlers2 = this.searchHandler;
        if (searchHandlers2 != null) {
            searchHandlers2.m8790j(new k(recyclerDataManagerM8714m, recyclerAdapter));
        }
        SnackBehaviorManager snackBehaviorManager = new SnackBehaviorManager();
        LifecycleOwnerManager lifecycleOwnerManagerM8713l = m8713l(this.recycler);
        RecyclerLayoutManager recyclerLayoutManager = (RecyclerLayoutManager) layoutManagerMo8582k;
        m8699E(recyclerLayoutManager, cacheBoxM8715n);
        m8698D(recyclerLayoutManager, recyclerDataManagerM8714m, snackBehaviorManager);
        this.recycler.setLayoutManager(layoutManagerMo8582k);
        this.recycler.setAdapter(recyclerAdapter);
        m8701G(this.recycler);
        m8700F(this.recycler, recyclerAdapter.getAssistant());
        m8722u(this.recycler, recyclerAdapter);
        m8702H(this.recycler, recyclerAdapter.getAssistant(), new l(snackBehaviorManager), lifecycleOwnerManagerM8713l);
        return new RecyclerAssistant(new m(recyclerDataManagerM8714m, recyclerAdapter));
    }

    /* JADX INFO: renamed from: x */
    public final void m8725x(AbstractC1350S<?> placeholderEntity, Function1<? super PlaceholderHandler, Unit> block) {
        Intrinsics3.m34267g(placeholderEntity, "placeholderEntity");
        Intrinsics3.m34267g(block, "block");
        PlaceholderHandler2 placeholderHandler2 = new PlaceholderHandler2(placeholderEntity);
        block.invoke(placeholderHandler2);
        this.placeholder = placeholderHandler2;
    }

    /* JADX INFO: renamed from: y */
    public final void m8726y(EditText searchView, Function1<? super SearchHandlers, Unit> searchHandlerLambda) {
        Intrinsics3.m34267g(searchView, "searchView");
        Intrinsics3.m34267g(searchHandlerLambda, "searchHandlerLambda");
        SearchHandlers2 searchHandlers2 = new SearchHandlers2(searchView);
        searchHandlerLambda.invoke(searchHandlers2);
        this.searchHandler = searchHandlers2;
    }

    /* JADX INFO: renamed from: z */
    public final void m8727z(ConstructLEIT searchInput, Function1<? super SearchHandlers, Unit> searchHandlerLambda) {
        Intrinsics3.m34267g(searchInput, "searchInput");
        Intrinsics3.m34267g(searchHandlerLambda, "searchHandlerLambda");
        ConstructEditText editTextView = searchInput.getEditTextView();
        if (editTextView == null) {
            return;
        }
        m8726y(editTextView, searchHandlerLambda);
    }
}
