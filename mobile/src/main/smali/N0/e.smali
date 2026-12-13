.class public final LN0/e;
.super Ljava/lang/Object;
.source "LicenseActivationAssistant.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN0/e$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "LN0/e;",
        "",
        "<init>",
        "()V",
        "LK0/a;",
        "plusManager",
        "Lw2/b;",
        "activationStrategy",
        "LN0/c;",
        "a",
        "(LK0/a;Lw2/b;)LN0/c;",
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
.field public static final a:LN0/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LN0/e;

    .line 2
    .line 3
    invoke-direct {v0}, LN0/e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LN0/e;->a:LN0/e;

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
.method public final a(LK0/a;Lw2/b;)LN0/c;
    .locals 6

    .line 1
    const-string v0, "plusManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "activationStrategy"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, LK0/a;->cb()LN0/k;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, LM0/a;->d(LN0/k;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x1

    .line 20
    xor-int/2addr v0, v1

    .line 21
    sget-object v2, LK0/a$a$b$a;->a:LK0/a$a$b$a;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v4, 0x2

    .line 25
    invoke-static {p1, v2, v3, v4, v3}, LK0/a$b;->a(LK0/a;LK0/a$a;LK0/a$e;ILjava/lang/Object;)LN0/k;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p1}, LM0/a;->c(LN0/k;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-static {p1}, LM0/a;->d(LN0/k;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    sget-object v3, LN0/e$a;->a:[I

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    aget v3, v3, v5

    .line 44
    .line 45
    if-eq v3, v1, :cond_3

    .line 46
    .line 47
    if-ne v3, v4, :cond_2

    .line 48
    .line 49
    if-eqz v2, :cond_0

    .line 50
    .line 51
    new-instance p1, LN0/c$b;

    .line 52
    .line 53
    invoke-direct {p1, p2}, LN0/c$b;-><init>(Lw2/b;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    if-eqz v0, :cond_1

    .line 58
    .line 59
    if-eqz p1, :cond_1

    .line 60
    .line 61
    new-instance p1, LN0/c$b;

    .line 62
    .line 63
    sget-object p2, Lw2/b;->Trial:Lw2/b;

    .line 64
    .line 65
    invoke-direct {p1, p2}, LN0/c$b;-><init>(Lw2/b;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    sget-object p1, LN0/c$a;->a:LN0/c$a;

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    new-instance p1, Le7/l;

    .line 73
    .line 74
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 75
    .line 76
    .line 77
    throw p1

    .line 78
    :cond_3
    if-eqz p1, :cond_4

    .line 79
    .line 80
    new-instance p1, LN0/c$b;

    .line 81
    .line 82
    invoke-direct {p1, p2}, LN0/c$b;-><init>(Lw2/b;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_4
    sget-object p1, LN0/c$a;->a:LN0/c$a;

    .line 87
    .line 88
    :goto_0
    return-object p1
.end method
