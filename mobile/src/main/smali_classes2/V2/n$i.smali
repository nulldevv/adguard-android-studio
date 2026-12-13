.class public final LV2/n$i;
.super Lkotlin/jvm/internal/r;
.source "SubdomainStatisticsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/n;->j(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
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
.field public final synthetic e:LV2/n;

.field public final synthetic i:Lcom/adguard/android/storage/DatePeriod;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Ljava/lang/String;


# direct methods
.method public constructor <init>(LV2/n;Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV2/n$i;->e:LV2/n;

    .line 2
    .line 3
    iput-object p2, p0, LV2/n$i;->i:Lcom/adguard/android/storage/DatePeriod;

    .line 4
    .line 5
    iput-object p3, p0, LV2/n$i;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LV2/n$i;->k:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, LV2/n$i;->l:Ljava/lang/String;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LV2/n$i;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LV2/n$i;->e:LV2/n;

    invoke-static {v0}, LV2/n;->e(LV2/n;)Lj1/c;

    move-result-object v0

    iget-object v1, p0, LV2/n$i;->i:Lcom/adguard/android/storage/DatePeriod;

    invoke-interface {v0, v1}, Lj1/c;->T(Lcom/adguard/android/storage/DatePeriod;)V

    .line 3
    iget-object v0, p0, LV2/n$i;->e:LV2/n;

    iget-object v1, p0, LV2/n$i;->j:Ljava/lang/String;

    iget-object v2, p0, LV2/n$i;->k:Ljava/lang/String;

    iget-object v3, p0, LV2/n$i;->l:Ljava/lang/String;

    invoke-virtual {v0, v1, v2, v3}, LV2/n;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
