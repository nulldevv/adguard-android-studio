.class public final Lo2/t$k;
.super Lkotlin/jvm/internal/r;
.source "FiltersCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/t;->a()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lo2/F0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lo2/F0;",
        "a",
        "()Lo2/F0;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Z

.field public final synthetic i:Lo2/t;

.field public final synthetic j:Lp1/d;

.field public final synthetic k:Lcom/adguard/android/model/filter/FilterGroup;


# direct methods
.method public constructor <init>(ZLo2/t;Lp1/d;Lcom/adguard/android/model/filter/FilterGroup;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo2/t$k;->e:Z

    .line 2
    .line 3
    iput-object p2, p0, Lo2/t$k;->i:Lo2/t;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/t$k;->j:Lp1/d;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/t$k;->k:Lcom/adguard/android/model/filter/FilterGroup;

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
.method public final a()Lo2/F0;
    .locals 4

    .line 1
    iget-boolean v0, p0, Lo2/t$k;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lo2/F0$e;->a:Lo2/F0$e;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lo2/t$k;->i:Lo2/t;

    .line 9
    .line 10
    invoke-static {v0}, Lo2/t;->i(Lo2/t;)Lcom/adguard/android/management/filtering/a;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, Lo2/t$k;->j:Lp1/d;

    .line 15
    .line 16
    invoke-virtual {v2}, Lp1/d;->b()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    iget-object v3, p0, Lo2/t$k;->k:Lcom/adguard/android/model/filter/FilterGroup;

    .line 21
    .line 22
    invoke-static {v0, v1, v2, v3}, Lo2/t;->g(Lo2/t;Lcom/adguard/android/management/filtering/a;ILcom/adguard/android/model/filter/FilterGroup;)Lo2/F0;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :goto_0
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/t$k;->a()Lo2/F0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
