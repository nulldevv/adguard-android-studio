.class public final LS0/b$a;
.super Ljava/lang/Object;
.source "PromotionResponse.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "LS0/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "LS0/b$a;",
        "LX3/a;",
        "LS0/b;",
        "<init>",
        "()V",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)LS0/b;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final synthetic e:LS0/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LS0/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, LS0/b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LS0/b$a;->e:LS0/b$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LS0/b$a;->b(Lc4/a;)LS0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)LS0/b;
    .locals 10

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, LS0/b$c;

    .line 8
    .line 9
    const-string v1, "name"

    .line 10
    .line 11
    invoke-interface {p1, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const-string v1, "coupon"

    .line 16
    .line 17
    invoke-interface {p1, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const-string v1, "locale"

    .line 22
    .line 23
    invoke-interface {p1, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    const-string v1, "title"

    .line 28
    .line 29
    invoke-interface {p1, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    const-string v1, "description"

    .line 34
    .line 35
    invoke-interface {p1, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    const-string v1, "cta"

    .line 40
    .line 41
    sget-object v7, LS0/a;->c:LS0/a$a;

    .line 42
    .line 43
    invoke-interface {p1, v1, v7}, Lc4/a;->q(Ljava/lang/String;LX3/a;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    move-object v7, v1

    .line 48
    check-cast v7, LS0/a;

    .line 49
    .line 50
    const-string v1, "start_time_millis"

    .line 51
    .line 52
    invoke-interface {p1, v1}, Lc4/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    const-string v1, "end_time_millis"

    .line 57
    .line 58
    invoke-interface {p1, v1}, Lc4/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 59
    .line 60
    .line 61
    move-result-object v9

    .line 62
    move-object v1, v0

    .line 63
    invoke-direct/range {v1 .. v9}, LS0/b$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LS0/a;Ljava/lang/Long;Ljava/lang/Long;)V

    .line 64
    .line 65
    .line 66
    return-object v0
.end method
