.class public final Lo2/a0$f;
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
    iput-object p1, p0, Lo2/a0$f;->e:Lo2/a0;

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
    .locals 12

    .line 1
    iget-object v0, p0, Lo2/a0$f;->e:Lo2/a0;

    .line 2
    .line 3
    invoke-static {v0}, Lo2/a0;->i(Lo2/a0;)Ly/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ly/c;->d2()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x2

    .line 12
    const/4 v2, 0x0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Lo2/r0$a;

    .line 16
    .line 17
    sget v4, Le/l;->ym:I

    .line 18
    .line 19
    sget v5, Le/l;->xm:I

    .line 20
    .line 21
    new-instance v6, Lo2/B0;

    .line 22
    .line 23
    sget v3, Le/f;->v4:I

    .line 24
    .line 25
    invoke-direct {v6, v3, v2, v1, v2}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 26
    .line 27
    .line 28
    sget-object v8, Lo2/w0$b;->a:Lo2/w0$b;

    .line 29
    .line 30
    const/16 v9, 0x8

    .line 31
    .line 32
    const/4 v10, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    move-object v3, v0

    .line 35
    invoke-direct/range {v3 .. v10}, Lo2/r0$a;-><init>(IILo2/B0;Lo2/B0;Lo2/w0;ILkotlin/jvm/internal/h;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    move-object v2, v0

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    iget-object v0, p0, Lo2/a0$f;->e:Lo2/a0;

    .line 41
    .line 42
    invoke-static {v0}, Lo2/a0;->n(Lo2/a0;)LY0/c;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-interface {v0}, LY0/c;->w3()Lcom/adguard/android/storage/RoutingMode;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sget-object v3, Lcom/adguard/android/storage/RoutingMode;->ManualProxy:Lcom/adguard/android/storage/RoutingMode;

    .line 51
    .line 52
    if-ne v0, v3, :cond_1

    .line 53
    .line 54
    new-instance v0, Lo2/r0$a;

    .line 55
    .line 56
    sget v5, Le/l;->Em:I

    .line 57
    .line 58
    sget v6, Le/l;->Fm:I

    .line 59
    .line 60
    new-instance v7, Lo2/B0;

    .line 61
    .line 62
    sget v3, Le/f;->o5:I

    .line 63
    .line 64
    invoke-direct {v7, v3, v2, v1, v2}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 65
    .line 66
    .line 67
    new-instance v8, Lo2/B0;

    .line 68
    .line 69
    sget v3, Le/f;->o5:I

    .line 70
    .line 71
    invoke-direct {v8, v3, v2, v1, v2}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 72
    .line 73
    .line 74
    const/16 v10, 0x10

    .line 75
    .line 76
    const/4 v11, 0x0

    .line 77
    const/4 v9, 0x0

    .line 78
    move-object v4, v0

    .line 79
    invoke-direct/range {v4 .. v11}, Lo2/r0$a;-><init>(IILo2/B0;Lo2/B0;Lo2/w0;ILkotlin/jvm/internal/h;)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    :goto_1
    return-object v2
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/a0$f;->a()Lo2/r0$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
