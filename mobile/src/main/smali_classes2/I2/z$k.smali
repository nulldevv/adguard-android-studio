.class public final LI2/z$k;
.super Lkotlin/jvm/internal/r;
.source "FiltersGroupViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/z;->r(Lp1/d;)LD/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LD/c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LD/c;",
        "a",
        "()LD/c;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LI2/z;

.field public final synthetic i:Lp1/d;


# direct methods
.method public constructor <init>(LI2/z;Lp1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/z$k;->e:LI2/z;

    .line 2
    .line 3
    iput-object p2, p0, LI2/z$k;->i:Lp1/d;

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
.method public final a()LD/c;
    .locals 2

    .line 1
    iget-object v0, p0, LI2/z$k;->e:LI2/z;

    .line 2
    .line 3
    invoke-static {v0}, LI2/z;->d(LI2/z;)Lcom/adguard/android/management/filtering/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LI2/z$k;->i:Lp1/d;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->qb(Lp1/d;)LD/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/z$k;->a()LD/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
