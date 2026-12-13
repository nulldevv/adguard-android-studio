.class public final LN0/b;
.super Ljava/lang/Object;
.source "ActiveProtectionStateImpl.kt"

# interfaces
.implements LN0/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN0/b$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nR(\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b8\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "LN0/b;",
        "LN0/a;",
        "Lm3/e;",
        "bus",
        "<init>",
        "(Lm3/e;)V",
        "LT0/i;",
        "stateInfo",
        "Le7/E;",
        "b",
        "(LT0/i;)V",
        "",
        "<set-?>",
        "a",
        "Ljava/lang/Boolean;",
        "isEnabled",
        "()Ljava/lang/Boolean;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public volatile a:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Lm3/e;)V
    .locals 7

    .line 1
    const-string v0, "bus"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v6, LN0/b$a;

    .line 10
    .line 11
    invoke-direct {v6, p0}, LN0/b$a;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const-class v0, LT0/i;

    .line 15
    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x1

    .line 22
    const/4 v5, 0x1

    .line 23
    move-object v1, p1

    .line 24
    invoke-interface/range {v1 .. v6}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static final synthetic a(LN0/b;LT0/i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN0/b;->b(LT0/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final b(LT0/i;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, LT0/i;->f()LT0/i$d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, LN0/b$b;->a:[I

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    aget p1, v0, p1

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    if-eq p1, v0, :cond_2

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    if-eq p1, v0, :cond_2

    .line 18
    .line 19
    const/4 v0, 0x3

    .line 20
    if-eq p1, v0, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x4

    .line 23
    if-eq p1, v0, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x5

    .line 26
    if-ne p1, v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance p1, Le7/l;

    .line 30
    .line 31
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 32
    .line 33
    .line 34
    throw p1

    .line 35
    :cond_1
    :goto_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 39
    .line 40
    :goto_1
    iput-object p1, p0, LN0/b;->a:Ljava/lang/Boolean;

    .line 41
    .line 42
    return-void
.end method

.method public isEnabled()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, LN0/b;->a:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method
