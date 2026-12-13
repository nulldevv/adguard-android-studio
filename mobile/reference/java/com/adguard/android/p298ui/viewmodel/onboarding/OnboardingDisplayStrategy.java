package com.adguard.android.p298ui.viewmodel.onboarding;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: OnboardingDisplayStrategy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;", "", "Lx5/e;", "<init>", "(Ljava/lang/String;I)V", "Companion", "Base", "Additional", "Full", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum OnboardingDisplayStrategy implements Countable {
    Base { // from class: com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Base
        private final int code;

        @Override // com.adguard.android.p298ui.viewmodel.onboarding.OnboardingDisplayStrategy, p530x5.Countable
        public int getCode() {
            return this.code;
        }
    },
    Additional { // from class: com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Additional
        private final int code = 1;

        @Override // com.adguard.android.p298ui.viewmodel.onboarding.OnboardingDisplayStrategy, p530x5.Countable
        public int getCode() {
            return this.code;
        }
    },
    Full { // from class: com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Full
        private final int code = 2;

        @Override // com.adguard.android.p298ui.viewmodel.onboarding.OnboardingDisplayStrategy, p530x5.Countable
        public int getCode() {
            return this.code;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: OnboardingDisplayStrategy.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Companion;", "Lx5/e$a;", "Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends Countable.a<OnboardingDisplayStrategy> {

        /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy$Companion$a */
        /* JADX INFO: compiled from: OnboardingDisplayStrategy.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C6703a extends FunctionReferenceImpl implements InterfaceC10177a<OnboardingDisplayStrategy[]> {

            /* JADX INFO: renamed from: e */
            public static final C6703a f24922e = new C6703a();

            public C6703a() {
                super(0, OnboardingDisplayStrategy.class, "values", "values()[Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;", 0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final OnboardingDisplayStrategy[] invoke() {
                return OnboardingDisplayStrategy.values();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C6703a.f24922e);
        }
    }

    /* synthetic */ OnboardingDisplayStrategy(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static EnumEntries<OnboardingDisplayStrategy> getEntries() {
        return $ENTRIES;
    }

    @Override // p530x5.Countable
    public abstract /* synthetic */ int getCode();
}
