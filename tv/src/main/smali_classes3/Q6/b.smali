.class public final LQ6/b;
.super LO6/h;
.source "JvmBuiltInsCustomizer.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LQ6/b$a;
    }
.end annotation


# static fields
.field public static final h:LQ6/b$a;

.field public static final i:LO6/h;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LQ6/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LQ6/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LQ6/b;->h:LQ6/b$a;

    .line 8
    .line 9
    new-instance v0, LQ6/b;

    .line 10
    .line 11
    invoke-direct {v0}, LQ6/b;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, LQ6/b;->i:LO6/h;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    new-instance v0, LH7/f;

    .line 2
    .line 3
    const-string v1, "FallbackBuiltIns"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LH7/f;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, v0}, LO6/h;-><init>(LH7/n;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p0, v0}, LO6/h;->f(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static final synthetic F0()LO6/h;
    .locals 1

    .line 1
    sget-object v0, LQ6/b;->i:LO6/h;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public G0()LT6/c$a;
    .locals 1

    .line 1
    sget-object v0, LT6/c$a;->a:LT6/c$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic M()LT6/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, LQ6/b;->G0()LT6/c$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
