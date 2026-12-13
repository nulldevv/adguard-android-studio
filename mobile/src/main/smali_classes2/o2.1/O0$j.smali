.class public final Lo2/O0$j;
.super Lkotlin/jvm/internal/r;
.source "UpdatesSettingsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/O0;->g()Ljava/util/List;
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
.field public final synthetic e:Lo2/O0;


# direct methods
.method public constructor <init>(Lo2/O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/O0$j;->e:Lo2/O0;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()Lo2/F0;
    .locals 6

    .line 1
    new-instance v0, Lo2/F0$g;

    .line 2
    .line 3
    sget v1, Le/l;->X4:I

    .line 4
    .line 5
    new-instance v2, Lo2/F0$g;

    .line 6
    .line 7
    iget-object v3, p0, Lo2/O0$j;->e:Lo2/O0;

    .line 8
    .line 9
    invoke-static {v3}, Lo2/O0;->c(Lo2/O0;)La1/a;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-interface {v3}, La1/a;->k2()Lcom/adguard/android/storage/UpdateChannel;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-static {v3}, Lo2/P0;->c(Lcom/adguard/android/storage/UpdateChannel;)I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x2

    .line 23
    invoke-direct {v2, v3, v4, v5, v4}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-direct {v0, v1, v2}, Lo2/F0$g;-><init>(ILjava/util/List;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/O0$j;->a()Lo2/F0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
