.class public final Lv1/d$c$p0;
.super Lkotlin/jvm/internal/r;
.source "BaseRespawnConfigurator.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv1/d$c;->a(Lv3/e;Lv3/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lo4/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lo4/b;",
        "a",
        "()Lo4/b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lv1/d;

.field public final synthetic i:Lv3/e;

.field public final synthetic j:Lv3/g;


# direct methods
.method public constructor <init>(Lv1/d;Lv3/e;Lv3/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv1/d$c$p0;->e:Lv1/d;

    .line 2
    .line 3
    iput-object p2, p0, Lv1/d$c$p0;->i:Lv3/e;

    .line 4
    .line 5
    iput-object p3, p0, Lv1/d$c$p0;->j:Lv3/g;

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
.method public final a()Lo4/b;
    .locals 3

    .line 1
    iget-object v0, p0, Lv1/d$c$p0;->e:Lv1/d;

    .line 2
    .line 3
    iget-object v1, p0, Lv1/d$c$p0;->i:Lv3/e;

    .line 4
    .line 5
    iget-object v2, p0, Lv1/d$c$p0;->j:Lv3/g;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lv1/d;->C(Lv1/d;Lv3/e;Lv3/g;)Lo4/b;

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
    invoke-virtual {p0}, Lv1/d$c$p0;->a()Lo4/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
