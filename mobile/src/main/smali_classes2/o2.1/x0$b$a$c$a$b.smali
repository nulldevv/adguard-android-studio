.class public final Lo2/x0$b$a$c$a$b;
.super Lkotlin/jvm/internal/r;
.source "SettingConfirmations.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/x0$b$a$c$a;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/lang/Throwable;

.field public final synthetic i:I

.field public final synthetic j:Lo2/z0;


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;ILo2/z0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/x0$b$a$c$a$b;->e:Ljava/lang/Throwable;

    .line 2
    .line 3
    iput p2, p0, Lo2/x0$b$a$c$a$b;->i:I

    .line 4
    .line 5
    iput-object p3, p0, Lo2/x0$b$a$c$a$b;->j:Lo2/z0;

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/x0$b$a$c$a$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    new-instance v0, Lo2/N0$e;

    iget-object v1, p0, Lo2/x0$b$a$c$a$b;->e:Ljava/lang/Throwable;

    invoke-direct {v0, v1}, Lo2/N0$e;-><init>(Ljava/lang/Throwable;)V

    new-instance v1, Lo2/A0$b;

    iget v2, p0, Lo2/x0$b$a$c$a$b;->i:I

    invoke-direct {v1, v2}, Lo2/A0$b;-><init>(I)V

    iget-object v2, p0, Lo2/x0$b$a$c$a$b;->j:Lo2/z0;

    invoke-static {v0, v1, v2}, Lo2/c0;->a(Lo2/N0;Lo2/A0;Lo2/z0;)V

    return-void
.end method
