.class public final LO1/b;
.super Ljava/lang/Object;
.source "DefaultSuggestionProvider.kt"

# interfaces
.implements LO1/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO1/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \u000c2\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\n\u00a8\u0006\r"
    }
    d2 = {
        "LO1/b;",
        "LO1/d;",
        "LO1/c;",
        "fetcher",
        "<init>",
        "(LO1/c;)V",
        "a",
        "LO1/c;",
        "LV7/k;",
        "b",
        "LV7/k;",
        "brokenCharsRegex",
        "c",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final c:LO1/b$a;


# instance fields
.field public final a:LO1/c;

.field public final b:LV7/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LO1/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LO1/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LO1/b;->c:LO1/b$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LO1/c;)V
    .locals 1

    .line 1
    const-string v0, "fetcher"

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
    iput-object p1, p0, LO1/b;->a:LO1/c;

    .line 10
    .line 11
    new-instance p1, LV7/k;

    .line 12
    .line 13
    const-string v0, "[^\\u0009\\u000a\\u000d\\u0020-\\uD7FF\\uE000-\\uFFFD]|[\\uD83D\\uFFFD\\uFE0F\\u203C\\u3010\\u3011\\u300A\\u166D\\u200C\\u202A\\u202C\\u2049\\u20E3\\u300B\\u300C\\u3030\\u065F\\u0099\\u0F3A\\u0F3B\\uF610\\uFFFC]|\ue000|\ue001"

    .line 14
    .line 15
    invoke-direct {p1, v0}, LV7/k;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LO1/b;->b:LV7/k;

    .line 19
    .line 20
    return-void
.end method
