package com.adguard.mobile.multikit.common.p274ui.dsl.dialog.p275tv;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import p012B2.ColorExtensions;
import p016B6.InterfaceC0107a;
import p067H3.TvDialogCloseEvent;
import p067H3.TvDialogOpenAnimationFinishedEvent;
import p148Q3.SymbioticActivity;
import p362l2.C6502b;
import p362l2.C6505e;
import p362l2.C6506f;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p402p2.Bus;
import p432s2.Subscription2;
import p492y2.DI;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDialogBackgroundActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R$\u0010'\u001a\u0012\u0012\u0004\u0012\u00020#0\"j\b\u0012\u0004\u0012\u00020#`$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogBackgroundActivity;", "LQ3/d;", "<init>", "()V", "", "E", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "Lm6/E;", "k", "(Landroid/os/Bundle;)V", "onDestroy", "LH3/a;", NotificationCompat.CATEGORY_EVENT, "C", "(LH3/a;)V", "LH3/c;", "D", "(LH3/c;)V", "Lp2/e;", "q", "Lm6/g;", "u", "()Lp2/e;", "bus", "Landroid/view/ViewGroup;", "r", "Landroid/view/ViewGroup;", "dialogContainer", "", "s", "J", "code", "Ljava/util/ArrayList;", "Ls2/a;", "Lkotlin/collections/ArrayList;", "t", "Ljava/util/ArrayList;", "subscriptions", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogBackgroundActivity extends SymbioticActivity {

    /* JADX INFO: renamed from: v */
    public static final AsyncLoggerDecorator f10901v = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(TvDialogBackgroundActivity.class)));

    /* JADX INFO: renamed from: w */
    @AttrRes
    public static final int f10902w = C6502b.f16944Z;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public ViewGroup dialogContainer;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public long code;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$b */
    /* JADX INFO: compiled from: TvDialogBackgroundActivity.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4265b extends FunctionReferenceImpl implements Function1<TvDialogOpenAnimationFinishedEvent, Unit> {
        public C4265b(Object obj) {
            super(1, obj, TvDialogBackgroundActivity.class, "onTvDialogOpenAnimationFinishedEvent", "onTvDialogOpenAnimationFinishedEvent(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/event/TvDialogOpenAnimationFinishedEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvDialogOpenAnimationFinishedEvent tvDialogOpenAnimationFinishedEvent) {
            m12003t(tvDialogOpenAnimationFinishedEvent);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m12003t(TvDialogOpenAnimationFinishedEvent p9) {
            Intrinsics.m19859f(p9, "p0");
            ((TvDialogBackgroundActivity) this.receiver).m12002D(p9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$c */
    /* JADX INFO: compiled from: TvDialogBackgroundActivity.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4266c extends FunctionReferenceImpl implements Function1<TvDialogCloseEvent, Unit> {
        public C4266c(Object obj) {
            super(1, obj, TvDialogBackgroundActivity.class, "onTvDialogCloseEvent", "onTvDialogCloseEvent(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/event/TvDialogCloseEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvDialogCloseEvent tvDialogCloseEvent) {
            m12004t(tvDialogCloseEvent);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m12004t(TvDialogCloseEvent p9) {
            Intrinsics.m19859f(p9, "p0");
            ((TvDialogBackgroundActivity) this.receiver).m12001C(p9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4267d extends Lambda implements InterfaceC0107a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10907e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4267d(String str) {
            super(0);
            this.f10907e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.e] */
        @Override // p016B6.InterfaceC0107a
        public final Bus invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Bus.class), this.f10907e);
        }
    }

    public TvDialogBackgroundActivity() {
        DI di = DI.f21784a;
        this.bus = LazyJVM.m21605a(new C4267d(null));
        this.subscriptions = new ArrayList<>();
    }

    /* JADX INFO: renamed from: E */
    private final boolean m11999E() {
        TypedValue typedValue = new TypedValue();
        Resources.Theme theme = getApplicationContext().getTheme();
        int i9 = f10902w;
        if (theme.resolveAttribute(i9, typedValue, true)) {
            setTheme(typedValue.data);
            return true;
        }
        f10901v.warn("Can't resolve the " + i9 + " attribute, finish and return");
        return false;
    }

    /* JADX INFO: renamed from: u */
    private final Bus m12000u() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: C */
    public final void m12001C(TvDialogCloseEvent event) {
        if (event.getConfirmationCode() != this.code) {
            return;
        }
        ViewGroup viewGroup = this.dialogContainer;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        finish();
    }

    /* JADX INFO: renamed from: D */
    public final void m12002D(TvDialogOpenAnimationFinishedEvent event) {
        ViewGroup viewGroup;
        if (event.getConfirmationCode() == this.code && (viewGroup = this.dialogContainer) != null) {
            viewGroup.setVisibility(0);
        }
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: k */
    public void mo5421k(Bundle savedInstanceState) {
        super.mo5421k(savedInstanceState);
        if (!m11999E()) {
            finish();
            return;
        }
        this.code = getIntent().getLongExtra("timestamp", 0L);
        getWindow().setBackgroundDrawable(new ColorDrawable(ColorExtensions.m275a(this, C6502b.f16943Y)));
        setContentView(C6506f.f17082j);
        this.dialogContainer = (ViewGroup) findViewById(C6505e.f17043i);
        this.subscriptions.add(m12000u().mo23021c(Reflection.m19809b(TvDialogOpenAnimationFinishedEvent.class), true, false, true, new C4265b(this)));
        this.subscriptions.add(m12000u().mo23021c(Reflection.m19809b(TvDialogCloseEvent.class), true, false, true, new C4266c(this)));
        ViewGroup viewGroup = this.dialogContainer;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Bus.a.m23025b(m12000u(), this.subscriptions, false, 2, null);
    }
}
