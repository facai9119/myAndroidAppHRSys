package com.example.hrsystem.data.source;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.example.hrsystem.data.model.AttendanceRecord;
import com.example.hrsystem.data.model.TaskItem;
import com.example.hrsystem.data.model.User;
import com.example.hrsystem.data.source.DateTypeConverter;

/**
 * Room数据库类
 * 连接所有DAO并提供数据库实例
 */
@Database(entities = {AttendanceRecord.class, TaskItem.class, User.class}, version = 3, exportSchema = false)
@TypeConverters({DateTypeConverter.class})
public abstract class AppDatabase extends RoomDatabase {

    // 数据库实例（单例模式）
    private static volatile AppDatabase INSTANCE;

    // 提供对AttendanceDao的访问
    public abstract AttendanceDao attendanceDao();

    // 提供对TaskDao的访问
    public abstract TaskDao taskDao();

    // 提供对UserDao的访问
    public abstract UserDao userDao();

    /**
     * 获取数据库实例的静态方法
     * 使用单例模式确保全局只有一个数据库连接
     */
    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    // 创建数据库实例
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "hr_system_database")
                            .fallbackToDestructiveMigration() // 数据库版本升级时，销毁旧数据库并创建新数据库
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    /**
     * 关闭数据库连接
     * 一般在应用退出时调用
     */
    public static void closeDatabase() {
        if (INSTANCE != null) {
            INSTANCE.close();
            INSTANCE = null;
        }
    }
}