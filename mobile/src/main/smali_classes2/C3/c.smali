.class public final LC3/c;
.super Ljava/lang/Object;
.source "LogFailures.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC3/c$a;,
        LC3/c$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u0000 \n2\u00020\u0001:\u0002\u0005\nB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0008\u00a8\u0006\u000b"
    }
    d2 = {
        "LC3/c;",
        "",
        "<init>",
        "()V",
        "LC3/c$a;",
        "a",
        "()LC3/c$a;",
        "Lm3/c;",
        "Lm3/c;",
        "taken",
        "b",
        "logging_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final b:LC3/c$b;


# instance fields
.field public final a:Lm3/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LC3/c$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LC3/c$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LC3/c;->b:LC3/c$b;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lm3/c;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lm3/c;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LC3/c;->a:Lm3/c;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()LC3/c$a;
    .locals 2

    .line 1
    iget-object v0, p0, LC3/c;->a:Lm3/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lm3/c;->a()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x3

    .line 8
    if-le v0, v1, :cond_0

    .line 9
    .line 10
    sget-object v0, LC3/c$a;->NONE:LC3/c$a;

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    iget-object v0, p0, LC3/c;->a:Lm3/c;

    .line 14
    .line 15
    invoke-virtual {v0}, Lm3/c;->b()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-ge v0, v1, :cond_1

    .line 20
    .line 21
    sget-object v0, LC3/c$a;->WRITE:LC3/c$a;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    if-ne v0, v1, :cond_2

    .line 25
    .line 26
    sget-object v0, LC3/c$a;->NOTICE:LC3/c$a;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    sget-object v0, LC3/c$a;->NONE:LC3/c$a;

    .line 30
    .line 31
    :goto_0
    return-object v0
.end method
