.class public final LH3/b;
.super Ljava/lang/Object;
.source "TvDialogCreatedEvent.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH3/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\r\u0018\u0000 \u00112\u00020\u0001:\u0001\tB\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000f\u001a\u0004\u0008\t\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "LH3/b;",
        "",
        "Lkotlin/Function0;",
        "Lm6/E;",
        "processDismiss",
        "",
        "confirmationCode",
        "<init>",
        "(LB6/a;J)V",
        "a",
        "LB6/a;",
        "b",
        "()LB6/a;",
        "setProcessDismiss",
        "(LB6/a;)V",
        "J",
        "()J",
        "c",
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
.field public static final c:LH3/b$a;


# instance fields
.field public a:LB6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB6/a<",
            "Lm6/E;",
            ">;"
        }
    .end annotation
.end field

.field public final b:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LH3/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LH3/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LH3/b;->c:LH3/b$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LB6/a;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB6/a<",
            "Lm6/E;",
            ">;J)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH3/b;->a:LB6/a;

    .line 5
    .line 6
    iput-wide p2, p0, LH3/b;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-wide v0, p0, LH3/b;->b:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final b()LB6/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LB6/a<",
            "Lm6/E;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LH3/b;->a:LB6/a;

    .line 2
    .line 3
    return-object v0
.end method
