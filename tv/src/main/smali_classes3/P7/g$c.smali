.class public final LP7/g$c;
.super LP7/g;
.source "modifierChecks.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP7/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field public static final b:LP7/g$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LP7/g$c;

    .line 2
    .line 3
    invoke-direct {v0}, LP7/g$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LP7/g$c;->b:LP7/g$c;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-direct {p0, v0, v1}, LP7/g;-><init>(ZLkotlin/jvm/internal/h;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
