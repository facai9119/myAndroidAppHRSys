package com.example.hrsystem.data.repository;

import android.app.Application;
import android.os.AsyncTask;

import androidx.lifecycle.LiveData;

import com.example.hrsystem.data.model.TaskItem;
import com.example.hrsystem.data.source.AppDatabase;
import com.example.hrsystem.data.source.TaskDao;

import java.util.List;
import java.util.concurrent.ExecutionException;

/**
 * 任务仓库类
 * 处理待办/待阅事项相关的数据业务逻辑
 */
public class TaskRepository {

    private TaskDao taskDao;
    private LiveData<List<TaskItem>> allTasks;

    /**
     * 构造方法
     */
    public TaskRepository(Application application) {
        AppDatabase database = AppDatabase.getDatabase(application);
        taskDao = database.taskDao();
        allTasks = taskDao.getAllTasks();
    }

    /**
     * 获取所有任务
     */
    public LiveData<List<TaskItem>> getAllTasks() {
        return allTasks;
    }

    /**
     * 根据任务类型获取任务
     */
    public LiveData<List<TaskItem>> getTasksByType(String taskType) {
        return taskDao.getTasksByType(taskType);
    }

    /**
     * 根据任务状态获取任务
     */
    public LiveData<List<TaskItem>> getTasksByStatus(String status) {
        return taskDao.getTasksByStatus(status);
    }

    /**
     * 根据优先级获取任务
     */
    public LiveData<List<TaskItem>> getTasksByPriority(String priority) {
        return taskDao.getTasksByPriority(priority);
    }

    /**
     * 根据接收者ID获取任务
     */
    public LiveData<List<TaskItem>> getTasksByAssigneeId(String assigneeId) {
        return taskDao.getTasksByAssigneeId(assigneeId);
    }

    /**
     * 根据创建者ID获取任务
     */
    public LiveData<List<TaskItem>> getTasksByCreatorId(String creatorId) {
        return taskDao.getTasksByCreatorId(creatorId);
    }

    /**
     * 根据ID获取任务详情
     */
    public LiveData<TaskItem> getTaskById(int taskId) {
        return taskDao.getTaskById(taskId);
    }

    /**
     * 获取待办事项总数
     */
    public LiveData<Integer> getTodoTaskCount(String assigneeId) {
        return taskDao.getTodoTaskCount(assigneeId);
    }

    /**
     * 获取待阅事项总数
     */
    public LiveData<Integer> getReadTaskCount(String assigneeId) {
        return taskDao.getReadTaskCount(assigneeId);
    }

    /**
     * 获取已办事项总数
     */
    public LiveData<Integer> getDoneTaskCount(String assigneeId) {
        return taskDao.getDoneTaskCount(assigneeId);
    }

    /**
     * 获取已阅事项总数
     */
    public LiveData<Integer> getReadDoneTaskCount(String assigneeId) {
        return taskDao.getReadDoneTaskCount(assigneeId);
    }

    /**
     * 插入一条任务
     * 使用异步任务执行数据库操作
     */
    public void insert(TaskItem task) {
        new InsertTaskAsyncTask(taskDao).execute(task);
    }

    /**
     * 更新任务
     * 使用异步任务执行数据库操作
     */
    public void update(TaskItem task) {
        new UpdateTaskAsyncTask(taskDao).execute(task);
    }

    /**
     * 异步插入任务的任务
     */
    private static class InsertTaskAsyncTask extends AsyncTask<TaskItem, Void, Void> {

        private TaskDao taskDao;

        private InsertTaskAsyncTask(TaskDao taskDao) {
            this.taskDao = taskDao;
        }

        @Override
        protected Void doInBackground(TaskItem... tasks) {
            taskDao.insert(tasks[0]);
            return null;
        }
    }

    /**
     * 异步更新任务的任务
     */
    private static class UpdateTaskAsyncTask extends AsyncTask<TaskItem, Void, Void> {

        private TaskDao taskDao;

        private UpdateTaskAsyncTask(TaskDao taskDao) {
            this.taskDao = taskDao;
        }

        @Override
        protected Void doInBackground(TaskItem... tasks) {
            taskDao.update(tasks[0]);
            return null;
        }
    }

    /**
     * 获取同步的任务详情
     * 用于需要立即获取结果的场景
     */
    public TaskItem getTaskByIdSync(int taskId) {
        try {
            return new GetTaskByIdSyncTask(taskDao).execute(taskId).get();
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 同步获取任务详情的任务
     */
    private static class GetTaskByIdSyncTask extends AsyncTask<Integer, Void, TaskItem> {

        private TaskDao taskDao;

        private GetTaskByIdSyncTask(TaskDao taskDao) {
            this.taskDao = taskDao;
        }

        @Override
        protected TaskItem doInBackground(Integer... params) {
            // 使用同步方法获取数据
            // 注意：这里需要在AppDatabase中添加同步方法
            // 由于LiveData不支持同步获取，这里返回null
            // 实际实现中需要在TaskDao中添加同步查询方法
            return null;
        }
    }
}