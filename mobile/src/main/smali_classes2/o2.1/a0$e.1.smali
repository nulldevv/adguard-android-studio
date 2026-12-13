.class public final Lo2/a0$e;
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
.field public final synthetic e:Lo2/a0;


# direct methods
.method public constructor <init>(Lo2/a0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/a0$e;->e:Lo2/a0;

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
    .locals 7

    .line 1
    iget-object v0, p0, Lo2/a0$e;->e:Lo2/a0;

    .line 2
    .line 3
    invoke-static {v0}, Lo2/a0;->i(Lo2/a0;)Ly/c;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Ly/c;->d2()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iget-object v2, p0, Lo2/a0$e;->e:Lo2/a0;

    .line 12
    .line 13
    invoke-static {v2}, Lo2/a0;->n(Lo2/a0;)LY0/c;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-interface {v2}, LY0/c;->w3()Lcom/adguard/android/storage/RoutingMode;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-object v3, p0, Lo2/a0$e;->e:Lo2/a0;

    .line 22
    .line 23
    invoke-static {v3}, Lo2/a0;->m(Lo2/a0;)Lw3/f;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/4 v4, 0x1

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x0

    .line 30
    invoke-static {v3, v6, v4, v5}, Lw3/f$a;->a(Lw3/f;ZILjava/lang/Object;)Lw3/c;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    instance-of v3, v3, Lw3/c$b;

    .line 35
    .line 36
    invoke-static {v0, v1, v2, v3}, Lo2/a0;->f(Lo2/a0;ZLcom/adguard/android/storage/RoutingMode;Z)Lo2/F0;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/a0$e;->a()Lo2/F0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
