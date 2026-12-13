package p198T7;

import ch.qos.logback.core.joran.action.Action;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ValueParameterDescriptor;
import p323e7.Unit;
import p368i8.Name2;
import p412m8.OverridingStrategy;
import p412m8.OverridingUtil;
import p522w8.ErrorReporter;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: T7.a, reason: use source file name */
/* JADX INFO: compiled from: DescriptorResolverUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DescriptorResolverUtils {

    /* JADX INFO: renamed from: T7.a$a */
    /* JADX INFO: compiled from: DescriptorResolverUtils.java */
    public static class a extends OverridingStrategy {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ErrorReporter f10118a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Set f10119b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f10120c;

        /* JADX INFO: renamed from: T7.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DescriptorResolverUtils.java */
        public class C10987a implements Function1<CallableMemberDescriptor, Unit> {
            public C10987a() {
            }

            /* JADX INFO: renamed from: a */
            private static /* synthetic */ void m11636a(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"));
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Unit invoke(CallableMemberDescriptor callableMemberDescriptor) {
                if (callableMemberDescriptor == null) {
                    m11636a(0);
                }
                a.this.f10118a.mo9319b(callableMemberDescriptor);
                return Unit.f31232a;
            }
        }

        public a(ErrorReporter errorReporter, Set set, boolean z9) {
            this.f10118a = errorReporter;
            this.f10119b = set;
            this.f10120c = z9;
        }

        /* JADX INFO: renamed from: f */
        private static /* synthetic */ void m11634f(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "fromSuper";
            } else if (i10 == 2) {
                objArr[0] = "fromCurrent";
            } else if (i10 == 3) {
                objArr[0] = "member";
            } else if (i10 != 4) {
                objArr[0] = "fakeOverride";
            } else {
                objArr[0] = "overridden";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "conflict";
            } else if (i10 == 3 || i10 == 4) {
                objArr[2] = "setOverriddenDescriptors";
            } else {
                objArr[2] = "addFakeOverride";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p412m8.OverridingStrategy2
        /* JADX INFO: renamed from: a */
        public void mo8055a(CallableMemberDescriptor callableMemberDescriptor) {
            if (callableMemberDescriptor == null) {
                m11634f(0);
            }
            OverridingUtil.m35228K(callableMemberDescriptor, new C10987a());
            this.f10119b.add(callableMemberDescriptor);
        }

        @Override // p412m8.OverridingStrategy2
        /* JADX INFO: renamed from: d */
        public void mo11635d(CallableMemberDescriptor callableMemberDescriptor, Collection<? extends CallableMemberDescriptor> collection) {
            if (callableMemberDescriptor == null) {
                m11634f(3);
            }
            if (collection == null) {
                m11634f(4);
            }
            if (!this.f10120c || callableMemberDescriptor.mo1446j() == CallableMemberDescriptor.a.FAKE_OVERRIDE) {
                super.mo11635d(callableMemberDescriptor, collection);
            }
        }

        @Override // p412m8.OverridingStrategy
        /* JADX INFO: renamed from: e */
        public void mo8056e(CallableMemberDescriptor callableMemberDescriptor, CallableMemberDescriptor callableMemberDescriptor2) {
            if (callableMemberDescriptor == null) {
                m11634f(1);
            }
            if (callableMemberDescriptor2 == null) {
                m11634f(2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11629a(int i10) {
        String str = i10 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 18 ? 3 : 2];
        switch (i10) {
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
        if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i10) {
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
        if (i10 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static ValueParameterDescriptor m11630b(Name2 name2, ClassDescriptor classDescriptor) {
        if (name2 == null) {
            m11629a(19);
        }
        if (classDescriptor == null) {
            m11629a(20);
        }
        Collection<ClassConstructorDescriptor> collectionMo4436g = classDescriptor.mo4436g();
        if (collectionMo4436g.size() != 1) {
            return null;
        }
        for (ValueParameterDescriptor valueParameterDescriptor : collectionMo4436g.iterator().next().mo1444i()) {
            if (valueParameterDescriptor.getName().equals(name2)) {
                return valueParameterDescriptor;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static <D extends CallableMemberDescriptor> Collection<D> m11631c(Name2 name2, Collection<D> collection, Collection<D> collection2, ClassDescriptor classDescriptor, ErrorReporter errorReporter, OverridingUtil overridingUtil, boolean z9) {
        if (name2 == null) {
            m11629a(12);
        }
        if (collection == null) {
            m11629a(13);
        }
        if (collection2 == null) {
            m11629a(14);
        }
        if (classDescriptor == null) {
            m11629a(15);
        }
        if (errorReporter == null) {
            m11629a(16);
        }
        if (overridingUtil == null) {
            m11629a(17);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        overridingUtil.m35258v(name2, collection, collection2, classDescriptor, new a(errorReporter, linkedHashSet, z9));
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: d */
    public static <D extends CallableMemberDescriptor> Collection<D> m11632d(Name2 name2, Collection<D> collection, Collection<D> collection2, ClassDescriptor classDescriptor, ErrorReporter errorReporter, OverridingUtil overridingUtil) {
        if (name2 == null) {
            m11629a(0);
        }
        if (collection == null) {
            m11629a(1);
        }
        if (collection2 == null) {
            m11629a(2);
        }
        if (classDescriptor == null) {
            m11629a(3);
        }
        if (errorReporter == null) {
            m11629a(4);
        }
        if (overridingUtil == null) {
            m11629a(5);
        }
        return m11631c(name2, collection, collection2, classDescriptor, errorReporter, overridingUtil, false);
    }

    /* JADX INFO: renamed from: e */
    public static <D extends CallableMemberDescriptor> Collection<D> m11633e(Name2 name2, Collection<D> collection, Collection<D> collection2, ClassDescriptor classDescriptor, ErrorReporter errorReporter, OverridingUtil overridingUtil) {
        if (name2 == null) {
            m11629a(6);
        }
        if (collection == null) {
            m11629a(7);
        }
        if (collection2 == null) {
            m11629a(8);
        }
        if (classDescriptor == null) {
            m11629a(9);
        }
        if (errorReporter == null) {
            m11629a(10);
        }
        if (overridingUtil == null) {
            m11629a(11);
        }
        return m11631c(name2, collection, collection2, classDescriptor, errorReporter, overridingUtil, true);
    }
}
