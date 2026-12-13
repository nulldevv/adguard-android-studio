package p098J7;

import p008A7.KProperty4;
import p009A8.TypeConstructor;
import p019B8.KotlinTypeRefiner;
import p456q8.DescriptorUtils2;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope3;
import p553z8.StorageManager;
import p553z8.storage5;
import p553z8.storage7;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: J7.Z, reason: use source file name */
/* JADX INFO: compiled from: ScopesHolderForClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ScopesHolderForClass<T extends MemberScope3> {

    /* JADX INFO: renamed from: a */
    public final ClassDescriptor f5853a;

    /* JADX INFO: renamed from: b */
    public final Function1<KotlinTypeRefiner, T> f5854b;

    /* JADX INFO: renamed from: c */
    public final KotlinTypeRefiner f5855c;

    /* JADX INFO: renamed from: d */
    public final storage5 f5856d;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ KProperty4<Object>[] f5852f = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(ScopesHolderForClass.class), "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* JADX INFO: renamed from: e */
    public static final a f5851e = new a(null);

    /* JADX INFO: renamed from: J7.Z$a */
    /* JADX INFO: compiled from: ScopesHolderForClass.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final <T extends MemberScope3> ScopesHolderForClass<T> m6902a(ClassDescriptor classDescriptor, StorageManager storageManager, KotlinTypeRefiner kotlinTypeRefinerForOwnerModule, Function1<? super KotlinTypeRefiner, ? extends T> scopeFactory) {
            Intrinsics3.m34267g(classDescriptor, "classDescriptor");
            Intrinsics3.m34267g(storageManager, "storageManager");
            Intrinsics3.m34267g(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
            Intrinsics3.m34267g(scopeFactory, "scopeFactory");
            return new ScopesHolderForClass<>(classDescriptor, storageManager, scopeFactory, kotlinTypeRefinerForOwnerModule, null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: J7.Z$b */
    /* JADX INFO: compiled from: ScopesHolderForClass.kt */
    public static final class b extends Lambda implements InterfaceC10177a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ScopesHolderForClass<T> f5857e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ KotlinTypeRefiner f5858i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ScopesHolderForClass<T> scopesHolderForClass, KotlinTypeRefiner kotlinTypeRefiner) {
            super(0);
            this.f5857e = scopesHolderForClass;
            this.f5858i = kotlinTypeRefiner;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T invoke() {
            return (T) this.f5857e.f5854b.invoke(this.f5858i);
        }
    }

    /* JADX INFO: renamed from: J7.Z$c */
    /* JADX INFO: compiled from: ScopesHolderForClass.kt */
    public static final class c extends Lambda implements InterfaceC10177a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ScopesHolderForClass<T> f5859e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ScopesHolderForClass<T> scopesHolderForClass) {
            super(0);
            this.f5859e = scopesHolderForClass;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T invoke() {
            return (T) this.f5859e.f5854b.invoke(this.f5859e.f5855c);
        }
    }

    public /* synthetic */ ScopesHolderForClass(ClassDescriptor classDescriptor, StorageManager storageManager, Function1 function1, KotlinTypeRefiner kotlinTypeRefiner, DefaultConstructorMarker defaultConstructorMarker) {
        this(classDescriptor, storageManager, function1, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: c */
    public final T m6900c(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (!kotlinTypeRefiner.mo866d(DescriptorUtils2.m37643p(this.f5853a))) {
            return (T) m6901d();
        }
        TypeConstructor typeConstructorMo4437h = this.f5853a.mo4437h();
        Intrinsics3.m34266f(typeConstructorMo4437h, "getTypeConstructor(...)");
        return !kotlinTypeRefiner.mo867e(typeConstructorMo4437h) ? (T) m6901d() : (T) kotlinTypeRefiner.mo865c(this.f5853a, new b(this, kotlinTypeRefiner));
    }

    /* JADX INFO: renamed from: d */
    public final T m6901d() {
        return (T) storage7.m40888a(this.f5856d, this, f5852f[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScopesHolderForClass(ClassDescriptor classDescriptor, StorageManager storageManager, Function1<? super KotlinTypeRefiner, ? extends T> function1, KotlinTypeRefiner kotlinTypeRefiner) {
        this.f5853a = classDescriptor;
        this.f5854b = function1;
        this.f5855c = kotlinTypeRefiner;
        this.f5856d = storageManager.mo40849f(new c(this));
    }
}
