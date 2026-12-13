.class public final Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$f;
.super Lkotlin/jvm/internal/r;
.source "RecentActivityFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->c0(LV2/l$g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/view/View;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroid/view/View;",
        "it",
        "Le7/E;",
        "a",
        "(Landroid/view/View;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LV2/l$h;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

.field public final synthetic j:Landroid/view/View;


# direct methods
.method public constructor <init>(LV2/l$h;Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$f;->e:LV2/l$h;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$f;->i:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$f;->j:Landroid/view/View;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;)V
    .locals 6

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$f;->e:LV2/l$h;

    .line 7
    .line 8
    check-cast p1, LV2/l$h$d;

    .line 9
    .line 10
    invoke-virtual {p1}, LV2/l$h$d;->b()Landroid/net/Uri;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$f;->i:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 17
    .line 18
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$f;->e:LV2/l$h;

    .line 19
    .line 20
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$f;->j:Landroid/view/View;

    .line 21
    .line 22
    check-cast p1, LV2/l$h$d;

    .line 23
    .line 24
    invoke-virtual {p1}, LV2/l$h$d;->a()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v4}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    sget v5, Le/l;->zv:I

    .line 32
    .line 33
    const-string v3, ""

    .line 34
    .line 35
    invoke-static/range {v0 .. v5}, Lg/h;->b(Landroidx/fragment/app/Fragment;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Landroid/view/View;I)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$f;->a(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
