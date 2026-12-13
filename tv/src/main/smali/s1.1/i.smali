.class public final Ls1/i;
.super Ljava/lang/Object;
.source "PresetDnsFilterLocalizationsSource.kt"

# interfaces
.implements Ls1/d;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Ls1/i;",
        "Ls1/d;",
        "La3/c;",
        "jsonSerializer",
        "<init>",
        "(La3/c;)V",
        "Lj1/a;",
        "a",
        "()Lj1/a;",
        "La3/c;",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:La3/c;


# direct methods
.method public constructor <init>(La3/c;)V
    .locals 1

    .line 1
    const-string v0, "jsonSerializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Ls1/i;->a:La3/c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a()Lj1/a;
    .locals 4

    .line 1
    sget-object v0, Lt4/b;->a:Lt4/b;

    .line 2
    .line 3
    sget-object v1, Lj1/a;->j:Lj1/a$c;

    .line 4
    .line 5
    iget-object v2, p0, Ls1/i;->a:La3/c;

    .line 6
    .line 7
    const-string v3, "/preset/dns_filters_i18n.json"

    .line 8
    .line 9
    invoke-virtual {v0, v3}, Lt4/b;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v3, 0x0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    move-object v0, v3

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-interface {v2, v0, v1}, La3/c;->a(Ljava/lang/String;La3/a;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :goto_0
    check-cast v0, Lj1/a;

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    new-instance v0, Lj1/a;

    .line 27
    .line 28
    const/4 v1, 0x3

    .line 29
    invoke-direct {v0, v3, v3, v1, v3}, Lj1/a;-><init>(Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/internal/h;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-object v0
.end method
