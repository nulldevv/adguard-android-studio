.class public abstract LV1/e;
.super Landroidx/fragment/app/Fragment;
.source "BasePaywallFragment.kt"

# interfaces
.implements Lw2/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV1/e$a;,
        LV1/e$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008&\u0018\u00002\u00020\u00012\u00020\u0002:\u0001eB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\n\u0010\tJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008 \u0010\tJ\u0017\u0010!\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H$\u00a2\u0006\u0004\u0008!\u0010\u0013J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H$\u00a2\u0006\u0004\u0008\"\u0010\u0013J\u000f\u0010#\u001a\u00020\u0003H$\u00a2\u0006\u0004\u0008#\u0010$J\u0019\u0010\'\u001a\u00020\u00072\u0008\u0010&\u001a\u0004\u0018\u00010%H\u0014\u00a2\u0006\u0004\u0008\'\u0010(J/\u0010.\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020\u0010H\u0014\u00a2\u0006\u0004\u0008.\u0010/J\u0019\u00101\u001a\u0004\u0018\u00010\u00072\u0006\u00100\u001a\u00020\u0019H\u0004\u00a2\u0006\u0004\u00081\u00102J\u000f\u00104\u001a\u000203H\u0004\u00a2\u0006\u0004\u00084\u00105J\u001f\u00107\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)2\u0006\u00106\u001a\u00020\u0003H\u0004\u00a2\u0006\u0004\u00087\u00108J\u001f\u0010:\u001a\u00020\u00072\u0006\u0010+\u001a\u00020)2\u0006\u00109\u001a\u00020\rH\u0004\u00a2\u0006\u0004\u0008:\u0010;J\u0017\u0010<\u001a\u00020\u00072\u0006\u0010,\u001a\u00020)H\u0004\u00a2\u0006\u0004\u0008<\u0010=J/\u0010>\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020\u0010H\u0004\u00a2\u0006\u0004\u0008>\u0010/R\u001b\u0010D\u001a\u00020?8DX\u0084\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008@\u0010A\u001a\u0004\u0008B\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u0018\u0010K\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008I\u0010JR\u0016\u0010N\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR0\u0010W\u001a\u0010\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\u0019\u0018\u00010O8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008Q\u0010R\u001a\u0004\u0008S\u0010T\"\u0004\u0008U\u0010VR\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008X\u0010YR\u001b\u0010^\u001a\u00020Z8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008[\u0010A\u001a\u0004\u0008\\\u0010]R$\u0010d\u001a\u0012\u0012\u0004\u0012\u00020`0_j\u0008\u0012\u0004\u0012\u00020``a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008b\u0010c\u00a8\u0006f"
    }
    d2 = {
        "LV1/e;",
        "Landroidx/fragment/app/Fragment;",
        "Lw2/d;",
        "",
        "layoutId",
        "<init>",
        "(I)V",
        "Le7/E;",
        "y",
        "()V",
        "C",
        "Landroid/content/Context;",
        "context",
        "",
        "v",
        "(Landroid/content/Context;)Ljava/lang/CharSequence;",
        "Landroid/view/View;",
        "view",
        "N",
        "(Landroid/view/View;)V",
        "Lw2/c;",
        "event",
        "z",
        "(Lw2/c;)V",
        "LI2/T$d;",
        "LV1/e$a;",
        "P",
        "(LI2/T$d;)LV1/e$a;",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "onDestroyView",
        "M",
        "L",
        "w",
        "()I",
        "LI2/T$c;",
        "promotion",
        "B",
        "(LI2/T$c;)V",
        "Landroid/widget/Button;",
        "positiveButton",
        "neutralButton",
        "alreadyPurchasedButton",
        "preloader",
        "A",
        "(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V",
        "premiumState",
        "D",
        "(LV1/e$a;)Le7/E;",
        "Lz/e;",
        "u",
        "()Lz/e;",
        "textResId",
        "J",
        "(Landroid/widget/Button;I)V",
        "text",
        "H",
        "(Landroid/widget/Button;Ljava/lang/CharSequence;)V",
        "E",
        "(Landroid/widget/Button;)V",
        "G",
        "LI2/T;",
        "e",
        "Le7/g;",
        "x",
        "()LI2/T;",
        "vm",
        "LI2/T$b$a;",
        "i",
        "LI2/T$b$a;",
        "currentConfiguration",
        "j",
        "LI2/T$c;",
        "currentPromotionConfiguration",
        "k",
        "LV1/e$a;",
        "currentPremiumState",
        "LJ5/a;",
        "",
        "l",
        "LJ5/a;",
        "getStateBox",
        "()LJ5/a;",
        "setStateBox",
        "(LJ5/a;)V",
        "stateBox",
        "m",
        "Landroid/widget/Button;",
        "Lm3/e;",
        "n",
        "t",
        "()Lm3/e;",
        "bus",
        "Ljava/util/ArrayList;",
        "Lp3/a;",
        "Lkotlin/collections/ArrayList;",
        "o",
        "Ljava/util/ArrayList;",
        "subscriptions",
        "a",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final e:Le7/g;

.field public i:LI2/T$b$a;

.field public j:LI2/T$c;

.field public k:LV1/e$a;

.field public l:LJ5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ5/a<",
            "Ljava/lang/Object;",
            "LV1/e$a;",
            ">;"
        }
    .end annotation
