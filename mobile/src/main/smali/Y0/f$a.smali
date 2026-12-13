.class public final LY0/f$a;
.super Lkotlin/jvm/internal/r;
.source "ProtectionSettingsManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY0/f;-><init>(LE1/P;La1/a;LY0/d;Lm3/e;Lm3/N;)V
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
.field public final synthetic e:LY0/f;

.field public final synthetic i:Lm3/e;


# direct methods
.method public constructor <init>(LY0/f;Lm3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY0/f$a;->e:LY0/f;

    .line 2
    .line 3
    iput-object p2, p0, LY0/f$a;->i:Lm3/e;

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LY0/f$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    iget-object v0, p0, LY0/f$a;->e:LY0/f;

    invoke-static {v0}, LY0/f;->R0(LY0/f;)V

    .line 3
    iget-object v1, p0, LY0/f$a;->i:Lm3/e;

    new-instance v6, LY0/f$a$a;

    iget-object v0, p0, LY0/f$a;->e:LY0/f;

    invoke-direct {v6, v0}, LY0/f$a$a;-><init>(Ljava/lang/Object;)V

    .line 4
    const-class v0, Le4/b;

    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x1

    invoke-interface/range {v1 .. v6}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 5
    invoke-static {}, LY0/f;->z()LC3/n;

    move-result-object v0

    const-string v1, "Protection settings manager is initialized"

    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    return-void
.end method
