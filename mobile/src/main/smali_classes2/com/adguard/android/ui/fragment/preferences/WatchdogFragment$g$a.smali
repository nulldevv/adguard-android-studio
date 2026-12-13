.class public final Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g$a;
.super Lkotlin/jvm/internal/r;
.source "WatchdogFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g;->a(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroidx/fragment/app/FragmentActivity;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/FragmentActivity;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g$a;->e:Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g$a;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    sget-object v0, Lg5/k;->a:Lg5/k;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g$a;->e:Landroidx/fragment/app/FragmentActivity;

    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g$a$a;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g$a;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment$g$a$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V

    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v5}, Lg5/k;->i(Lg5/k;Landroid/content/Context;Lt7/a;Lt7/a;ILjava/lang/Object;)V

    return-void
.end method
