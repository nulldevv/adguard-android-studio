.class public final LP7/r$a;
.super LP7/r;
.source "modifierChecks.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP7/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final d:LP7/r$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LP7/r$a;

    .line 2
    .line 3
    invoke-direct {v0}, LP7/r$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LP7/r$a;->d:LP7/r$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    sget-object v0, LP7/r$a$a;->e:LP7/r$a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "Boolean"

    .line 5
    .line 6
    invoke-direct {p0, v2, v0, v1}, LP7/r;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/h;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
