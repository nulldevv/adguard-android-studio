.class public final LH5/c;
.super Ljava/lang/Object;
.source "RegexPattern.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0019\u0010\u0008\u001a\u0004\u0018\u00010\u00062\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "LH5/c;",
        "",
        "Ljava/io/BufferedReader;",
        "Ljava/io/BufferedWriter;",
        "<init>",
        "()V",
        "",
        "text",
        "a",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "LH5/d;",
        "b",
        "LH5/d;",
        "regexPatternImpl",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:LH5/c;

.field public static final b:LH5/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LH5/c;

    .line 2
    .line 3
    invoke-direct {v0}, LH5/c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LH5/c;->a:LH5/c;

    .line 7
    .line 8
    new-instance v0, LH5/d;

    .line 9
    .line 10
    invoke-direct {v0}, LH5/d;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LH5/c;->b:LH5/d;

    .line 14
    .line 15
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
.method public final a(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LH5/c;->b:LH5/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LH5/a;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
