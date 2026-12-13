.class public final Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b;
.super Lkotlin/jvm/internal/r;
.source "RequestDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I;->a(LC4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LD4/g;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LD4/g;",
        "Le7/E;",
        "a",
        "(LD4/g;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

.field public final synthetic k:LT2/k;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;",
            "LT2/k;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b;->e:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b;->j:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b;->k:LT2/k;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LD4/g;)V
    .locals 5

    .line 1
    const-string v0, "$this$buttons"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b$a;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b;->e:Lkotlin/jvm/functions/Function1;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b;->i:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b;->j:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 13
    .line 14
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b;->k:LT2/k;

    .line 15
    .line 16
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b$a;-><init>(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/k;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, LD4/g;->q(Lkotlin/jvm/functions/Function1;)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b;->a(LD4/g;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