.end field

.field public m:Landroid/widget/Button;

.field public final n:Le7/g;

.field public final o:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lp3/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(I)V
    .locals 4

    .line 1
    invoke-direct {p0, p1}, Landroidx/fragment/app/Fragment;-><init>(I)V

    .line 2
    .line 3
    .line 4
    new-instance p1, LV1/e$o;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p1, v0}, LV1/e$o;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-class v1, LI2/T;

    .line 11
    .line 12
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    new-instance v2, LV1/e$p;

    .line 17
    .line 18
    invoke-direct {v2, p0}, LV1/e$p;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 19
    .line 20
    .line 21
    new-instance v3, LV1/e$q;

    .line 22
    .line 23
    invoke-direct {v3, v0, p0}, LV1/e$q;-><init>(Lt7/a;Landroidx/fragment/app/Fragment;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0, v1, v2, v3, p1}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, LV1/e;->e:Le7/g;

    .line 31
    .line 32
    sget-object p1, LV1/e$a;->Undefined:LV1/e$a;

    .line 33
    .line 34
    iput-object p1, p0, LV1/e;->k:LV1/e$a;

    .line 35
    .line 36
    sget-object p1, Lv3/d;->a:Lv3/d;

    .line 37
    .line 38
    new-instance p1, LV1/e$r;

    .line 39
    .line 40
    invoke-direct {p1, v0}, LV1/e$r;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p1}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, LV1/e;->n:Le7/g;

    .line 48
    .line 49
    new-instance p1, Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, LV1/e;->o:Ljava/util/ArrayList;

    .line 55
    .line 56
    return-void
.end method

