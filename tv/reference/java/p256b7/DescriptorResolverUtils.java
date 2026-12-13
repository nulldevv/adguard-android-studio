package p256b7;

import ch.qos.logback.core.joran.action.Action;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import p044E7.ErrorReporter;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ValueParameterDescriptor;
import p376m6.Unit;
import p417q7.Name2;
import p457u7.OverridingStrategy;
import p457u7.OverridingUtil;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: b7.a, reason: use source file name */
/* JADX INFO: compiled from: DescriptorResolverUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DescriptorResolverUtils {

    /* JADX INFO: renamed from: b7.a$a */
    /* JADX INFO: compiled from: DescriptorResolverUtils.java */
    public static class a extends OverridingStrategy {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ErrorReporter f8307a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Set f8308b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f8309c;

        /* JADX INFO: renamed from: b7.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DescriptorResolverUtils.java */
        public class C7769a implements Function1<CallableMemberDescriptor, Unit> {
            public C7769a() {
            }

            /* JADX INFO: renamed from: a */
            private static /* synthetic */ void m10035a(int i9) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"));
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Unit invoke(CallableMemberDescriptor callableMemberDescriptor) {
                if (callableMemberDescriptor == null) {
                    m10035a(0);
                }
                a.this.f8307a.mo1332b(callableMemberDescriptor);
                return Unit.f18551a;
            }
        }

        public a(ErrorReporter errorReporter, Set set, boolean z9) {
            this.f8307a = errorReporter;
            this.f8308b = set;
            this.f8309c = z9;
        }

        /* JADX INFO: renamed from: f */
        private static /* synthetic */ void m10033f(int i9) {
            Object[] objArr = new Object[3];
            if (i9 == 1) {
                objArr[0] = "fromSuper";
            } else if (i9 == 2) {
                objArr[0] = "fromCurrent";
            } else if (i9 == 3) {
                objArr[0] = "member";
            } else if (i9 != 4) {
                objArr[0] = "fakeOverride";
            } else {
                objArr[0] = "overridden";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
            if (i9 == 1 || i9 == 2) {
                objArr[2] = "conflict";
            } else if (i9 == 3 || i9 == 4) {
                objArr[2] = "setOverriddenDescriptors";
            } else {
                objArr[2] = "addFakeOverride";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p457u7.OverridingStrategy2
        /* JADX INFO: renamed from: a */
        public void mo426a(CallableMemberDescriptor callableMemberDescriptor) {
            if (callableMemberDescriptor == null) {
                m10033f(0);
            }
            OverridingUtil.m25355K(callableMemberDescriptor, new C7769a());
            this.f8308b.add(callableMemberDescriptor);
        }

        @Override // p457u7.OverridingStrategy2
        /* JADX INFO: renamed from: d */
        public void mo10034d(CallableMemberDescriptor callableMemberDescriptor, Collection<? extends CallableMemberDescriptor> collection) {
            if (callableMemberDescriptor == null) {
                m10033f(3);
            }
            if (collection == null) {
                m10033f(4);
            }
            if (!this.f8309c || callableMemberDescriptor.mo3439j() == CallableMemberDescriptor.a.FAKE_OVERRIDE) {
                super.mo10034d(callableMemberDescriptor, collection);
            }
        }

        @Override // p457u7.OverridingStrategy
        /* JADX INFO: renamed from: e */
        public void mo427e(CallableMemberDescriptor callableMemberDescriptor, CallableMemberDescriptor callableMemberDescriptor2) {
            if (callableMemberDescriptor == null) {
                m10033f(1);
            }
            if (callableMemberDescriptor2 == null) {
                m10033f(2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m10028a(int i9) {
        String str = i9 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i9 != 18 ? 3 : 2];
        switch (i9) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i9 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i9) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i9 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static ValueParameterDescriptor m10029b(Name2 name2, ClassDescriptor classDescriptor) {
        if (name2 == null) {
            m10028a(19);
        }
        if (classDescriptor == null) {
            m10028a(20);
        }
        Collection<ClassConstructorDescriptor> collectionMo1810g = classDescriptor.mo1810g();
        if (collectionMo1810g.size() != 1) {
            return null;
        }
        for (ValueParameterDescriptor valueParameterDescriptor : collectionMo1810g.iterator().next().mo3437i()) {
            if (valueParameterDescriptor.getName().equals(name2)) {
                return valueParameterDescriptor;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static <D extends CallableMemberDescriptor> Collection<D> m10030c(Name2 name2, Collection<D> collection, Collection<D> collection2, ClassDescriptor classDescriptor, ErrorReporter errorReporter, OverridingUtil overridingUtil, boolean z9) {
        if (name2 == null) {
            m10028a(12);
        }
        if (collection == null) {
            m10028a(13);
        }
        if (collection2 == null) {
            m10028a(14);
        }
        if (classDescriptor == null) {
            m10028a(15);
        }
        if (errorReporter == null) {
            m10028a(16);
        }
        if (overridingUtil == null) {
            m10028a(17);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        overridingUtil.m25385v(name2, collection, collection2, classDescriptor, new a(errorReporter, linkedHashSet, z9));
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: d */
    public static <D extends CallableMemberDescriptor> Collection<D> m10031d(Name2 name2, Collection<D> collection, Collection<D> collection2, ClassDescriptor classDescriptor, ErrorReporter errorReporter, OverridingUtil overridingUtil) {
        if (name2 == null) {
            m10028a(0);
        }
        if (collection == null) {
            m10028a(1);
        }
        if (collection2 == null) {
            m10028a(2);
        }
        if (classDescriptor == null) {
            m10028a(3);
        }
        if (errorReporter == null) {
            m10028a(4);
        }
        if (overridingUtil == null) {
            m10028a(5);
        }
        return m10030c(name2, collection, collection2, classDescriptor, errorReporter, overridingUtil, false);
    }

    /* JADX INFO: renamed from: e */
    public static <D extends CallableMemberDescriptor> Collection<D> m10032e(Name2 name2, Collection<D> collection, Collection<D> collection2, ClassDescriptor classDescriptor, ErrorReporter errorReporter, OverridingUtil overridingUtil) {
        if (name2 == null) {
            m10028a(6);
        }
        if (collection == null) {
            m10028a(7);
        }
        if (collection2 == null) {
            m10028a(8);
        }
        if (classDescriptor == null) {
            m10028a(9);
        }
        if (errorReporter == null) {
            m10028a(10);
        }
        if (overridingUtil == null) {
            m10028a(11);
        }
        return m10030c(name2, collection, collection2, classDescriptor, errorReporter, overridingUtil, true);
    }
}
