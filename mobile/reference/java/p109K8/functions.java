package p109K8;

import p323e7.Unit;
import p488t7.InterfaceC10191o;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: K8.e, reason: use source file name */
/* JADX INFO: compiled from: functions.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class functions {

    /* JADX INFO: renamed from: a */
    public static final Function1<Object, Object> f6151a = f.f6162e;

    /* JADX INFO: renamed from: b */
    public static final Function1<Object, Boolean> f6152b = b.f6158e;

    /* JADX INFO: renamed from: c */
    public static final Function1<Object, Object> f6153c = a.f6157e;

    /* JADX INFO: renamed from: d */
    public static final Function1<Object, Unit> f6154d = c.f6159e;

    /* JADX INFO: renamed from: e */
    public static final Function2<Object, Object, Unit> f6155e = d.f6160e;

    /* JADX INFO: renamed from: f */
    public static final InterfaceC10191o<Object, Object, Object, Unit> f6156f = e.f6161e;

    /* JADX INFO: renamed from: K8.e$a */
    /* JADX INFO: compiled from: functions.kt */
    public static final class a extends Lambda implements Function1 {

        /* JADX INFO: renamed from: e */
        public static final a f6157e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(Object obj) {
            return null;
        }
    }

    /* JADX INFO: renamed from: K8.e$b */
    /* JADX INFO: compiled from: functions.kt */
    public static final class b extends Lambda implements Function1<Object, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f6158e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: K8.e$c */
    /* JADX INFO: compiled from: functions.kt */
    public static final class c extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f6159e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object obj) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> Function1<T, Boolean> m7247a() {
        return (Function1<T, Boolean>) f6152b;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC10191o<Object, Object, Object, Unit> m7248b() {
        return f6156f;
    }

    /* JADX INFO: renamed from: K8.e$f */
    /* JADX INFO: compiled from: functions.kt */
    public static final class f extends Lambda implements Function1<Object, Object> {

        /* JADX INFO: renamed from: e */
        public static final f f6162e = new f();

        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return obj;
        }
    }

    /* JADX INFO: renamed from: K8.e$d */
    /* JADX INFO: compiled from: functions.kt */
    public static final class d extends Lambda implements Function2<Object, Object, Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f6160e = new d();

        public d() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Object obj, Object obj2) {
            m7251a(obj, obj2);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: a */
        public final void m7251a(Object obj, Object obj2) {
        }
    }

    /* JADX INFO: renamed from: K8.e$e */
    /* JADX INFO: compiled from: functions.kt */
    public static final class e extends Lambda implements InterfaceC10191o<Object, Object, Object, Unit> {

        /* JADX INFO: renamed from: e */
        public static final e f6161e = new e();

        public e() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        public /* bridge */ /* synthetic */ Unit invoke(Object obj, Object obj2, Object obj3) {
            m7252a(obj, obj2, obj3);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: a */
        public final void m7252a(Object obj, Object obj2, Object obj3) {
        }
    }
}
