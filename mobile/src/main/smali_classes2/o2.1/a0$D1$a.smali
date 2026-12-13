.class public final Lo2/a0$D1$a;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/a0$D1;->a(ZLo2/z0;)Lo2/N0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lo2/N0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lo2/N0;",
        "a",
        "()Lo2/N0;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LQ0/a;

.field public final synthetic i:Lo/a;

.field public final synthetic j:Z

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:LZ0/a;


# direct methods
.method public constructor <init>(LQ0/a;Lo/a;ZLjava/lang/String;LZ0/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/a0$D1$a;->e:LQ0/a;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/a0$D1$a;->i:Lo/a;

    .line 4
    .line 5
    iput-boolean p3, p0, Lo2/a0$D1$a;->j:Z

    .line 6
    .line 7
    iput-object p4, p0, Lo2/a0$D1$a;->k:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lo2/a0$D1$a;->l:LZ0/a;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a()Lo2/N0;
    .locals 3

    .line 1
    iget-object v0, p0, Lo2/a0$D1$a;->e:LQ0/a;

    .line 2
    .line 3
    invoke-interface {v0}, LQ0/a;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lo2/a0$D1$a;->i:Lo/a;

    .line 10
    .line 11
    invoke-interface {v0}, Lo/a;->a()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    iget-boolean v1, p0, Lo2/a0$D1$a;->j:Z

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    new-instance v0, Lo2/N0$c;

    .line 27
    .line 28
    new-instance v1, Lo2/w0$g;

    .line 29
    .line 30
    iget-object v2, p0, Lo2/a0$D1$a;->k:Ljava/lang/String;

    .line 31
    .line 32
    invoke-direct {v1, v2}, Lo2/w0$g;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-direct {v0, v1}, Lo2/N0$c;-><init>(Lo2/w0;)V

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    iget-object v0, p0, Lo2/a0$D1$a;->l:LZ0/a;

    .line 40
    .line 41
    invoke-interface {v0, v1}, LZ0/a;->A9(Z)V

    .line 42
    .line 43
    .line 44
    sget-object v0, Lo2/N0$a;->a:Lo2/N0$a;

    .line 45
    .line 46
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/a0$D1$a;->a()Lo2/N0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
