package com.adguard.kit.integration;

import android.os.Bundle;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p319e3.Utils3;
import p323e7.Unit;
import p407m3.KitReportingExecution;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p528x3.BundleExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.kit.integration.a, reason: use source file name */
/* JADX INFO: compiled from: Listener.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 \"2\u00020\u0001:\u0001#BS\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\f\u0010\rB[\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\n\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\f\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00062\b\b\u0001\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\b2\b\b\u0001\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\b2\b\b\u0001\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006$"}, m34209d2 = {"Lcom/adguard/kit/integration/a;", "Lcom/adguard/kit/integration/c$a;", "Lm3/L;", "singleThread", "Lkotlin/Function1;", "", "Landroid/os/Bundle;", "provideBundleSync", "Le7/E;", "onQueryDataChanged", "Lkotlin/Function2;", "onBundleReceived", "<init>", "(Lm3/L;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "", "prefixForSingleThread", "Lm3/N;", "threading", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lm3/N;)V", "query", IntegerTokenConverter.CONVERTER_KEY, "(B)Landroid/os/Bundle;", "h0", "(B)V", "bundle", "x", "(BLandroid/os/Bundle;)V", "c", "Lm3/L;", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "e", "f", "Lkotlin/jvm/functions/Function2;", "g", "a", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Listener2 extends MegazordListener.a {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f25007h = LoggerFactory.f756a.m1215b(Reflection.m34216b(Listener2.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<Byte, Bundle> provideBundleSync;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function1<Byte, Unit> onQueryDataChanged;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Function2<Byte, Bundle, Unit> onBundleReceived;

    /* JADX INFO: renamed from: com.adguard.kit.integration.a$b */
    /* JADX INFO: compiled from: Listener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ byte f25013i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Bundle f25014j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(byte b10, Bundle bundle) {
            super(0);
            this.f25013i = b10;
            this.f25014j = bundle;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Listener2.f25007h.info("Request 'react to received bundle' is starting to process...");
            Listener2.this.onBundleReceived.mo40893invoke(Byte.valueOf(this.f25013i), this.f25014j);
            Listener2.f25007h.info("Request processing is finished");
        }
    }

    /* JADX INFO: renamed from: com.adguard.kit.integration.a$c */
    /* JADX INFO: compiled from: Listener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ byte f25016i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(byte b10) {
            super(0);
            this.f25016i = b10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Listener2.f25007h.info("Request 'react to query data changed' is starting to process...");
            Listener2.this.onQueryDataChanged.invoke(Byte.valueOf(this.f25016i));
            Listener2.f25007h.info("Request processing is finished");
        }
    }

    /* JADX INFO: renamed from: com.adguard.kit.integration.a$d */
    /* JADX INFO: compiled from: Listener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "Landroid/os/Bundle;", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d extends Lambda implements InterfaceC10177a<Bundle> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ byte f25018i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(byte b10) {
            super(0);
            this.f25018i = b10;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Bundle invoke() {
            Listener2.f25007h.info("Request 'provide bundle synchronously' is starting to process...");
            Bundle bundle = (Bundle) Listener2.this.provideBundleSync.invoke(Byte.valueOf(this.f25018i));
            Listener2.f25007h.info("Request processing if finished");
            return bundle;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Listener2(SerialWorkExecutor serialWorkExecutor, Function1<? super Byte, Bundle> function1, Function1<? super Byte, Unit> function2, Function2<? super Byte, ? super Bundle, Unit> function3) {
        this.singleThread = serialWorkExecutor;
        this.provideBundleSync = function1;
        this.onQueryDataChanged = function2;
        this.onBundleReceived = function3;
    }

    @Override // com.adguard.kit.integration.MegazordListener
    /* JADX INFO: renamed from: h0 */
    public void mo23701h0(byte query) {
        f25007h.info("Request 'react to query data changed' received, query: " + ((int) query) + " (" + Utils3.m27607a(Byte.valueOf(query)) + ")");
        KitReportingExecution.m35064a(this.singleThread, new c(query));
    }

    @Override // com.adguard.kit.integration.MegazordListener
    /* JADX INFO: renamed from: i */
    public Bundle mo23702i(byte query) {
        f25007h.info("Request 'provide bundle synchronously' received, query: " + ((int) query) + " (" + Utils3.m27607a(Byte.valueOf(query)) + ")");
        return (Bundle) KitReportingExecution.m35064a(this.singleThread, new d(query));
    }

    @Override // com.adguard.kit.integration.MegazordListener
    /* JADX INFO: renamed from: x */
    public void mo23703x(byte query, Bundle bundle) {
        Intrinsics3.m34267g(bundle, "bundle");
        f25007h.info("Request 'react to received bundle' received, query: query: (" + Utils3.m27607a(Byte.valueOf(query)) + "); bundle keys: " + BundleExtensions.m39798d(bundle));
        KitReportingExecution.m35064a(this.singleThread, new b(query, bundle));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Listener2(String prefixForSingleThread, Function1<? super Byte, Bundle> provideBundleSync, Function1<? super Byte, Unit> onQueryDataChanged, Function2<? super Byte, ? super Bundle, Unit> onBundleReceived, Threading threading) {
        this(threading.mo34954b(prefixForSingleThread + "-listener"), provideBundleSync, onQueryDataChanged, onBundleReceived);
        Intrinsics3.m34267g(prefixForSingleThread, "prefixForSingleThread");
        Intrinsics3.m34267g(provideBundleSync, "provideBundleSync");
        Intrinsics3.m34267g(onQueryDataChanged, "onQueryDataChanged");
        Intrinsics3.m34267g(onBundleReceived, "onBundleReceived");
        Intrinsics3.m34267g(threading, "threading");
    }
}
