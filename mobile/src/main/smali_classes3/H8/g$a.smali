.class public final LH8/g$a;
.super LH8/g;
.source "modifierChecks.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH8/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final b:LH8/g$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LH8/g$a;

    .line 2
    .line 3
    invoke-direct {v0}, LH8/g$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LH8/g$a;->b:LH8/g$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-direct {p0, v0, v1}, LH8/g;-><init>(ZLkotlin/jvm/internal/h;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
