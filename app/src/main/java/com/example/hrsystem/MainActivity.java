package com.example.hrsystem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        // 初始化底部导航栏
        initBottomNavigation();
        
        // 设置边缘到边缘显示
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    
    /**
     * 初始化底部导航栏
     */
    private void initBottomNavigation() {
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        
        // 设置默认选中首页
        bottomNavigationView.setSelectedItemId(R.id.nav_home);
        
        // 设置导航项选中监听器
        bottomNavigationView.setOnNavigationItemSelectedListener(
                new BottomNavigationView.OnNavigationItemSelectedListener() {
                    @Override
                    public boolean onNavigationItemSelected(MenuItem item) {
                        // 根据选中的导航项进行页面切换
                        if (item.getItemId() == R.id.nav_home) {
                            // 首页已经显示，无需切换
                            return true;
                        } else if (item.getItemId() == R.id.nav_attendance) {
                            // 跳转到打卡页面
                            Intent attendanceIntent = new Intent(MainActivity.this, com.example.hrsystem.ui.attendance.AttendanceActivity.class);
                            startActivity(attendanceIntent);
                            return true;
                        } else if (item.getItemId() == R.id.nav_task) {
                            // 跳转到任务列表页面
                            Intent taskIntent = new Intent(MainActivity.this, com.example.hrsystem.ui.task.TaskListActivity.class);
                            startActivity(taskIntent);
                            return true;
                        } else if (item.getItemId() == R.id.nav_profile) {
                            // 切换到个人中心页面
                            // 这里可以添加个人中心页面的跳转逻辑
                            return true;
                        }
                        return false;
                    }
                });
    }
}