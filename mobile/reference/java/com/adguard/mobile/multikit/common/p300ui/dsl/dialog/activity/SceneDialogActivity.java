package com.adguard.mobile.multikit.common.p300ui.dsl.dialog.activity;

import android.content.Intent;
import androidx.p561activity.ComponentActivity;
import androidx.p562lifecycle.ViewModelLazy;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p035D4.Acts2;
import p323e7.Lazy5;
import p323e7.Unit;
import p343g5.FileManagerWrapper;
import p363i3.C8500g;
import p488t7.InterfaceC10177a;
import p506v3.ActivityExtensions3;
import p506v3.ActivityViewModelLazy4;
import p506v3.ActivityViewModelLazy5;
import p539y4.DialogInterface;
import p539y4.SceneDialog;
import p555I4.SceneDialogViewModel3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: SceneDialogActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0016\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001\u0019B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity;", "Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;", "Ly4/p;", "LI4/k;", "<init>", "()V", "Le7/E;", "dismiss", "X", "Landroid/content/Intent;", "intent", "", "h0", "(Landroid/content/Intent;)Z", "", "id", "e", "(I)V", "a", "requestCode", "h", "a0", "V", "()I", "z", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class SceneDialogActivity extends AbstractDialogActivity<SceneDialog, SceneDialogViewModel3> implements SceneDialog {

    /* JADX INFO: renamed from: A */
    public static final AsyncLoggerDecorator f25172A = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(SceneDialogActivity.class)));

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$a */
    /* JADX INFO: compiled from: SceneDialogActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/activity/ComponentActivity;", "Le7/g;", "LI4/k;", "a", "(Landroidx/activity/ComponentActivity;)Le7/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6836a extends Lambda implements Function1<ComponentActivity, Lazy5<? extends SceneDialogViewModel3>> {

        /* JADX INFO: renamed from: e */
        public static final C6836a f25174e = new C6836a();

        public C6836a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Lazy5<SceneDialogViewModel3> invoke(ComponentActivity componentActivity) {
            Intrinsics3.m34267g(componentActivity, "$this$null");
            return new ViewModelLazy(Reflection.m34216b(SceneDialogViewModel3.class), new ActivityViewModelLazy4(componentActivity), new ActivityExtensions3(null), new ActivityViewModelLazy5(null, componentActivity));
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$c */
    /* JADX INFO: compiled from: SceneDialogActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6838c extends Lambda implements InterfaceC10177a<Unit> {
        public C6838c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DialogInterface.c<SceneDialog> cVarM6327z = SceneDialogActivity.this.m23899W().m6327z();
            if (cVarM6327z != null) {
                cVarM6327z.mo698a(SceneDialogActivity.this);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$d */
    /* JADX INFO: compiled from: SceneDialogActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6839d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$d$a */
        /* JADX INFO: compiled from: SceneDialogActivity.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SceneDialogActivity f25177e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SceneDialogActivity sceneDialogActivity) {
                super(0);
                this.f25177e = sceneDialogActivity;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                DialogInterface.c<SceneDialog> cVarM6327z = this.f25177e.m23899W().m6327z();
                if (cVarM6327z != null) {
                    cVarM6327z.mo698a(this.f25177e);
                }
            }
        }

        public C6839d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SceneDialogActivity sceneDialogActivity = SceneDialogActivity.this;
            sceneDialogActivity.m23896O(0L, new a(sceneDialogActivity));
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$e */
    /* JADX INFO: compiled from: SceneDialogActivity.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6840e extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
        public C6840e(Object obj) {
            super(0, obj, SceneDialogActivity.class, "dismiss", "dismiss()V", 0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((SceneDialogActivity) this.receiver).dismiss();
        }
    }

    public SceneDialogActivity() {
        super(C6836a.f25174e);
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.dsl.dialog.activity.AbstractDialogActivity
    /* JADX INFO: renamed from: V */
    public int mo23875V() {
        return C8500g.f33296v;
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.dsl.dialog.activity.AbstractDialogActivity
    /* JADX INFO: renamed from: X */
    public void mo23876X() {
        m23899W().m6325x(m23898U(), this);
    }

    @Override // p539y4.SceneDialog
    /* JADX INFO: renamed from: a */
    public void mo23880a() {
        m23899W().m6325x(m23898U(), this);
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.dsl.dialog.activity.AbstractDialogActivity
    /* JADX INFO: renamed from: a0 */
    public void mo23877a0() {
        m23899W().m6321C(m23898U(), this, new C6839d());
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.dsl.dialog.activity.AbstractDialogActivity, p539y4.DialogInterface
    public void dismiss() {
        AbstractDialogActivity.m23890P(this, 0L, new C6838c(), 1, null);
    }

    @Override // p539y4.SceneDialog
    /* JADX INFO: renamed from: e */
    public void mo23881e(int id) {
        m23899W().m6320A(m23898U(), this, id);
    }

    @Override // p539y4.SceneDialog
    /* JADX INFO: renamed from: h */
    public void mo23882h(int requestCode) {
        FileManagerWrapper.f32338a.m29009g(this, requestCode);
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.dsl.dialog.activity.AbstractDialogActivity
    /* JADX INFO: renamed from: h0 */
    public boolean mo23878h0(Intent intent) {
        Intrinsics3.m34267g(intent, "intent");
        m23899W().m6324F(new C6840e(this));
        if (m23899W().mo6282i()) {
            return true;
        }
        long longExtra = intent.getLongExtra("timestamp", -1L);
        AsyncLoggerDecorator asyncLoggerDecorator = f25172A;
        asyncLoggerDecorator.debug("Dialog Confirmation code is " + longExtra);
        Serializable serializableExtra = intent.getSerializableExtra("scenes");
        Acts2 acts2 = null;
        ArrayList arrayList = serializableExtra instanceof ArrayList ? (ArrayList) serializableExtra : null;
        if (arrayList != null) {
            acts2 = new Acts2(arrayList);
            asyncLoggerDecorator.debug("Requested dialog scenes are " + acts2);
        }
        if (longExtra != -1 && acts2 != null) {
            m23899W().m6283j(intent.getStringExtra("dialog_name"));
            m23899W().m6323E(longExtra, acts2, this);
        }
        return m23899W().mo6282i();
    }
}
