.class public final LN0/g$f;
.super Ljava/lang/Object;
.source "ProtectionManager.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN0/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "f"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0007\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0008R\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u0008R\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u0008\u00a8\u0006\u000e"
    }
    d2 = {
        "LN0/g$f;",
        "",
        "<init>",
        "(LN0/g;)V",
        "Lm6/E;",
        "a",
        "()V",
        "",
        "Ljava/lang/String;",
        "ACTION_START",
        "b",
        "ACTION_STOP",
        "c",
        "ACTION_PAUSE",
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
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final synthetic d:LN0/g;


# direct methods
.method public constructor <init>(LN0/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LN0/g$f;->d:LN0/g;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string/jumbo p1, "start"

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LN0/g$f;->a:Ljava/lang/String;

    .line 10
    .line 11
    const-string/jumbo p1, "stop"

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LN0/g$f;->b:Ljava/lang/String;

    .line 15
    .line 16
    const-string p1, "pause"

    .line 17
    .line 18
    iput-object p1, p0, LN0/g$f;->c:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, LN0/g$f;->d:LN0/g;

    .line 2
    .line 3
    invoke-static {v0}, LN0/g;->m(LN0/g;)Lk/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LN0/g$f;->a:Ljava/lang/String;

    .line 8
    .line 9
    new-instance v2, LN0/g$f$a;

    .line 10
    .line 11
    iget-object v3, p0, LN0/g$f;->d:LN0/g;

    .line 12
    .line 13
    invoke-direct {v2, v3}, LN0/g$f$a;-><init>(LN0/g;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1, v2}, Lk/b;->T0(Ljava/lang/String;Lk/a;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LN0/g$f;->d:LN0/g;

    .line 20
    .line 21
    invoke-static {v0}, LN0/g;->m(LN0/g;)Lk/b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, LN0/g$f;->b:Ljava/lang/String;

    .line 26
    .line 27
    new-instance v2, LN0/g$f$b;

    .line 28
    .line 29
    iget-object v3, p0, LN0/g$f;->d:LN0/g;

    .line 30
    .line 31
    invoke-direct {v2, v3}, LN0/g$f$b;-><init>(LN0/g;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v0, v1, v2}, Lk/b;->T0(Ljava/lang/String;Lk/a;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, LN0/g$f;->d:LN0/g;

    .line 38
    .line 39
    invoke-static {v0}, LN0/g;->m(LN0/g;)Lk/b;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget-object v1, p0, LN0/g$f;->c:Ljava/lang/String;

    .line 44
    .line 45
    new-instance v2, LN0/g$f$c;

    .line 46
    .line 47
    iget-object v3, p0, LN0/g$f;->d:LN0/g;

    .line 48
    .line 49
    invoke-direct {v2, v3}, LN0/g$f$c;-><init>(LN0/g;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v0, v1, v2}, Lk/b;->T0(Ljava/lang/String;Lk/a;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method
