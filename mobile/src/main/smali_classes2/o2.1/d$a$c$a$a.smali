.class public final Lo2/d$a$c$a$a;
.super Lkotlin/jvm/internal/r;
.source "AutomationSettingActions.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/d$a$c$a;->b(LD4/e;)V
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
.field public final synthetic e:Lm/b;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lm/b;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/d$a$c$a$a;->e:Lm/b;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/d$a$c$a$a;->i:Ljava/lang/String;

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
    iget-object v0, p0, Lo2/d$a$c$a$a;->e:Lm/b;

    .line 2
    .line 3
    iget-object v1, p0, Lo2/d$a$c$a$a;->i:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lm/b;->w(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lo2/N0$a;->a:Lo2/N0$a;

    .line 9
    .line 10
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/d$a$c$a$a;->a()Lo2/N0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
