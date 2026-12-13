package com.adguard.android.p298ui.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p061G0.NotificationManager;
import p090J.CheckHttpsCaEvent;
import p090J.HttpsFilteringManager;
import p090J.SecurityCertificateType;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p407m3.Bus;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: HttpsCaInstallationActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*"}, m34209d2 = {"Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "throwable", "t", "(Ljava/lang/Throwable;)V", "LJ/i;", "e", "Le7/g;", "r", "()LJ/i;", "httpsFilteringManager", "LG0/c;", IntegerTokenConverter.CONVERTER_KEY, "s", "()LG0/c;", "notificationManager", "Lm3/e;", "j", "q", "()Lm3/e;", "bus", "LJ/q;", "k", "LJ/q;", "securityCaType", "l", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpsCaInstallationActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: m */
    public static final AsyncLoggerDecorator f16159m = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(HttpsCaInstallationActivity.class)));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 httpsFilteringManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy5 notificationManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public SecurityCertificateType securityCaType;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.HttpsCaInstallationActivity$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4550b extends Lambda implements InterfaceC10177a<HttpsFilteringManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16164e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4550b(String str) {
            super(0);
            this.f16164e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [J.i, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final HttpsFilteringManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(HttpsFilteringManager.class), this.f16164e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.HttpsCaInstallationActivity$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4551c extends Lambda implements InterfaceC10177a<NotificationManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16165e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4551c(String str) {
            super(0);
            this.f16165e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [G0.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final NotificationManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(NotificationManager.class), this.f16165e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.HttpsCaInstallationActivity$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4552d extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16166e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4552d(String str) {
            super(0);
            this.f16166e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f16166e);
        }
    }

    public HttpsCaInstallationActivity() {
        DI di = DI.f41138a;
        this.httpsFilteringManager = LazyJVM.m27662b(new C4550b(null));
        this.notificationManager = LazyJVM.m27662b(new C4551c(null));
        this.bus = LazyJVM.m27662b(new C4552d(null));
        this.securityCaType = SecurityCertificateType.Personal;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p561activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 123 && resultCode == -1) {
            m17222q().mo35001a(Reflection.m34216b(CheckHttpsCaEvent.class), CheckHttpsCaEvent.f5536a);
            m17223r().mo6563R7(true);
            setResult(-1);
        }
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p561activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Serializable serializableExtra = getIntent().getSerializableExtra("cert_type");
        if (serializableExtra != null) {
            SecurityCertificateType securityCertificateType = serializableExtra instanceof SecurityCertificateType ? (SecurityCertificateType) serializableExtra : null;
            if (securityCertificateType == null) {
                securityCertificateType = SecurityCertificateType.Personal;
            }
            this.securityCaType = securityCertificateType;
        }
        try {
            Intent intentMo6568V7 = m17223r().mo6568V7(this.securityCaType);
            if (intentMo6568V7 == null) {
                m17225t(new Throwable("Intent must not be null"));
            } else {
                startActivityForResult(intentMo6568V7, 123);
            }
        } catch (Throwable th) {
            m17225t(th);
        }
    }

    /* JADX INFO: renamed from: q */
    public final Bus m17222q() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final HttpsFilteringManager m17223r() {
        return (HttpsFilteringManager) this.httpsFilteringManager.getValue();
    }

    /* JADX INFO: renamed from: s */
    public final NotificationManager m17224s() {
        return (NotificationManager) this.notificationManager.getValue();
    }

    /* JADX INFO: renamed from: t */
    public final void m17225t(Throwable throwable) {
        f16159m.warn("Failed to install HTTPS CA", throwable);
        NotificationManager.m3666P(m17224s(), C7996l.f29359Td, false, 2, null);
        finish();
    }
}
