package com.adguard.mobile.multikit.common.p300ui.dsl.dialog.p301tv;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p075H4.TvDialogCloseEvent;
import p075H4.TvDialogOpenAnimationFinishedEvent;
import p195T4.SymbioticActivity;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p363i3.C8495b;
import p363i3.C8499f;
import p363i3.C8500g;
import p407m3.Bus;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p538y3.ColorExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDialogBackgroundActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\"0!j\b\u0012\u0004\u0012\u00020\"`#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogBackgroundActivity;", "LT4/d;", "<init>", "()V", "", "M", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "r", "(Landroid/os/Bundle;)V", "onDestroy", "LH4/a;", NotificationCompat.CATEGORY_EVENT, "K", "(LH4/a;)V", "LH4/c;", "L", "(LH4/c;)V", "Lm3/e;", "q", "Le7/g;", "B", "()Lm3/e;", "bus", "Landroid/view/ViewGroup;", "Landroid/view/ViewGroup;", "dialogContainer", "", "s", "J", "code", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "t", "Ljava/util/ArrayList;", "subscriptions", "u", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TvDialogBackgroundActivity extends SymbioticActivity {

    /* JADX INFO: renamed from: v */
    public static final AsyncLoggerDecorator f25220v = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(TvDialogBackgroundActivity.class)));

    /* JADX INFO: renamed from: w */
    @AttrRes
    public static final int f25221w = C8495b.f33136j0;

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
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6855b extends FunctionReferenceImpl implements Function1<TvDialogOpenAnimationFinishedEvent, Unit> {
        public C6855b(Object obj) {
            super(1, obj, TvDialogBackgroundActivity.class, "onTvDialogOpenAnimationFinishedEvent", "onTvDialogOpenAnimationFinishedEvent(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/event/TvDialogOpenAnimationFinishedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m23938b(TvDialogOpenAnimationFinishedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((TvDialogBackgroundActivity) this.receiver).m23937L(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvDialogOpenAnimationFinishedEvent tvDialogOpenAnimationFinishedEvent) {
            m23938b(tvDialogOpenAnimationFinishedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$c */
    /* JADX INFO: compiled from: TvDialogBackgroundActivity.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6856c extends FunctionReferenceImpl implements Function1<TvDialogCloseEvent, Unit> {
        public C6856c(Object obj) {
            super(1, obj, TvDialogBackgroundActivity.class, "onTvDialogCloseEvent", "onTvDialogCloseEvent(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/event/TvDialogCloseEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m23939b(TvDialogCloseEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((TvDialogBackgroundActivity) this.receiver).m23936K(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvDialogCloseEvent tvDialogCloseEvent) {
            m23939b(tvDialogCloseEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6857d extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f25226e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6857d(String str) {
            super(0);
            this.f25226e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f25226e);
        }
    }

    public TvDialogBackgroundActivity() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C6857d(null));
        this.subscriptions = new ArrayList<>();
    }

    /* JADX INFO: renamed from: B */
    private final Bus m23932B() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: M */
    private final boolean m23935M() {
        TypedValue typedValue = new TypedValue();
        Resources.Theme theme = getApplicationContext().getTheme();
        int i10 = f25221w;
        if (theme.resolveAttribute(i10, typedValue, true)) {
            setTheme(typedValue.data);
            return true;
        }
        f25220v.warn("Can't resolve the " + i10 + " attribute, finish and return");
        return false;
    }

    /* JADX INFO: renamed from: K */
    public final void m23936K(TvDialogCloseEvent event) {
        if (event.getConfirmationCode() != this.code) {
            return;
        }
        ViewGroup viewGroup = this.dialogContainer;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        finish();
    }

    /* JADX INFO: renamed from: L */
    public final void m23937L(TvDialogOpenAnimationFinishedEvent event) {
        ViewGroup viewGroup;
        if (event.getConfirmationCode() == this.code && (viewGroup = this.dialogContainer) != null) {
            viewGroup.setVisibility(0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Bus.a.m35008c(m23932B(), this.subscriptions, false, 2, null);
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        super.mo11517r(savedInstanceState);
        if (!m23935M()) {
            finish();
            return;
        }
        this.code = getIntent().getLongExtra("timestamp", 0L);
        getWindow().setBackgroundDrawable(new ColorDrawable(ColorExtensions.m40365a(this, C8495b.f33133i0)));
        setContentView(C8500g.f33249C);
        this.dialogContainer = (ViewGroup) findViewById(C8499f.f33228h);
        this.subscriptions.add(m23932B().mo35002b(Reflection.m34216b(TvDialogOpenAnimationFinishedEvent.class), true, false, true, new C6855b(this)));
        this.subscriptions.add(m23932B().mo35002b(Reflection.m34216b(TvDialogCloseEvent.class), true, false, true, new C6856c(this)));
        ViewGroup viewGroup = this.dialogContainer;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }
}
