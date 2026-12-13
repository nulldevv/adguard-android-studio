.class public final Ll2/X;
.super Ljava/lang/Object;
.source "FilterRuleActionSentEvent.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll2/X$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 \t2\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0006\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "Ll2/X;",
        "",
        "LT2/c;",
        "filterRuleAction",
        "<init>",
        "(LT2/c;)V",
        "a",
        "LT2/c;",
        "()LT2/c;",
        "b",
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
.field public static final b:Ll2/X$a;


# instance fields
.field public final a:LT2/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ll2/X$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ll2/X$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ll2/X;->b:Ll2/X$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LT2/c;)V
    .locals 1

    .line 1
    const-string v0, "filterRuleAction"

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
    iput-object p1, p0, Ll2/X;->a:LT2/c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()LT2/c;
    .locals 1

    .line 1
    iget-object v0, p0, Ll2/X;->a:LT2/c;

    .line 2
    .line 3
    return-object v0
.end method
