package p570o2;

import android.view.View;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.t0, reason: use source file name */
/* JADX INFO: compiled from: SettingBehavior.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m34209d2 = {"Lo2/t0;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "Lo2/t0$a;", "Lo2/t0$b;", "Lo2/t0$d;", "Lo2/t0$e;", "Lo2/t0$g;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class SettingBehavior {

    /* JADX INFO: renamed from: o2.t0$a, reason: from toString */
    /* JADX INFO: compiled from: SettingBehavior.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lo2/t0$a;", "Lo2/t0;", "Lo2/t0$c;", "bodyAction", "<init>", "(Lo2/t0$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lo2/t0$c;", "()Lo2/t0$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Action extends SettingBehavior {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final BodyAction bodyAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Action(BodyAction bodyAction) {
            super(null);
            Intrinsics3.m34267g(bodyAction, "bodyAction");
            this.bodyAction = bodyAction;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final BodyAction getBodyAction() {
            return this.bodyAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Action) && Intrinsics3.m34262b(this.bodyAction, ((Action) other).bodyAction);
        }

        public int hashCode() {
            return this.bodyAction.hashCode();
        }

        public String toString() {
            return "Action(bodyAction=" + this.bodyAction + ")";
        }
    }

    /* JADX INFO: renamed from: o2.t0$b, reason: from toString */
    /* JADX INFO: compiled from: SettingBehavior.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lo2/t0$b;", "Lo2/t0;", "Lo2/t0$f;", "switch", "Lo2/t0$c;", "bodyAction", "<init>", "(Lo2/t0$f;Lo2/t0$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lo2/t0$f;", "b", "()Lo2/t0$f;", "Lo2/t0$c;", "()Lo2/t0$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ActionWithToggle extends SettingBehavior {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Switch switch;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final BodyAction bodyAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActionWithToggle(Switch r10, BodyAction bodyAction) {
            super(null);
            Intrinsics3.m34267g(r10, "switch");
            Intrinsics3.m34267g(bodyAction, "bodyAction");
            this.switch = r10;
            this.bodyAction = bodyAction;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final BodyAction getBodyAction() {
            return this.bodyAction;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Switch getSwitch() {
            return this.switch;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionWithToggle)) {
                return false;
            }
            ActionWithToggle actionWithToggle = (ActionWithToggle) other;
            return Intrinsics3.m34262b(this.switch, actionWithToggle.switch) && Intrinsics3.m34262b(this.bodyAction, actionWithToggle.bodyAction);
        }

        public int hashCode() {
            return (this.switch.hashCode() * 31) + this.bodyAction.hashCode();
        }

        public String toString() {
            return "ActionWithToggle(switch=" + this.switch + ", bodyAction=" + this.bodyAction + ")";
        }
    }

    /* JADX INFO: renamed from: o2.t0$c, reason: from toString */
    /* JADX INFO: compiled from: SettingBehavior.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R)\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lo2/t0$c;", "", "Lkotlin/Function2;", "Lo2/z0;", "Landroid/view/View;", "Le7/E;", "execute", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BodyAction {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Function2<SettingHost, View, Unit> execute;

        /* JADX WARN: Multi-variable type inference failed */
        public BodyAction(Function2<? super SettingHost, ? super View, Unit> execute) {
            Intrinsics3.m34267g(execute, "execute");
            this.execute = execute;
        }

        /* JADX INFO: renamed from: a */
        public final Function2<SettingHost, View, Unit> m36132a() {
            return this.execute;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BodyAction) && Intrinsics3.m34262b(this.execute, ((BodyAction) other).execute);
        }

        public int hashCode() {
            return this.execute.hashCode();
        }

        public String toString() {
            return "BodyAction(execute=" + this.execute + ")";
        }
    }

    /* JADX INFO: renamed from: o2.t0$d, reason: from toString */
    /* JADX INFO: compiled from: SettingBehavior.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lo2/t0$d;", "Lo2/t0;", "Lo2/B0;", "route", "<init>", "(Lo2/B0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lo2/B0;", "()Lo2/B0;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Navigation extends SettingBehavior {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final SettingRoute route;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Navigation(SettingRoute route) {
            super(null);
            Intrinsics3.m34267g(route, "route");
            this.route = route;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SettingRoute getRoute() {
            return this.route;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Navigation) && Intrinsics3.m34262b(this.route, ((Navigation) other).route);
        }

        public int hashCode() {
            return this.route.hashCode();
        }

        public String toString() {
            return "Navigation(route=" + this.route + ")";
        }
    }

    /* JADX INFO: renamed from: o2.t0$e, reason: from toString */
    /* JADX INFO: compiled from: SettingBehavior.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lo2/t0$e;", "Lo2/t0;", "Lo2/B0;", "route", "Lo2/t0$f;", "switch", "<init>", "(Lo2/B0;Lo2/t0$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lo2/B0;", "()Lo2/B0;", "b", "Lo2/t0$f;", "()Lo2/t0$f;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class NavigationWithToggle extends SettingBehavior {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final SettingRoute route;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Switch switch;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigationWithToggle(SettingRoute route, Switch r10) {
            super(null);
            Intrinsics3.m34267g(route, "route");
            Intrinsics3.m34267g(r10, "switch");
            this.route = route;
            this.switch = r10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SettingRoute getRoute() {
            return this.route;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Switch getSwitch() {
            return this.switch;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigationWithToggle)) {
                return false;
            }
            NavigationWithToggle navigationWithToggle = (NavigationWithToggle) other;
            return Intrinsics3.m34262b(this.route, navigationWithToggle.route) && Intrinsics3.m34262b(this.switch, navigationWithToggle.switch);
        }

        public int hashCode() {
            return (this.route.hashCode() * 31) + this.switch.hashCode();
        }

        public String toString() {
            return "NavigationWithToggle(route=" + this.route + ", switch=" + this.switch + ")";
        }
    }

    /* JADX INFO: renamed from: o2.t0$f, reason: from toString */
    /* JADX INFO: compiled from: SettingBehavior.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"Lo2/t0$f;", "", "Lkotlin/Function0;", "", "state", "Lkotlin/Function2;", "Lo2/z0;", "Lo2/N0;", "apply", "<init>", "(Lt7/a;Lkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lt7/a;", "b", "()Lt7/a;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Switch {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final InterfaceC10177a<Boolean> state;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Function2<Boolean, SettingHost, ToggleOutcome> apply;

        /* JADX WARN: Multi-variable type inference failed */
        public Switch(InterfaceC10177a<Boolean> state, Function2<? super Boolean, ? super SettingHost, ? extends ToggleOutcome> apply) {
            Intrinsics3.m34267g(state, "state");
            Intrinsics3.m34267g(apply, "apply");
            this.state = state;
            this.apply = apply;
        }

        /* JADX INFO: renamed from: a */
        public final Function2<Boolean, SettingHost, ToggleOutcome> m36136a() {
            return this.apply;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC10177a<Boolean> m36137b() {
            return this.state;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Switch)) {
                return false;
            }
            Switch r10 = (Switch) other;
            return Intrinsics3.m34262b(this.state, r10.state) && Intrinsics3.m34262b(this.apply, r10.apply);
        }

        public int hashCode() {
            return (this.state.hashCode() * 31) + this.apply.hashCode();
        }

        public String toString() {
            return "Switch(state=" + this.state + ", apply=" + this.apply + ")";
        }
    }

    /* JADX INFO: renamed from: o2.t0$g, reason: from toString */
    /* JADX INFO: compiled from: SettingBehavior.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lo2/t0$g;", "Lo2/t0;", "Lo2/t0$f;", "switch", "<init>", "(Lo2/t0$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lo2/t0$f;", "()Lo2/t0$f;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Toggle extends SettingBehavior {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Switch switch;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Toggle(Switch r10) {
            super(null);
            Intrinsics3.m34267g(r10, "switch");
            this.switch = r10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Switch getSwitch() {
            return this.switch;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Toggle) && Intrinsics3.m34262b(this.switch, ((Toggle) other).switch);
        }

        public int hashCode() {
            return this.switch.hashCode();
        }

        public String toString() {
            return "Toggle(switch=" + this.switch + ")";
        }
    }

    public SettingBehavior() {
    }

    public /* synthetic */ SettingBehavior(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
