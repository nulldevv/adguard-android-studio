.class public final Lo2/c$e$a;
.super Lkotlin/jvm/internal/r;
.source "AdvancedSettingsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/c$e;->a(ZLo2/z0;)Lo2/N0;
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
.field public final synthetic e:Z

.field public final synthetic i:Lo2/c;


# direct methods
.method public constructor <init>(ZLo2/c;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo2/c$e$a;->e:Z

    .line 2
    .line 3
    iput-object p2, p0, Lo2/c$e$a;->i:Lo2/c;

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
.method public final a()Lo2/N0;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lo2/c$e$a;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lo2/c$e$a;->i:Lo2/c;

    .line 6
    .line 7
    invoke-static {v0}, Lo2/c;->c(Lo2/c;)Lo/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Lo/a;->a()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    new-instance v0, Lo2/N0$c;

    .line 18
    .line 19
    sget-object v1, Lo2/w0$c;->a:Lo2/w0$c;

    .line 20
    .line 21
    invoke-direct {v0, v1}, Lo2/N0$c;-><init>(Lo2/w0;)V

    .line 22
    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_0
    iget-object v0, p0, Lo2/c$e$a;->i:Lo2/c;

    .line 26
    .line 27
    invoke-static {v0}, Lo2/c;->f(Lo2/c;)La1/a;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-boolean v1, p0, Lo2/c$e$a;->e:Z

    .line 32
    .line 33
    invoke-interface {v0, v1}, La1/a;->M9(Z)V

    .line 34
    .line 35
    .line 36
    sget-object v0, Lo2/N0$a;->a:Lo2/N0$a;

    .line 37
    .line 38
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/c$e$a;->a()Lo2/N0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
