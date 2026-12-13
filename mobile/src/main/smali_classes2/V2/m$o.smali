.class public final LV2/m$o;
.super Lkotlin/jvm/internal/r;
.source "StatisticsViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/m;->q(Lh1/a;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;LV2/m$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lh1/a;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lh1/a;",
        "it",
        "",
        "a",
        "(Lh1/a;)Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LV2/m;

.field public final synthetic i:Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;


# direct methods
.method public constructor <init>(LV2/m;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV2/m$o;->e:LV2/m;

    .line 2
    .line 3
    iput-object p2, p0, LV2/m$o;->i:Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Lh1/a;)Ljava/lang/Boolean;
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LV2/m$o;->e:LV2/m;

    .line 7
    .line 8
    iget-object v1, p0, LV2/m$o;->i:Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 9
    .line 10
    invoke-virtual {p1}, Lh1/a;->n()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {v0, v1, p1}, LV2/m;->i(LV2/m;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lh1/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LV2/m$o;->a(Lh1/a;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
