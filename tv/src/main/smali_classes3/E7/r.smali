.class public interface abstract LE7/r;
.super Ljava/lang/Object;
.source "ErrorReporter.java"


# static fields
.field public static final a:LE7/r;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE7/r$a;

    .line 2
    .line 3
    invoke-direct {v0}, LE7/r$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE7/r;->a:LE7/r;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public abstract a(LR6/e;Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LR6/e;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract b(LR6/b;)V
.end method
