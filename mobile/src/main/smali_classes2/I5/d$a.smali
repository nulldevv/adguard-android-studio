.class public final LI5/d$a;
.super LI5/d;
.source "ShellResult.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI5/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LI5/d<",
        "Ljava/nio/CharBuffer;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0011"
    }
    d2 = {
        "LI5/d$a;",
        "LI5/d;",
        "Ljava/nio/CharBuffer;",
        "output",
        "<init>",
        "(Ljava/nio/CharBuffer;)V",
        "",
        "result",
        "Le7/E;",
        "a",
        "(Ljava/lang/String;)V",
        "c",
        "()V",
        "",
        "l",
        "I",
        "read",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public l:I


# direct methods
.method public constructor <init>(Ljava/nio/CharBuffer;)V
    .locals 1

    .line 1
    const-string v0, "output"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, v0}, LI5/d;-><init>(Ljava/lang/Object;LI5/d$c;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI5/d;->isCancelled()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget v0, p0, LI5/d$a;->l:I

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    add-int/2addr v0, v1

    .line 20
    invoke-virtual {p0}, LI5/d;->b()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/nio/CharBuffer;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/nio/CharBuffer;->length()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-gt v0, v1, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, LI5/d;->b()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Ljava/nio/CharBuffer;

    .line 37
    .line 38
    invoke-virtual {v0, p1}, Ljava/nio/CharBuffer;->put(Ljava/lang/String;)Ljava/nio/CharBuffer;

    .line 39
    .line 40
    .line 41
    iget v0, p0, LI5/d$a;->l:I

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    add-int/2addr v0, v1

    .line 48
    iput v0, p0, LI5/d$a;->l:I

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-virtual {p0}, LI5/d;->b()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Ljava/nio/CharBuffer;

    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/nio/CharBuffer;->length()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    iget v1, p0, LI5/d$a;->l:I

    .line 62
    .line 63
    sub-int/2addr v0, v1

    .line 64
    if-lez v0, :cond_2

    .line 65
    .line 66
    invoke-virtual {p0}, LI5/d;->b()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    check-cast v1, Ljava/nio/CharBuffer;

    .line 71
    .line 72
    invoke-virtual {p0}, LI5/d;->b()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, Ljava/nio/CharBuffer;

    .line 77
    .line 78
    invoke-virtual {v2}, Ljava/nio/CharBuffer;->length()I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    iget v3, p0, LI5/d$a;->l:I

    .line 83
    .line 84
    sub-int/2addr v2, v3

    .line 85
    const/4 v3, 0x0

    .line 86
    invoke-virtual {p1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    const-string v3, "substring(...)"

    .line 91
    .line 92
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, v2}, Ljava/nio/CharBuffer;->put(Ljava/lang/String;)Ljava/nio/CharBuffer;

    .line 96
    .line 97
    .line 98
    iget v1, p0, LI5/d$a;->l:I

    .line 99
    .line 100
    add-int/2addr v1, v0

    .line 101
    iput v1, p0, LI5/d$a;->l:I

    .line 102
    .line 103
    :cond_2
    const/4 v0, 0x1

    .line 104
    invoke-virtual {p0, v0}, LI5/d;->cancel(Z)Z

    .line 105
    .line 106
    .line 107
    :goto_0
    invoke-super {p0, p1}, LI5/d;->a(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public c()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LI5/d;->b()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/nio/CharBuffer;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/nio/CharBuffer;->flip()Ljava/nio/Buffer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v1, p0, LI5/d$a;->l:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/nio/Buffer;->limit(I)Ljava/nio/Buffer;

    .line 14
    .line 15
    .line 16
    invoke-super {p0}, LI5/d;->c()V

    .line 17
    .line 18
    .line 19
    return-void
.end method
