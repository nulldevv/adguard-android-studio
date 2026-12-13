.class public final LI2/z$e;
.super Lkotlin/jvm/internal/r;
.source "FiltersGroupViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/z;->g(Lp1/d;ILjava/lang/String;)V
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
.field public final synthetic e:LI2/z;

.field public final synthetic i:Lp1/d;

.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/String;


# direct methods
.method public constructor <init>(LI2/z;Lp1/d;ILjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/z$e;->e:LI2/z;

    .line 2
    .line 3
    iput-object p2, p0, LI2/z$e;->i:Lp1/d;

    .line 4
    .line 5
    iput p3, p0, LI2/z$e;->j:I

    .line 6
    .line 7
    iput-object p4, p0, LI2/z$e;->k:Ljava/lang/String;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/z$e;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LI2/z$e;->e:LI2/z;

    invoke-static {v0}, LI2/z;->d(LI2/z;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget-object v1, p0, LI2/z$e;->i:Lp1/d;

    iget v2, p0, LI2/z$e;->j:I

    iget-object v3, p0, LI2/z$e;->k:Ljava/lang/String;

    invoke-interface {v0, v1, v2, v3}, Lcom/adguard/android/management/filtering/a;->c4(Lp1/d;ILjava/lang/String;)Lp1/d;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, LI2/z$e;->e:LI2/z;

    sget-object v1, Lcom/adguard/android/model/filter/FilterGroup;->Custom:Lcom/adguard/android/model/filter/FilterGroup;

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, LI2/z;->e(LI2/z;Lcom/adguard/android/model/filter/FilterGroup;Z)V

    :cond_0
    return-void
.end method
