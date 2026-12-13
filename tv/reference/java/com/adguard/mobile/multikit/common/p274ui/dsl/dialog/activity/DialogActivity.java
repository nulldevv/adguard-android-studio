package com.adguard.mobile.multikit.common.p274ui.dsl.dialog.activity;

import android.content.Intent;
import androidx.p515activity.ComponentActivity;
import androidx.p516lifecycle.ViewModelLazy;
import java.io.Serializable;
import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p376m6.Unit;
import p492y2.ActivityExtensions2;
import p492y2.ActivityViewModelLazy4;
import p492y2.ActivityViewModelLazy5;
import p503z3.Dialog;
import p503z3.DialogType;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p510I3.DialogViewModel6;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: DialogActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001\u0013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/DialogActivity;", "Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;", "Lz3/b;", "LI3/g;", "<init>", "()V", "Lm6/E;", "dismiss", "P", "Landroid/content/Intent;", "intent", "", "Z", "(Landroid/content/Intent;)Z", "S", "", "N", "()I", "z", "b", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class DialogActivity extends AbstractDialogActivity<Dialog, DialogViewModel6> implements Dialog {

    /* JADX INFO: renamed from: A */
    public static final AsyncLoggerDecorator f10847A = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(DialogActivity.class)));

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$a */
    /* JADX INFO: compiled from: DialogActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/activity/ComponentActivity;", "Lm6/g;", "LI3/g;", "a", "(Landroidx/activity/ComponentActivity;)Lm6/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4240a extends Lambda implements Function1<ComponentActivity, Lazy5<? extends DialogViewModel6>> {

        /* JADX INFO: renamed from: e */
        public static final C4240a f10849e = new C4240a();

        public C4240a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Lazy5<DialogViewModel6> invoke(ComponentActivity componentActivity) {
            Intrinsics.m19859f(componentActivity, "$this$null");
            return new ViewModelLazy(Reflection.m19809b(DialogViewModel6.class), new ActivityViewModelLazy4(componentActivity), new ActivityExtensions2(null), new ActivityViewModelLazy5(null, componentActivity));
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$c */
    /* JADX INFO: compiled from: DialogActivity.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4242c extends Lambda implements InterfaceC0107a<Unit> {
        public C4242c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DialogActivity.this.m11965O().m2422o();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$d */
    /* JADX INFO: compiled from: DialogActivity.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4243d extends FunctionReferenceImpl implements InterfaceC0107a<Unit> {
        public C4243d(Object obj) {
            super(0, obj, DialogActivity.class, "dismiss", "dismiss()V", 0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((DialogActivity) this.receiver).dismiss();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$e */
    /* JADX INFO: compiled from: DialogActivity.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4244e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$e$a */
        /* JADX INFO: compiled from: DialogActivity.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DialogActivity f10852e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DialogActivity dialogActivity) {
                super(0);
                this.f10852e = dialogActivity;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f10852e.m11965O().m2422o();
            }
        }

        public C4244e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DialogActivity dialogActivity = DialogActivity.this;
            dialogActivity.m11962G(0L, new a(dialogActivity));
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$f */
    /* JADX INFO: compiled from: DialogActivity.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4245f extends FunctionReferenceImpl implements InterfaceC0107a<Unit> {
        public C4245f(Object obj) {
            super(0, obj, DialogActivity.class, "dismiss", "dismiss()V", 0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((DialogActivity) this.receiver).dismiss();
        }
    }

    public DialogActivity() {
        super(C4240a.f10849e);
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.dsl.dialog.activity.AbstractDialogActivity
    /* JADX INFO: renamed from: N */
    public int mo11944N() {
        return m11965O().m2421n().getLayoutId();
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.dsl.dialog.activity.AbstractDialogActivity
    /* JADX INFO: renamed from: P */
    public void mo11945P() {
        dismiss();
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.dsl.dialog.activity.AbstractDialogActivity
    /* JADX INFO: renamed from: S */
    public void mo11946S() {
        m11965O().m2421n().mo309o(m11964M(), this, new C4243d(this), new C4244e());
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.dsl.dialog.activity.AbstractDialogActivity
    /* JADX INFO: renamed from: Z */
    public boolean mo11947Z(Intent intent) {
        Intrinsics.m19859f(intent, "intent");
        m11965O().m2425r(new C4245f(this));
        if (m11965O().mo2413i()) {
            return true;
        }
        long longExtra = intent.getLongExtra("timestamp", -1L);
        AsyncLoggerDecorator asyncLoggerDecorator = f10847A;
        asyncLoggerDecorator.debug("Dialog Confirmation code is " + longExtra);
        Serializable serializableExtra = intent.getSerializableExtra("dialog_type");
        DialogType dialogType = null;
        DialogType dialogType2 = serializableExtra instanceof DialogType ? (DialogType) serializableExtra : null;
        if (dialogType2 != null) {
            asyncLoggerDecorator.debug("Requested dialog type is " + dialogType2);
            dialogType = dialogType2;
        }
        if (longExtra == -1 || dialogType == null) {
            return m11965O().mo2413i();
        }
        m11965O().m2414j(intent.getStringExtra("dialog_name"));
        m11965O().m2424q(longExtra, dialogType, this);
        return true;
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.dsl.dialog.activity.AbstractDialogActivity, p503z3.DialogInterface
    public void dismiss() {
        AbstractDialogActivity.m11955H(this, 0L, new C4242c(), 1, null);
    }
}
