.class public final Lo2/t$j;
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
.field public final synthetic e:Lo2/t;

.field public final synthetic i:Lp1/d;


# direct methods
.method public constructor <init>(Lo2/t;Lp1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/t$j;->e:Lo2/t;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/t$j;->i:Lp1/d;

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
.method public final a()Lo2/F0;
    .locals 4

    .line 1
    iget-object v0, p0, Lo2/t$j;->e:Lo2/t;

    .line 2
    .line 3
    invoke-static {v0}, Lo2/t;->i(Lo2/t;)Lcom/adguard/android/management/filtering/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lo2/t$j;->i:Lp1/d;

    .line 8
    .line 9
    invoke-virtual {v2}, Lp1/d;->b()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    iget-object v3, p0, Lo2/t$j;->e:Lo2/t;

    .line 14
    .line 15
    invoke-static {v3}, Lo2/t;->k(Lo2/t;)LF5/f;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-static {v0, v1, v2, v3}, Lo2/t;->h(Lo2/t;Lcom/adguard/android/management/filtering/a;ILF5/f;)Lo2/F0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/t$j;->a()Lo2/F0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
