.class public final LW6/l;
.super Ljava/lang/Object;
.source "RuntimeSourceElementFactory.kt"

# interfaces
.implements Lg7/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LW6/l$a;
    }
.end annotation


# static fields
.field public static final a:LW6/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LW6/l;

    .line 2
    .line 3
    invoke-direct {v0}, LW6/l;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LW6/l;->a:LW6/l;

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
.method public a(Lh7/l;)Lg7/a;
    .locals 1

    .line 1
    const-string v0, "javaElement"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LW6/l$a;

    .line 7
    .line 8
    check-cast p1, LX6/p;

    .line 9
    .line 10
    invoke-direct {v0, p1}, LW6/l$a;-><init>(LX6/p;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
