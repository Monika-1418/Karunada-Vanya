package com.karunada.vanya.data.local;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&\u00a8\u0006\t"}, d2 = {"Lcom/karunada/vanya/data/local/AppDatabase;", "Landroidx/room/RoomDatabase;", "()V", "guideDao", "Lcom/karunada/vanya/data/local/dao/GuideDao;", "historyDao", "Lcom/karunada/vanya/data/local/dao/HistoryDao;", "wildlifeDao", "Lcom/karunada/vanya/data/local/dao/WildlifeDao;", "app_debug"})
@androidx.room.Database(entities = {com.karunada.vanya.data.model.WildlifeData.class, com.karunada.vanya.data.model.SafetyGuide.class, com.karunada.vanya.data.model.UserHistory.class}, version = 2)
@androidx.room.TypeConverters(value = {com.karunada.vanya.data.local.Converters.class})
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    
    public AppDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.karunada.vanya.data.local.dao.WildlifeDao wildlifeDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.karunada.vanya.data.local.dao.GuideDao guideDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.karunada.vanya.data.local.dao.HistoryDao historyDao();
}