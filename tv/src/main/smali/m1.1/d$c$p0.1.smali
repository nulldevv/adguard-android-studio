.class public final Lm1/d$c$p0;
.super Lkotlin/jvm/internal/r;
.source "BaseRespawnConfigurator.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm1/d$c;->a(Ly2/e;Ly2/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lr3/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lr3/b;",
        "a",
        "()Lr3/b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lm1/d;

.field public final synthetic i:Ly2/e;

.field public final synthetic j:Ly2/g;


# direct methods
.method public constructor <init>(Lm1/d;Ly2/e;Ly2/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm1/d$c$p0;->e:Lm1/d;

    .line 2
    .line 3
    iput-object p2, p0, Lm1/d$c$p0;->i:Ly2/e;

    .line 4
    .line 5
    iput-object p3, p0, Lm1/d$c$p0;->j:Ly2/g;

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
.method public final a()Lr3/b;
    .locals 3

    .line 1
    iget-object v0, p0, Lm1/d$c$p0;->e:Lm1/d;

    .line 2
    .line 3
    iget-object v1, p0, Lm1/d$c$p0;->i:Ly2/e;

    .line 4
    .line 5
    iget-object v2, p0, Lm1/d$c$p0;->j:Ly2/g;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lm1/d;->C(Lm1/d;Ly2/e;Ly2/g;)Lr3/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lm1/d$c$p0;->a()Lr3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
