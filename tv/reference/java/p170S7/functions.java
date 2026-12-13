package p170S7;

import p016B6.InterfaceC0121o;
import p376m6.Unit;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S7.e, reason: use source file name */
/* JADX INFO: compiled from: functions.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class functions {

    /* JADX INFO: renamed from: a */
    public static final Function1<Object, Object> f5360a = f.f5371e;

    /* JADX INFO: renamed from: b */
    public static final Function1<Object, Boolean> f5361b = b.f5367e;

    /* JADX INFO: renamed from: c */
    public static final Function1<Object, Object> f5362c = a.f5366e;

    /* JADX INFO: renamed from: d */
    public static final Function1<Object, Unit> f5363d = c.f5368e;

    /* JADX INFO: renamed from: e */
    public static final Function2<Object, Object, Unit> f5364e = d.f5369e;

    /* JADX INFO: renamed from: f */
    public static final InterfaceC0121o<Object, Object, Object, Unit> f5365f = e.f5370e;

    /* JADX INFO: renamed from: S7.e$a */
    /* JADX INFO: compiled from: functions.kt */
    public static final class a extends Lambda implements Function1 {

        /* JADX INFO: renamed from: e */
        public static final a f5366e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(Object obj) {
            return null;
        }
    }

    /* JADX INFO: renamed from: S7.e$b */
    /* JADX INFO: compiled from: functions.kt */
    public static final class b extends Lambda implements Function1<Object, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f5367e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: S7.e$c */
    /* JADX INFO: compiled from: functions.kt */
    public static final class c extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f5368e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object obj) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> Function1<T, Boolean> m6173a() {
        return (Function1<T, Boolean>) f5361b;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC0121o<Object, Object, Object, Unit> m6174b() {
        return f5365f;
    }

    /* JADX INFO: renamed from: S7.e$f */
    /* JADX INFO: compiled from: functions.kt */
    public static final class f extends Lambda implements Function1<Object, Object> {

        /* JADX INFO: renamed from: e */
        public static final f f5371e = new f();

        public f() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return obj;
        }
    }

    /* JADX INFO: renamed from: S7.e$d */
    /* JADX INFO: compiled from: functions.kt */
    public static final class d extends Lambda implements Function2<Object, Object, Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f5369e = new d();

        public d() {
            super(2);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(Object obj, Object obj2) {
            m6177a(obj, obj2);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: a */
        public final void m6177a(Object obj, Object obj2) {
        }
    }

    /* JADX INFO: renamed from: S7.e$e */
    /* JADX INFO: compiled from: functions.kt */
    public static final class e extends Lambda implements InterfaceC0121o<Object, Object, Object, Unit> {

        /* JADX INFO: renamed from: e */
        public static final e f5370e = new e();

        public e() {
            super(3);
        }

        @Override // p016B6.InterfaceC0121o
        public /* bridge */ /* synthetic */ Unit invoke(Object obj, Object obj2, Object obj3) {
            m6178a(obj, obj2, obj3);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: a */
        public final void m6178a(Object obj, Object obj2, Object obj3) {
        }
    }
}
