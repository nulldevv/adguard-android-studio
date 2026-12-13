package p160R6;

import p016B6.InterfaceC0107a;
import p017B7.MemberScope3;
import p071H7.StorageManager;
import p071H7.storage5;
import p071H7.storage7;
import p079I6.KProperty4;
import p080I7.TypeConstructor;
import p089J7.KotlinTypeRefiner;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: R6.Z, reason: use source file name */
/* JADX INFO: compiled from: ScopesHolderForClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ScopesHolderForClass<T extends MemberScope3> {

    /* JADX INFO: renamed from: a */
    public final ClassDescriptor f5090a;

    /* JADX INFO: renamed from: b */
    public final Function1<KotlinTypeRefiner, T> f5091b;

    /* JADX INFO: renamed from: c */
    public final KotlinTypeRefiner f5092c;

    /* JADX INFO: renamed from: d */
    public final storage5 f5093d;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ KProperty4<Object>[] f5089f = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(ScopesHolderForClass.class), "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* JADX INFO: renamed from: e */
    public static final a f5088e = new a(null);

    /* JADX INFO: renamed from: R6.Z$a */
    /* JADX INFO: compiled from: ScopesHolderForClass.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final <T extends MemberScope3> ScopesHolderForClass<T> m5786a(ClassDescriptor classDescriptor, StorageManager storageManager, KotlinTypeRefiner kotlinTypeRefinerForOwnerModule, Function1<? super KotlinTypeRefiner, ? extends T> scopeFactory) {
            Intrinsics.m19859f(classDescriptor, "classDescriptor");
            Intrinsics.m19859f(storageManager, "storageManager");
            Intrinsics.m19859f(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
            Intrinsics.m19859f(scopeFactory, "scopeFactory");
            return new ScopesHolderForClass<>(classDescriptor, storageManager, scopeFactory, kotlinTypeRefinerForOwnerModule, null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: R6.Z$b */
    /* JADX INFO: compiled from: ScopesHolderForClass.kt */
    public static final class b extends Lambda implements InterfaceC0107a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ScopesHolderForClass<T> f5094e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ KotlinTypeRefiner f5095i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ScopesHolderForClass<T> scopesHolderForClass, KotlinTypeRefiner kotlinTypeRefiner) {
            super(0);
            this.f5094e = scopesHolderForClass;
            this.f5095i = kotlinTypeRefiner;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T invoke() {
            return (T) this.f5094e.f5091b.invoke(this.f5095i);
        }
    }

    /* JADX INFO: renamed from: R6.Z$c */
    /* JADX INFO: compiled from: ScopesHolderForClass.kt */
    public static final class c extends Lambda implements InterfaceC0107a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ScopesHolderForClass<T> f5096e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ScopesHolderForClass<T> scopesHolderForClass) {
            super(0);
            this.f5096e = scopesHolderForClass;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T invoke() {
            return (T) this.f5096e.f5091b.invoke(this.f5096e.f5092c);
        }
    }

    public /* synthetic */ ScopesHolderForClass(ClassDescriptor classDescriptor, StorageManager storageManager, Function1 function1, KotlinTypeRefiner kotlinTypeRefiner, DefaultConstructorMarker defaultConstructorMarker) {
        this(classDescriptor, storageManager, function1, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: c */
    public final T m5784c(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (!kotlinTypeRefiner.mo3052d(DescriptorUtils2.m26268p(this.f5090a))) {
            return (T) m5785d();
        }
        TypeConstructor typeConstructorMo1811h = this.f5090a.mo1811h();
        Intrinsics.m19858e(typeConstructorMo1811h, "getTypeConstructor(...)");
        return !kotlinTypeRefiner.mo3053e(typeConstructorMo1811h) ? (T) m5785d() : (T) kotlinTypeRefiner.mo3051c(this.f5090a, new b(this, kotlinTypeRefiner));
    }

    /* JADX INFO: renamed from: d */
    public final T m5785d() {
        return (T) storage7.m2346a(this.f5093d, this, f5089f[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScopesHolderForClass(ClassDescriptor classDescriptor, StorageManager storageManager, Function1<? super KotlinTypeRefiner, ? extends T> function1, KotlinTypeRefiner kotlinTypeRefiner) {
        this.f5090a = classDescriptor;
        this.f5091b = function1;
        this.f5092c = kotlinTypeRefiner;
        this.f5093d = storageManager.mo2302a(new c(this));
    }
}
