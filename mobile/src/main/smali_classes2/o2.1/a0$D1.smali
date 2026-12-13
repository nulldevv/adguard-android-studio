.class public final Lo2/a0$D1;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingsCatalog.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/a0;->X(LZ0/a;LQ0/a;Lo/a;Ljava/lang/String;)Lo2/t0$g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Ljava/lang/Boolean;",
        "Lo2/z0;",
        "Lo2/N0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "",
        "enabled",
        "Lo2/z0;",
        "<anonymous parameter 1>",
        "Lo2/N0;",
        "a",
        "(ZLo2/z0;)Lo2/N0;"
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

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:LZ0/a;


# direct methods
.method public constructor <init>(LQ0/a;Lo/a;Ljava/lang/String;LZ0/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/a0$D1;->e:LQ0/a;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/a0$D1;->i:Lo/a;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/a0$D1;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/a0$D1;->k:LZ0/a;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(ZLo2/z0;)Lo2/N0;
    .locals 7

    .line 1
    const-string v0, "<anonymous parameter 1>"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p2, Lo2/a0$D1$a;

    .line 7
    .line 8
    iget-object v2, p0, Lo2/a0$D1;->e:LQ0/a;

    .line 9
    .line 10
    iget-object v3, p0, Lo2/a0$D1;->i:Lo/a;

    .line 11
    .line 12
    iget-object v5, p0, Lo2/a0$D1;->j:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v6, p0, Lo2/a0$D1;->k:LZ0/a;

    .line 15
    .line 16
    move-object v1, p2

    .line 17
    move v4, p1

    .line 18
    invoke-direct/range {v1 .. v6}, Lo2/a0$D1$a;-><init>(LQ0/a;Lo/a;ZLjava/lang/String;LZ0/a;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p2}, Lo2/c0;->d(Lt7/a;)Lo2/N0;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    check-cast p2, Lo2/z0;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Lo2/a0$D1;->a(ZLo2/z0;)Lo2/N0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
