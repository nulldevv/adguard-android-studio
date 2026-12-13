.class public final Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$a;
.super LN4/v;
.source "AllowListFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/v<",
        "Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001BY\u0012\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007\u0012$\u0010\u000e\u001a \u0012\u0004\u0012\u00020\u000c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\n0\r\u0012\u0004\u0012\u00020\n0\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$a;",
        "LN4/v;",
        "Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;",
        "",
        "title",
        "LX4/a;",
        "colorStrategy",
        "Lkotlin/Function2;",
        "",
        "",
        "Le7/E;",
        "setExclusionState",
        "Landroid/view/View;",
        "Lkotlin/Function1;",
        "showAddExclusionDialog",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;ILX4/a;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V",
        "g",
        "LX4/a;",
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
.field public final g:LX4/a;

.field public final synthetic h:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;ILX4/a;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V
    .locals 9
    .param p1    # Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "LX4/a;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroid/view/View;",
            "-",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "colorStrategy"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "setExclusionState"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "showAddExclusionDialog"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$a;->h:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$a$a;

    .line 19
    .line 20
    move-object v1, v0

    .line 21
    move v2, p2

    .line 22
    move-object v3, p5

    .line 23
    move-object v4, p1

    .line 24
    move-object v5, p4

    .line 25
    move-object v6, p3

    .line 26
    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$a$a;-><init>(ILkotlin/jvm/functions/Function2;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Lkotlin/jvm/functions/Function2;LX4/a;)V

    .line 27
    .line 28
    .line 29
    sget-object v4, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$a$b;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$a$b;

    .line 30
    .line 31
    sget-object v5, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$a$c;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$a$c;

    .line 32
    .line 33
    const/16 v7, 0x12

    .line 34
    .line 35
    const/4 v8, 0x0

    .line 36
    const/4 v3, 0x0

    .line 37
    const/4 v6, 0x0

    .line 38
    move-object v1, p0

    .line 39
    move-object v2, v0

    .line 40
    invoke-direct/range {v1 .. v8}, LN4/v;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 41
    .line 42
    .line 43
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$a;->g:LX4/a;

    .line 44
    .line 45
    return-void
.end method
