package com.adguard.mobile.multikit.common.p274ui.embryo.symbiote.utils;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.embryo.symbiote.utils.RecreateSupportActivity;
import p012B2.ColorExtensions;
import p016B6.InterfaceC0107a;
import p175T3.ListenerExtensions;
import p362l2.C6502b;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.ChannelExtensions;
import p402p2.Threading;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: RecreateSupportActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00102\u00020\u0001:\u0004\u0011\r\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003R\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/embryo/symbiote/utils/RecreateSupportActivity;", "Landroid/app/Activity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lm6/E;", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Lp2/e;", "e", "Lm6/g;", "b", "()Lp2/e;", "bus", IntegerTokenConverter.CONVERTER_KEY, "a", "c", DateTokenConverter.CONVERTER_KEY, "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class RecreateSupportActivity extends Activity {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RecreateSupportActivity.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/embryo/symbiote/utils/RecreateSupportActivity$a;", "", "<init>", "()V", "Landroid/app/Activity;", "Lp2/e;", "bus", "Lm6/E;", "a", "(Landroid/app/Activity;Lp2/e;)V", "", "NEED_POST_KIT_RECREATE_PHASE3_KEY", "Ljava/lang/String;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$a$a */
        /* JADX INFO: compiled from: RecreateSupportActivity.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Bus f10923e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Threading f10924i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Activity f10925j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Bus bus, Threading threading, Activity activity) {
                super(0);
                this.f10923e = bus;
                this.f10924i = threading;
                this.f10925j = activity;
            }

            /* JADX INFO: renamed from: b */
            public static final void m12028b(Activity this_recreateWithRecreateSupportActivity) {
                Intrinsics.m19859f(this_recreateWithRecreateSupportActivity, "$this_recreateWithRecreateSupportActivity");
                this_recreateWithRecreateSupportActivity.getIntent().putExtra("NEED_POST_KIT_RECREATE_PHASE3_KEY", true);
                this_recreateWithRecreateSupportActivity.recreate();
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ChannelExtensions.m23033a(this.f10923e, this.f10924i.getBackground(), 5000L, new KClass[]{Reflection.m19809b(C4273c.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : null);
                final Activity activity = this.f10925j;
                activity.runOnUiThread(new Runnable() { // from class: R3.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        RecreateSupportActivity.Companion.a.m12028b(activity);
                    }
                });
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final void m12026a(Activity activity, Bus bus) {
            Intrinsics.m19859f(activity, "<this>");
            Intrinsics.m19859f(bus, "bus");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(displayMetrics.widthPixels, displayMetrics.heightPixels, Bitmap.Config.ARGB_8888);
            Intrinsics.m19858e(bitmapCreateBitmap, "createBitmap(...)");
            activity.getWindow().getDecorView().draw(new Canvas(bitmapCreateBitmap));
            bus.mo23020b(Reflection.m19809b(KitRecreatePhase1.class), new KitRecreatePhase1(bitmapCreateBitmap, ColorExtensions.m275a(activity, C6502b.f16945a)));
            activity.overridePendingTransition(0, 0);
            activity.startActivity(new Intent(activity, (Class<?>) RecreateSupportActivity.class));
            activity.overridePendingTransition(0, 0);
            Threading threading = (Threading) DI.f21784a.m26163f(Reflection.m19809b(Threading.class), null);
            threading.getBackground().mo22949a(new a(bus, threading, activity));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$b, reason: from toString */
    /* JADX INFO: compiled from: RecreateSupportActivity.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/embryo/symbiote/utils/RecreateSupportActivity$b;", "", "Landroid/graphics/Bitmap;", "bitmap", "", TypedValues.Custom.S_COLOR, "<init>", "(Landroid/graphics/Bitmap;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "I", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class KitRecreatePhase1 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Bitmap bitmap;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int color;

        public KitRecreatePhase1(Bitmap bitmap, int i9) {
            Intrinsics.m19859f(bitmap, "bitmap");
            this.bitmap = bitmap;
            this.color = i9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getColor() {
            return this.color;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KitRecreatePhase1)) {
                return false;
            }
            KitRecreatePhase1 kitRecreatePhase1 = (KitRecreatePhase1) other;
            return Intrinsics.m19854a(this.bitmap, kitRecreatePhase1.bitmap) && this.color == kitRecreatePhase1.color;
        }

        public int hashCode() {
            return (this.bitmap.hashCode() * 31) + Integer.hashCode(this.color);
        }

        public String toString() {
            return "KitRecreatePhase1(bitmap=" + this.bitmap + ", color=" + this.color + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$c */
    /* JADX INFO: compiled from: RecreateSupportActivity.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/embryo/symbiote/utils/RecreateSupportActivity$c;", "", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C4273c {

        /* JADX INFO: renamed from: a */
        public static final C4273c f10928a = new C4273c();
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$d */
    /* JADX INFO: compiled from: RecreateSupportActivity.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/embryo/symbiote/utils/RecreateSupportActivity$d;", "", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C4274d {

        /* JADX INFO: renamed from: a */
        public static final C4274d f10929a = new C4274d();
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e */
    /* JADX INFO: compiled from: RecreateSupportActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/widget/ImageView;", "it", "Lm6/E;", "a", "(Landroid/widget/ImageView;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4275e extends Lambda implements Function1<ImageView, Unit> {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e$a */
        /* JADX INFO: compiled from: RecreateSupportActivity.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RecreateSupportActivity f10931e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Threading f10932i;

            /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RecreateSupportActivity.kt */
            @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7790a extends Lambda implements InterfaceC0107a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ RecreateSupportActivity f10933e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7790a(RecreateSupportActivity recreateSupportActivity) {
                    super(0);
                    this.f10933e = recreateSupportActivity;
                }

                @Override // p016B6.InterfaceC0107a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f18551a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f10933e.m12025b().mo23020b(Reflection.m19809b(C4273c.class), C4273c.f10928a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RecreateSupportActivity recreateSupportActivity, Threading threading) {
                super(0);
                this.f10931e = recreateSupportActivity;
                this.f10932i = threading;
            }

            /* JADX INFO: renamed from: b */
            public static final void m12033b(RecreateSupportActivity this$0) {
                Intrinsics.m19859f(this$0, "this$0");
                this$0.finish();
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ChannelExtensions.m23033a(this.f10931e.m12025b(), this.f10932i.getBackground(), 5000L, new KClass[]{Reflection.m19809b(C4274d.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new C7790a(this.f10931e));
                final RecreateSupportActivity recreateSupportActivity = this.f10931e;
                recreateSupportActivity.runOnUiThread(new Runnable() { // from class: R3.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        RecreateSupportActivity.C4275e.a.m12033b(recreateSupportActivity);
                    }
                });
            }
        }

        public C4275e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m12031a(ImageView it) {
            Intrinsics.m19859f(it, "it");
            Threading threading = (Threading) DI.f21784a.m26163f(Reflection.m19809b(Threading.class), null);
            threading.getBackground().mo22949a(new a(RecreateSupportActivity.this, threading));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            m12031a(imageView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4276f extends Lambda implements InterfaceC0107a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10934e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4276f(String str) {
            super(0);
            this.f10934e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.e] */
        @Override // p016B6.InterfaceC0107a
        public final Bus invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Bus.class), this.f10934e);
        }
    }

    public RecreateSupportActivity() {
        DI di = DI.f21784a;
        this.bus = LazyJVM.m21605a(new C4276f(null));
    }

    /* JADX INFO: renamed from: b */
    public final Bus m12025b() {
        return (Bus) this.bus.getValue();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        KitRecreatePhase1 kitRecreatePhase1 = (KitRecreatePhase1) ChannelExtensions.m23033a(m12025b(), ((Threading) DI.f21784a.m26163f(Reflection.m19809b(Threading.class), null)).getBackground(), 1000L, new KClass[]{Reflection.m19809b(KitRecreatePhase1.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : true, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : null);
        if (kitRecreatePhase1 == null) {
            m12025b().mo23020b(Reflection.m19809b(C4273c.class), C4273c.f10928a);
            super.onCreate(savedInstanceState);
            finish();
            return;
        }
        Window window = getWindow();
        if (window != null) {
            window.setNavigationBarColor(kitRecreatePhase1.getColor());
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setStatusBarColor(kitRecreatePhase1.getColor());
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setBackgroundDrawable(new ColorDrawable(kitRecreatePhase1.getColor()));
        }
        super.onCreate(savedInstanceState);
        ImageView imageView = new ImageView(this);
        imageView.setImageBitmap(kitRecreatePhase1.getBitmap());
        View decorView = getWindow().getDecorView();
        Intrinsics.m19857d(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) decorView).addView(imageView, new ViewGroup.LayoutParams(-1, -1));
        ListenerExtensions.m6314b(imageView, new C4275e());
    }

    @Override // android.app.Activity
    public void onBackPressed() {
    }
}
