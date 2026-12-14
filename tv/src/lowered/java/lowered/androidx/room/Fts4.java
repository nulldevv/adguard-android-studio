package lowered.androidx.room;

/** androidx.room.Fts4 */
public abstract class Fts4 {

    /** contentEntity()Ljava/lang/Class; */
    public abstract Object contentEntity();

    /** languageId()Ljava/lang/String; */
    public abstract String languageId();

    /** matchInfo()Landroidx/room/FtsOptions$MatchInfo; */
    public abstract Object matchInfo();

    /** notIndexed()[Ljava/lang/String; */
    public abstract String[] notIndexed();

    /** order()Landroidx/room/FtsOptions$Order; */
    public abstract Object order();

    /** prefix()[I */
    public abstract int[] prefix();

    /** tokenizer()Ljava/lang/String; */
    public abstract String tokenizer();

    /** tokenizerArgs()[Ljava/lang/String; */
    public abstract String[] tokenizerArgs();
}
