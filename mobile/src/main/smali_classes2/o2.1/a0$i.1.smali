.class public final Lo2/a0$i;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/a0;->E()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lo2/r0$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lo2/r0$a;",
        "a",
        "()Lo2/r0$a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lo2/a0;


# direct methods
.method public constructor <init>(Lo2/a0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/a0$i;->e:Lo2/a0;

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
.method public final a()Lo2/r0$a;
    .locals 11

    .line 1
    iget-object v0, p0, Lo2/a0$i;->e:Lo2/a0;

    .line 2
    .line 3
    invoke-static {v0}, Lo2/a0;->k(Lo2/a0;)LJ/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LJ/i;->B4()LJ/l;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, LJ/l;->f()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, LJ/l;->d()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    new-instance v0, Lo2/r0$a;

    .line 25
    .line 26
    sget v4, Le/l;->Bm:I

    .line 27
    .line 28
    sget v5, Le/l;->xm:I

    .line 29
    .line 30
    new-instance v6, Lo2/B0;

    .line 31
    .line 32
    sget v1, Le/f;->V4:I

    .line 33
    .line 34
    const/4 v3, 0x2

    .line 35
    invoke-direct {v6, v1, v2, v3, v2}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 36
    .line 37
    .line 38
    sget-object v8, Lo2/w0$e;->a:Lo2/w0$e;

    .line 39
    .line 40
    const/16 v9, 0x8

    .line 41
    .line 42
    const/4 v10, 0x0

    .line 43
    const/4 v7, 0x0

    .line 44
    move-object v3, v0

    .line 45
    invoke-direct/range {v3 .. v10}, Lo2/r0$a;-><init>(IILo2/B0;Lo2/B0;Lo2/w0;ILkotlin/jvm/internal/h;)V

    .line 46
    .line 47
    .line 48
    move-object v2, v0

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-virtual {v0}, LJ/l;->d()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_1

    .line 55
    .line 56
    new-instance v2, Lo2/r0$a;

    .line 57
    .line 58
    sget v4, Le/l;->zm:I

    .line 59
    .line 60
    sget v5, Le/l;->Am:I

    .line 61
    .line 62
    sget-object v8, Lo2/w0$d;->a:Lo2/w0$d;

    .line 63
    .line 64
    const/16 v9, 0xc

    .line 65
    .line 66
    const/4 v10, 0x0

    .line 67
    const/4 v6, 0x0

    .line 68
    const/4 v7, 0x0

    .line 69
    move-object v3, v2

    .line 70
    invoke-direct/range {v3 .. v10}, Lo2/r0$a;-><init>(IILo2/B0;Lo2/B0;Lo2/w0;ILkotlin/jvm/internal/h;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    :goto_0
    return-object v2
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/a0$i;->a()Lo2/r0$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
