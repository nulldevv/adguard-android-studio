package p025C4;

import android.app.Activity;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.ContextExtensions2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p005A4.SceneInflater;
import p015B4.ActInflater;
import p015B4.CustomActInflater;
import p015B4.DefaultActInflater;
import p045E4.SceneStartPayload;
import p055F4.ActPackager;
import p055F4.CustomActPackager;
import p055F4.DefaultActPackager;
import p055F4.SceneStartPackager;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p363i3.C8495b;
import p407m3.Bus;
import p538y3.BooleanExtensions2;
import p538y3.StyleExtensions;
import p539y4.DialogInterface;
import p539y4.NavigationBackPolicy;
import p539y4.NavigationBackStack2;
import p539y4.SceneDialog;
import p552z7._Ranges;
import p555I4.SceneDialogViewModel2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C4.h, reason: use source file name */
/* JADX INFO: compiled from: SceneDialogPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 r2\u00020\u0001:\u0001+B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\r*\u00020\u00102\u0006\u0010\f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\r*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010 \u001a\u00020\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f¢\u0006\u0004\b \u0010!J\u001b\u0010#\u001a\u00020\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\"¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b&\u0010'J3\u0010+\u001a\u00020\r2\b\b\u0001\u0010(\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0)¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u00020\r2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\r0)¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\r2\u0006\u00101\u001a\u000200H\u0004¢\u0006\u0004\b2\u00103R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b+\u00104\u001a\u0004\b5\u00106R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010;R\"\u0010B\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010I\u001a\u00020C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010P\u001a\u00020J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010S\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010=\u001a\u0004\bQ\u0010?\"\u0004\bR\u0010AR\"\u0010V\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010=\u001a\u0004\bT\u0010?\"\u0004\bU\u0010AR\"\u0010Y\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010=\u001a\u0004\bW\u0010?\"\u0004\bX\u0010AR\"\u0010\\\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010=\u001a\u0004\bZ\u0010?\"\u0004\b[\u0010AR\u001e\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010]R\u001e\u0010`\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010_R\u001e\u0010b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010aR\u001e\u0010d\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010cR*\u0010j\u001a\u0012\u0012\u0004\u0012\u00020f0ej\b\u0012\u0004\u0012\u00020f`g8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b2\u0010h\u001a\u0004\b7\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010q\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010p¨\u0006s"}, m34209d2 = {"LC4/h;", "", "Landroid/app/Activity;", "activity", "", Action.NAME_ATTRIBUTE, "Lm3/e;", "bus", "<init>", "(Landroid/app/Activity;Ljava/lang/String;Lm3/e;)V", "LF4/c;", "LB4/d;", "inflater", "Le7/E;", "n", "(LF4/c;LB4/d;)V", "LF4/b;", "LB4/b;", "m", "(LF4/b;LB4/b;)V", "LA4/A;", "l", "(LA4/A;)V", "Ly4/d$c;", "Ly4/p;", "listener", "g", "(Ly4/d$c;)V", "Ly4/d$f;", IntegerTokenConverter.CONVERTER_KEY, "(Ly4/d$f;)V", "Ly4/d$a;", "f", "(Ly4/d$a;)V", "Ly4/d$e;", "h", "(Ly4/d$e;)V", "", "e", "()I", "id", "Lkotlin/Function1;", "block", "a", "(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "LF4/d;", "j", "(Lkotlin/jvm/functions/Function1;)V", "LI4/i;", NotificationCompat.CATEGORY_EVENT, "o", "(LI4/i;)V", "Landroid/app/Activity;", "c", "()Landroid/app/Activity;", "b", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "Lm3/e;", "", "Z", "getCancelableOnTouchOutside", "()Z", "setCancelableOnTouchOutside", "(Z)V", "cancelableOnTouchOutside", "Ly4/n;", "Ly4/n;", "getNavigationStackPolicy", "()Ly4/n;", "setNavigationStackPolicy", "(Ly4/n;)V", "navigationStackPolicy", "Ly4/l;", "Ly4/l;", "getNavigationBackPolicy", "()Ly4/l;", "k", "(Ly4/l;)V", "navigationBackPolicy", "getRounded", "setRounded", "rounded", "getHideNotificationPanel", "setHideNotificationPanel", "hideNotificationPanel", "getEnablePuller", "setEnablePuller", "enablePuller", "getKeepLargestSizeForCustomActs", "setKeepLargestSizeForCustomActs", "keepLargestSizeForCustomActs", "Ly4/d$c;", "onDismissListener", "Ly4/d$f;", "onShowListener", "Ly4/d$a;", "onActivityResultListener", "Ly4/d$e;", "onPermissionRequestResultListener", "Ljava/util/ArrayList;", "LF4/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "actPackagers", "LE4/j;", "p", "LE4/j;", "onStartPayload", "q", "I", "actIdsCounter", "r", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class SceneDialogPackager2 {

    /* JADX INFO: renamed from: s */
    public static final Logger2 f830s = LoggerFactory.f756a.m1215b(Reflection.m34216b(SceneDialogPackager2.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Activity activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean cancelableOnTouchOutside;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public NavigationBackStack2 navigationStackPolicy;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public NavigationBackPolicy navigationBackPolicy;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean rounded;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean hideNotificationPanel;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean enablePuller;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean keepLargestSizeForCustomActs;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public DialogInterface.c<SceneDialog> onDismissListener;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public DialogInterface.f<SceneDialog> onShowListener;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public DialogInterface.a<SceneDialog> onActivityResultListener;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public DialogInterface.e<SceneDialog> onPermissionRequestResultListener;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final ArrayList<ActPackager> actPackagers;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public SceneStartPayload onStartPayload;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public int actIdsCounter;

    public SceneDialogPackager2(Activity activity, String name, Bus bus) {
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(bus, "bus");
        this.activity = activity;
        this.name = name;
        this.bus = bus;
        this.cancelableOnTouchOutside = true;
        this.navigationStackPolicy = NavigationBackStack2.Default;
        this.navigationBackPolicy = NavigationBackPolicy.Default;
        this.rounded = BooleanExtensions2.m40364b(ContextExtensions2.m23985e(StyleExtensions.m40395c(activity, C8495b.f33086P), activity, C8495b.f33088Q), C8495b.f33173w0, false, 2, null);
        this.enablePuller = true;
        this.actPackagers = new ArrayList<>();
    }

    /* JADX INFO: renamed from: a */
    public final void m1329a(int id, String name, Function1<? super DefaultActPackager, Unit> block) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(block, "block");
        ArrayList<ActPackager> arrayList = this.actPackagers;
        DefaultActPackager defaultActPackager = new DefaultActPackager(id, name, this.activity);
        block.invoke(defaultActPackager);
        arrayList.add(defaultActPackager);
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList<ActPackager> m1330b() {
        return this.actPackagers;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Activity getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: e */
    public final int m1333e() {
        int i10 = this.actIdsCounter;
        this.actIdsCounter = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: f */
    public final void m1334f(DialogInterface.a<SceneDialog> listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.onActivityResultListener = listener;
    }

    /* JADX INFO: renamed from: g */
    public final void m1335g(DialogInterface.c<SceneDialog> listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.onDismissListener = listener;
    }

    /* JADX INFO: renamed from: h */
    public final void m1336h(DialogInterface.e<SceneDialog> listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.onPermissionRequestResultListener = listener;
    }

    /* JADX INFO: renamed from: i */
    public final void m1337i(DialogInterface.f<SceneDialog> listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.onShowListener = listener;
    }

    /* JADX INFO: renamed from: j */
    public final void m1338j(Function1<? super SceneStartPackager, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        SceneStartPackager sceneStartPackager = new SceneStartPackager();
        block.invoke(sceneStartPackager);
        this.onStartPayload = sceneStartPackager.m3174a();
    }

    /* JADX INFO: renamed from: k */
    public final void m1339k(NavigationBackPolicy navigationBackPolicy) {
        Intrinsics3.m34267g(navigationBackPolicy, "<set-?>");
        this.navigationBackPolicy = navigationBackPolicy;
    }

    /* JADX INFO: renamed from: l */
    public final void m1340l(SceneInflater sceneInflater) {
        sceneInflater.m132j(this.onShowListener, null, this.onDismissListener, this.onActivityResultListener, this.onPermissionRequestResultListener, this.hideNotificationPanel, this.rounded, this.cancelableOnTouchOutside, this.enablePuller, this.keepLargestSizeForCustomActs);
    }

    /* JADX INFO: renamed from: m */
    public final void m1341m(CustomActPackager customActPackager, CustomActInflater customActInflater) {
        customActInflater.m715i(customActPackager.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), customActPackager.getLayoutId(), customActPackager.m3163d());
    }

    /* JADX INFO: renamed from: n */
    public final void m1342n(DefaultActPackager defaultActPackager, DefaultActInflater defaultActInflater) {
        defaultActInflater.m735y(defaultActPackager.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), defaultActPackager.getTitle(), defaultActPackager.m3169h(), defaultActPackager.getPreview(), defaultActPackager.getCustomView(), defaultActPackager.getButtons());
    }

    /* JADX INFO: renamed from: o */
    public final void m1343o(SceneDialogViewModel2 event) {
        Intrinsics3.m34267g(event, "event");
        ArrayList<ActPackager> arrayList = this.actPackagers;
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(arrayList, 10)), 16));
        Iterator<T> it = arrayList.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ActPackager actPackager = (ActPackager) next;
            for (Object obj2 : event.m6300a()) {
                if (((ActInflater) obj2).getId() == actPackager.getId()) {
                    obj = obj2;
                    break;
                }
            }
            linkedHashMap.put(next, (ActInflater) obj);
        }
        if (linkedHashMap.values().contains(null) || linkedHashMap.size() != this.actPackagers.size() || this.actPackagers.size() != event.m6300a().size()) {
            throw new IllegalArgumentException("Wrong count of inflaters");
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ActPackager actPackager2 = (ActPackager) entry.getKey();
            ActInflater actInflater = (ActInflater) entry.getValue();
            if ((actPackager2 instanceof DefaultActPackager) && (actInflater instanceof DefaultActInflater)) {
                m1342n((DefaultActPackager) actPackager2, (DefaultActInflater) actInflater);
            } else {
                if (!(actPackager2 instanceof CustomActPackager) || !(actInflater instanceof CustomActInflater)) {
                    throw new IllegalArgumentException("Wrong packager-inflater pair: " + actPackager2.getClass() + " to " + (actInflater != null ? actInflater.getClass() : null));
                }
                m1341m((CustomActPackager) actPackager2, (CustomActInflater) actInflater);
            }
        }
        event.m6306g().invoke(this.onStartPayload);
        event.m6305f().invoke(this.navigationStackPolicy);
        event.m6304e().invoke(this.navigationBackPolicy);
        m1340l(event.getSceneInflater());
    }
}