.method public static final F(LV1/e;LI2/T$b$a;Landroid/view/View;)V
    .locals 11

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$config"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p1}, LI2/T$b$a;->e()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p1}, LI2/T$b$a;->a()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    invoke-virtual {p1}, LI2/T$b$a;->c()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {p0}, LV1/e;->x()LI2/T;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    invoke-virtual {p0}, LV1/e;->u()Lz/e;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    invoke-static {p2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    new-instance v9, LV1/e$g;

    .line 42
    .line 43
    invoke-direct {v9, p0}, LV1/e$g;-><init>(LV1/e;)V

    .line 44
    .line 45
    .line 46
    new-instance v10, LV1/e$h;

    .line 47
    .line 48
    invoke-direct {v10, p0}, LV1/e$h;-><init>(LV1/e;)V

    .line 49
    .line 50
    .line 51
    move-object v1, p0

    .line 52
    move-object v8, p2

    .line 53
    invoke-static/range {v1 .. v10}, Lw2/i;->a(Lw2/d;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LM5/a;Lz/e;Landroid/view/View;Lt7/a;Lkotlin/jvm/functions/Function1;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public static final I(LV1/e;LI2/T$b$a;Landroid/view/View;)V
    .locals 7

    .line 1
    const-string p2, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "$config"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LV1/e;->x()LI2/T;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    sget-object v0, Lz/d;->GetTrialClick:Lz/d;

    .line 16
    .line 17
    invoke-virtual {p0}, LV1/e;->u()Lz/e;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p2, v0, v1}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, LV1/e;->x()LI2/T;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p2}, LI2/T;->u()V

    .line 29
    .line 30
    .line 31
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 32
    .line 33
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    invoke-virtual {p1}, LI2/T$b$a;->b()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const/16 v5, 0xc

    .line 45
    .line 46
    const/4 v6, 0x0

    .line 47
    const/4 v3, 0x0

    .line 48
    const/4 v4, 0x0

    .line 49
    invoke-static/range {v0 .. v6}, Lg5/k;->F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public static final K(LV1/e;Ljava/lang/String;LI2/T$b$a;Landroid/widget/Button;Landroid/view/View;)V
    .locals 7

    .line 1
    const-string p4, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p4, "$config"

    .line 7
    .line 8
    invoke-static {p2, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p4, "$positiveButton"

    .line 12
    .line 13
    invoke-static {p3, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, LV1/e;->x()LI2/T;

    .line 17
    .line 18
    .line 19
    move-result-object p4

    .line 20
    sget-object v0, Lz/d;->PurchaseClick:Lz/d;

    .line 21
    .line 22
    invoke-virtual {p0}, LV1/e;->u()Lz/e;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p4, v0, v1}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, LV1/e;->x()LI2/T;

    .line 30
    .line 31
    .line 32
    move-result-object p4

    .line 33
    invoke-virtual {p4}, LI2/T;->u()V

    .line 34
    .line 35
    .line 36
    if-nez p1, :cond_0

    .line 37
    .line 38
    invoke-virtual {p2}, LI2/T$b$a;->d()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    :cond_0
    move-object v2, p1

    .line 43
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 44
    .line 45
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    if-nez v1, :cond_1

    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    const/16 v5, 0x8

    .line 53
    .line 54
    const/4 v6, 0x0

    .line 55
    const/4 v4, 0x0

    .line 56
    move-object v3, p3

    .line 57
    invoke-static/range {v0 .. v6}, Lg5/k;->F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public static final O(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;
    .locals 4

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "insets"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Landroidx/core/view/WindowInsetsCompat$Type;->navigationBars()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1, v0}, Landroidx/core/view/WindowInsetsCompat;->getInsets(I)Landroidx/core/graphics/Insets;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "getInsets(...)"

    .line 20
    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget v0, v0, Landroidx/core/graphics/Insets;->bottom:I

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    invoke-virtual {p0, v1, v2, v3, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 39
    .line 40
    .line 41
    return-object p1
.end method

.method public static synthetic g(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LV1/e;->O(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(LV1/e;Ljava/lang/String;LI2/T$b$a;Landroid/widget/Button;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LV1/e;->K(LV1/e;Ljava/lang/String;LI2/T$b$a;Landroid/widget/Button;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(LV1/e;LI2/T$b$a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LV1/e;->F(LV1/e;LI2/T$b$a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(LV1/e;LI2/T$b$a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LV1/e;->I(LV1/e;LI2/T$b$a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic l(LV1/e;)LV1/e$a;
    .locals 0

    .line 1
    iget-object p0, p0, LV1/e;->k:LV1/e$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic m(LV1/e;Landroid/content/Context;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV1/e;->v(Landroid/content/Context;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic n(LV1/e;Lw2/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV1/e;->z(Lw2/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic o(LV1/e;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LV1/e;->C()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic p(LV1/e;LI2/T$b$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV1/e;->i:LI2/T$b$a;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic q(LV1/e;LV1/e$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV1/e;->k:LV1/e$a;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic r(LV1/e;LI2/T$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV1/e;->j:LI2/T$c;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic s(LV1/e;LI2/T$d;)LV1/e$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV1/e;->P(LI2/T$d;)LV1/e$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final t()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, LV1/e;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/e;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public A(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string v0, "positiveButton"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "neutralButton"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "alreadyPurchasedButton"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "preloader"

    .line 17
    .line 18
    invoke-static {p4, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public B(LI2/T$c;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final C()V
    .locals 2

    .line 1
    iget-object v0, p0, LV1/e;->k:LV1/e$a;

    .line 2
    .line 3
    sget-object v1, LV1/e$a;->Undefined:LV1/e$a;

    .line 4
    .line 5
    if-eq v0, v1, :cond_2

    .line 6
    .line 7
    sget-object v1, LV1/e$a;->Premium:LV1/e$a;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, LV1/e;->m:Landroid/widget/Button;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    invoke-virtual {p0}, LV1/e;->w()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-virtual {p0, v0, v1}, LV1/e;->J(Landroid/widget/Button;I)V

    .line 22
    .line 23
    .line 24
    :cond_2
    :goto_0
    return-void
.end method

.method public final D(LV1/e$a;)Le7/E;
    .locals 1

    .line 1
    const-string v0, "premiumState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LV1/e;->l:LJ5/a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LJ5/a;->a(Lu3/c;)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Le7/E;->a:Le7/E;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    return-object p1
.end method

.method public final E(Landroid/widget/Button;)V
    .locals 2

    .line 1
    const-string v0, "alreadyPurchasedButton"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LV1/e;->i:LI2/T$b$a;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-static {p1}, LW4/r;->c(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    new-instance v1, LV1/b;

    .line 15
    .line 16
    invoke-direct {v1, p0, v0}, LV1/b;-><init>(LV1/e;LI2/T$b$a;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final G(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V
    .locals 10

    .line 1
    const-string v0, "positiveButton"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "neutralButton"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "alreadyPurchasedButton"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "preloader"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LV1/e;->m:Landroid/widget/Button;

    .line 22
    .line 23
    new-instance v0, LJ5/b;

    .line 24
    .line 25
    new-instance v1, Ljava/lang/Object;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-direct {v0, v1}, LJ5/b;-><init>(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    sget-object v1, LV1/e$a;->Undefined:LV1/e$a;

    .line 34
    .line 35
    new-instance v2, LV1/e$i;

    .line 36
    .line 37
    invoke-direct {v2, p1, p2, p3, p4}, LV1/e$i;-><init>(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sget-object v2, LV1/e$a;->FreeTrialAvailable:LV1/e$a;

    .line 45
    .line 46
    new-instance v9, LV1/e$j;

    .line 47
    .line 48
    move-object v3, v9

    .line 49
    move-object v4, p4

    .line 50
    move-object v5, p1

    .line 51
    move-object v6, p2

    .line 52
    move-object v7, p3

    .line 53
    move-object v8, p0

    .line 54
    invoke-direct/range {v3 .. v8}, LV1/e$j;-><init>(Landroid/view/View;Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;LV1/e;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v2, v9}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sget-object v2, LV1/e$a;->FreeTrialUnavailable:LV1/e$a;

    .line 62
    .line 63
    new-instance v9, LV1/e$k;

    .line 64
    .line 65
    move-object v3, v9

    .line 66
    invoke-direct/range {v3 .. v8}, LV1/e$k;-><init>(Landroid/view/View;Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;LV1/e;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v2, v9}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sget-object v2, LV1/e$a;->Trial:LV1/e$a;

    .line 74
    .line 75
    new-instance v9, LV1/e$l;

    .line 76
    .line 77
    move-object v3, v9

    .line 78
    invoke-direct/range {v3 .. v8}, LV1/e$l;-><init>(Landroid/view/View;Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;LV1/e;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v2, v9}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sget-object v2, LV1/e$a;->ExpiredLicenseOrSubscription:LV1/e$a;

    .line 86
    .line 87
    new-instance v9, LV1/e$m;

    .line 88
    .line 89
    move-object v3, v9

    .line 90
    invoke-direct/range {v3 .. v8}, LV1/e$m;-><init>(Landroid/view/View;Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;LV1/e;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v2, v9}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    sget-object v2, LV1/e$a;->Premium:LV1/e$a;

    .line 98
    .line 99
    new-instance v9, LV1/e$n;

    .line 100
    .line 101
    move-object v3, v9

    .line 102
    move-object v4, p0

    .line 103
    move-object v8, p4

    .line 104
    invoke-direct/range {v3 .. v8}, LV1/e$n;-><init>(LV1/e;Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v2, v9}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p1}, LJ5/b;->b()LJ5/a;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p1, v1}, LJ5/a;->a(Lu3/c;)V

    .line 116
    .line 117
    .line 118
    iput-object p1, p0, LV1/e;->l:LJ5/a;

    .line 119
    .line 120
    return-void
.end method

.method public final H(Landroid/widget/Button;Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    const-string v0, "neutralButton"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "text"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LV1/e;->i:LI2/T$b$a;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-static {p1}, LW4/r;->c(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    new-instance p2, LV1/c;

    .line 23
    .line 24
    invoke-direct {p2, p0, v0}, LV1/c;-><init>(LV1/e;LI2/T$b$a;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final J(Landroid/widget/Button;I)V
    .locals 4

    .line 1
    const-string v0, "positiveButton"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LV1/e;->i:LI2/T$b$a;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v1, p0, LV1/e;->j:LI2/T$c;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1}, LI2/T$c;->d()LR0/a;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    move-object v1, v2

    .line 22
    :goto_0
    if-eqz v1, :cond_2

    .line 23
    .line 24
    invoke-virtual {v1}, LR0/a;->a()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    goto :goto_1

    .line 29
    :cond_2
    move-object v3, v2

    .line 30
    :goto_1
    if-eqz v1, :cond_3

    .line 31
    .line 32
    invoke-virtual {v1}, LR0/a;->b()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    :cond_3
    invoke-static {p1}, LW4/r;->c(Landroid/view/View;)V

    .line 37
    .line 38
    .line 39
    if-eqz v3, :cond_4

    .line 40
    .line 41
    if-eqz v2, :cond_4

    .line 42
    .line 43
    invoke-virtual {p1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_4
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(I)V

    .line 48
    .line 49
    .line 50
    :goto_2
    new-instance p2, LV1/a;

    .line 51
    .line 52
    invoke-direct {p2, p0, v2, v0, p1}, LV1/a;-><init>(LV1/e;Ljava/lang/String;LI2/T$b$a;Landroid/widget/Button;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public abstract L(Landroid/view/View;)V
.end method

.method public abstract M(Landroid/view/View;)V
.end method

.method public final N(Landroid/view/View;)V
    .locals 2

    .line 1
    sget v0, Le/f;->I1:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LV1/d;

    .line 8
    .line 9
    invoke-direct {v1}, LV1/d;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Landroidx/core/view/ViewCompat;->setOnApplyWindowInsetsListener(Landroid/view/View;Landroidx/core/view/OnApplyWindowInsetsListener;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1}, LV1/e;->M(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final P(LI2/T$d;)LV1/e$a;
    .locals 1

    .line 1
    sget-object v0, LV1/e$b;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_4

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_3

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_2

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-eq p1, v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x5

    .line 22
    if-ne p1, v0, :cond_0

    .line 23
    .line 24
    sget-object p1, LV1/e$a;->ExpiredLicenseOrSubscription:LV1/e$a;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    sget-object p1, LV1/e$a;->Premium:LV1/e$a;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    sget-object p1, LV1/e$a;->Trial:LV1/e$a;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    sget-object p1, LV1/e$a;->FreeTrialAvailable:LV1/e$a;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_4
    sget-object p1, LV1/e$a;->FreeTrialUnavailable:LV1/e$a;

    .line 43
    .line 44
    :goto_0
    return-object p1
.end method

.method public onDestroyView()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LV1/e;->l:LJ5/a;

    .line 3
    .line 4
    iput-object v0, p0, LV1/e;->m:Landroid/widget/Button;

    .line 5
    .line 6
    invoke-direct {p0}, LV1/e;->t()Lm3/e;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v2, p0, LV1/e;->o:Ljava/util/ArrayList;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x2

    .line 14
    invoke-static {v1, v2, v3, v4, v0}, Lm3/e$a;->c(Lm3/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 6

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/Fragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1}, LV1/e;->N(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, LV1/e;->L(Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, LV1/e;->y()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, LV1/e;->x()LI2/T;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, LI2/T;->o()Lg5/l;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    const-string v0, "getViewLifecycleOwner(...)"

    .line 31
    .line 32
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance v0, LV1/e$d;

    .line 36
    .line 37
    invoke-direct {v0, p0}, LV1/e$d;-><init>(LV1/e;)V

    .line 38
    .line 39
    .line 40
    new-instance v1, LV1/e$f;

    .line 41
    .line 42
    invoke-direct {v1, v0}, LV1/e$f;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, p2, v1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, LV1/e;->x()LI2/T;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, LI2/T;->t()V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, LV1/e;->o:Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-direct {p0}, LV1/e;->t()Lm3/e;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    new-instance v5, LV1/e$e;

    .line 62
    .line 63
    invoke-direct {v5, p0}, LV1/e$e;-><init>(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    const-class p2, Lw2/c;

    .line 67
    .line 68
    invoke-static {p2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    const/4 v2, 0x0

    .line 73
    const/4 v3, 0x1

    .line 74
    const/4 v4, 0x1

    .line 75
    invoke-interface/range {v0 .. v5}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public final u()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->SellingScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final v(Landroid/content/Context;)Ljava/lang/CharSequence;
    .locals 4

    .line 1
    iget-object v0, p0, LV1/e;->i:LI2/T$b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, LI2/T$b$a;->f()LN0/k;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v0, v1

    .line 12
    :goto_0
    instance-of v2, v0, LN0/k$k;

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    check-cast v0, LN0/k$k;

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-object v0, v1

    .line 20
    :goto_1
    if-eqz v0, :cond_3

    .line 21
    .line 22
    invoke-virtual {v0}, LN0/k$k;->a()LL0/a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {v0}, LL0/a;->b()Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-lez v2, :cond_2

    .line 39
    .line 40
    move-object v1, v0

    .line 41
    :cond_2
    if-eqz v1, :cond_3

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    const/4 v0, 0x0

    .line 49
    :goto_2
    sget v1, Le/j;->i:I

    .line 50
    .line 51
    sget v2, Le/l;->ft:I

    .line 52
    .line 53
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-static {p1, v1, v0, v2, v3}, Ly3/k;->c(Landroid/content/Context;III[Ljava/lang/Object;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    return-object p1
.end method

.method public abstract w()I
.end method

.method public final x()LI2/T;
    .locals 1

    .line 1
    iget-object v0, p0, LV1/e;->e:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/T;

    .line 8
    .line 9
    return-object v0
.end method

.method public final y()V
    .locals 4

    .line 1
    invoke-virtual {p0}, LV1/e;->x()LI2/T;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI2/T;->n()Lg5/l;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "getViewLifecycleOwner(...)"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v2, LV1/e$c;

    .line 19
    .line 20
    invoke-direct {v2, p0}, LV1/e$c;-><init>(LV1/e;)V

    .line 21
    .line 22
    .line 23
    new-instance v3, LV1/e$f;

    .line 24
    .line 25
    invoke-direct {v3, v2}, LV1/e$f;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1, v3}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final z(Lw2/c;)V
    .locals 1

    .line 1
    invoke-direct {p0}, LV1/e;->t()Lm3/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {v0, p1}, Lm3/e;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, LV1/e;->x()LI2/T;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, LI2/T;->u()V

    .line 21
    .line 22
    .line 23
    return-void
.end method
