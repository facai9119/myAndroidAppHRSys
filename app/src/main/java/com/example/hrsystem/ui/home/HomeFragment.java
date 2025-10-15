package com.example.hrsystem.ui.home;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.hrsystem.R;
import com.example.hrsystem.data.model.User;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/**
 * 首页Fragment
 * 展示欢迎信息、功能入口和待办事项统计
 */
public class HomeFragment extends Fragment {

    private TextView dateTextView;
    private TextView completedTasksTextView;
    private TextView completedDocsTextView;
    private TextView attendanceRateTextView;
    private TextView checkInTimeTextView;
    private TextView checkOutTimeTextView;
    private Button checkInButton;
    private Button checkOutButton;
    private TextView todoCountTextView;
    private TextView viewAllTodoTextView;
    private LinearLayout todoListContainer;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // 初始化UI组件
        initViews(view);

        // 更新日期
        updateDateInfo();

        // 更新统计数据
        updateStatistics();

        // 设置功能按钮点击事件
        setupButtons();

        return view;
    }

    /**
     * 初始化UI组件
     */
    private void initViews(View view) {
        dateTextView = view.findViewById(R.id.date_text_view);
        completedTasksTextView = view.findViewById(R.id.completed_tasks_text_view);
        completedDocsTextView = view.findViewById(R.id.completed_docs_text_view);
        attendanceRateTextView = view.findViewById(R.id.attendance_rate_text_view);
        checkInTimeTextView = view.findViewById(R.id.check_in_time_text_view);
        checkOutTimeTextView = view.findViewById(R.id.check_out_time_text_view);
        checkInButton = view.findViewById(R.id.check_in_button);
        checkOutButton = view.findViewById(R.id.check_out_button);
        todoCountTextView = view.findViewById(R.id.todo_count_text_view);
        viewAllTodoTextView = view.findViewById(R.id.view_all_todo_text_view);
        todoListContainer = view.findViewById(R.id.todo_list_container);
    }

    /**
     * 更新日期信息
     */
    private void updateDateInfo() {
        // 获取当前日期
        Calendar calendar = Calendar.getInstance();
        String date = new SimpleDateFormat("yyyy年MM月dd日 EEEE", Locale.getDefault()).format(calendar.getTime());
        dateTextView.setText(date);
    }

    /**
     * 更新统计数据
     */
    private void updateStatistics() {
        // 这里应该从数据库或API获取实际的统计数据
        // 现在使用模拟数据
        completedTasksTextView.setText("5");
        completedDocsTextView.setText("3");
        attendanceRateTextView.setText("95%");
        todoCountTextView.setText("(2)");
    }

    /**
     * 设置按钮点击事件
     */
    private void setupButtons() {
        // 签到按钮点击事件
        checkInButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleCheckIn();
            }
        });

        // 签退按钮点击事件
        checkOutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleCheckOut();
            }
        });

        // 查看全部待办事项点击事件
        viewAllTodoTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewAllTodos();
            }
        });
    }

    /**
     * 处理签到
     */
    private void handleCheckIn() {
        // 获取当前时间
        String currentTime = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(Calendar.getInstance().getTime());
        checkInTimeTextView.setText(currentTime);
        checkInButton.setEnabled(false);
        checkOutButton.setEnabled(true);
        // 这里应该保存签到记录到数据库
    }

    /**
     * 处理签退
     */
    private void handleCheckOut() {
        // 获取当前时间
        String currentTime = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(Calendar.getInstance().getTime());
        checkOutTimeTextView.setText(currentTime);
        checkOutButton.setEnabled(false);
        // 这里应该保存签退记录到数据库
    }

    /**
     * 查看全部待办事项
     */
    private void viewAllTodos() {
        // 这里应该跳转到待办事项列表页面
    }
}