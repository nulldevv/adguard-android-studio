.class public interface abstract LS6/g;
.super Ljava/lang/Object;
.source "Annotations.kt"

# interfaces
.implements Ljava/lang/Iterable;
.implements LC6/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS6/g$a;,
        LS6/g$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Iterable<",
        "LS6/c;",
        ">;",
        "LC6/a;"
    }
.end annotation


# static fields
.field public static final b:LS6/g$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LS6/g$a;->a:LS6/g$a;

    .line 2
    .line 3
    sput-object v0, LS6/g;->b:LS6/g$a;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract T(Lq7/c;)Z
.end method

.method public abstract f(Lq7/c;)LS6/c;
.end method

.method public abstract isEmpty()Z
.end method
