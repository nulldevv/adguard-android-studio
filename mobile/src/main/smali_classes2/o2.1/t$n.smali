.class public final Lo2/t$n;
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

.field public final synthetic j:Lcom/adguard/android/model/filter/FilterGroup;


# direct methods
.method public constructor <init>(ZLo2/t;Lcom/adguard/android/model/filter/FilterGroup;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo2/t$n;->e:Z

    .line 2
    .line 3
    iput-object p2, p0, Lo2/t$n;->i:Lo2/t;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/t$n;->j:Lcom/adguard/android/model/filter/FilterGroup;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lo2/F0;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lo2/t$n;->e:Z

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
    iget-object v0, p0, Lo2/t$n;->i:Lo2/t;

    .line 9
    .line 10
    invoke-static {v0}, Lo2/t;->i(Lo2/t;)Lcom/adguard/android/management/filtering/a;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, Lo2/t$n;->j:Lcom/adguard/android/model/filter/FilterGroup;

    .line 15
    .line 16
    invoke-static {v0, v1, v2}, Lo2/t;->e(Lo2/t;Lcom/adguard/android/management/filtering/a;Lcom/adguard/android/model/filter/FilterGroup;)Lo2/F0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/t$n;->a()Lo2/F0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
