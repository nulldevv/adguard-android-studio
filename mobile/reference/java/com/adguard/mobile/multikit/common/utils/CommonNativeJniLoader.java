package com.adguard.mobile.multikit.common.utils;

import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: CommonNativeJniLoader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0005\u0010\u0003J$\u0010\t\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006H\u0082 ¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;", "", "<init>", "()V", "Le7/E;", "nativeInitialize", "Lkotlin/Function1;", "", "errorCallback", "nativeSetErrorCallback", "(Lkotlin/jvm/functions/Function1;)V", "LC3/n;", "a", "LC3/n;", "log", "b", "Lkotlin/jvm/functions/Function1;", "errorLoggerCallback", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class CommonNativeJniLoader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Logger2 log = LoggerFactory.f756a.m1215b(Reflection.m34216b(CommonNativeJniLoader.class));

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<String, Unit> errorLoggerCallback;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader$a */
    /* JADX INFO: compiled from: CommonNativeJniLoader.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "errorMessage", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C7054a extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader$a$a */
        /* JADX INFO: compiled from: CommonNativeJniLoader.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f25649e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.f25649e = str;
            }

            @Override // p488t7.InterfaceC10177a
            public final String invoke() {
                return "Native JNI error: " + this.f25649e;
            }
        }

        public C7054a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24455a(String errorMessage) {
            Intrinsics3.m34267g(errorMessage, "errorMessage");
            CommonNativeJniLoader.this.log.mo1124e(new a(errorMessage));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m24455a(str);
            return Unit.f31232a;
        }
    }

    public CommonNativeJniLoader() {
        C7054a c7054a = new C7054a();
        this.errorLoggerCallback = c7054a;
        try {
            System.loadLibrary("common_native_jni");
            nativeInitialize();
            nativeSetErrorCallback(c7054a);
        } catch (Throwable th) {
            this.log.error("The error occurred while loading 'common_native_jni' lib", th);
        }
    }

    private final native void nativeInitialize();

    private final native void nativeSetErrorCallback(Function1<? super String, Unit> errorCallback);
}
