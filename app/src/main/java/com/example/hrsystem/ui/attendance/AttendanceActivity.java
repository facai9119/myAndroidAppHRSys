package com.example.hrsystem.ui.attendance;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.hrsystem.R;
import com.example.hrsystem.data.model.AttendanceRecord;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * 打卡界面Activity
 * 提供签到签退功能
 */
public class AttendanceActivity extends AppCompatActivity {

    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;
    private AttendanceViewModel attendanceViewModel;
    private TextView currentTimeTextView;
    private TextView checkInTimeTextView;
    private TextView checkOutTimeTextView;
    private TextView currentLocationTextView;
    private Button checkInButton;
    private Button checkOutButton;
    private Location currentLocation;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    private SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance);

        // 初始化UI组件
        initUI();

        // 初始化ViewModel
        attendanceViewModel = new ViewModelProvider(this).get(AttendanceViewModel.class);

        // 观察加载状态
        attendanceViewModel.getIsLoading().observe(this, isLoading -> {
            checkInButton.setEnabled(!isLoading);
            checkOutButton.setEnabled(!isLoading);
        });

        // 观察错误信息
        attendanceViewModel.getErrorMessage().observe(this, errorMessage -> {
            if (errorMessage != null && !errorMessage.isEmpty()) {
                Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show();
            }
        });

        // 观察今日打卡记录
        observeTodayAttendance();

        // 获取当前时间
        updateCurrentTime();

        // 请求位置权限
        requestLocationPermission();
    }

    /**
     * 初始化UI组件
     */
    private void initUI() {
        currentTimeTextView = findViewById(R.id.current_time_text_view);
        checkInTimeTextView = findViewById(R.id.check_in_time_text_view);
        checkOutTimeTextView = findViewById(R.id.check_out_time_text_view);
        currentLocationTextView = findViewById(R.id.current_location_text_view);
        checkInButton = findViewById(R.id.check_in_button);
        checkOutButton = findViewById(R.id.check_out_button);

        // 设置签到按钮点击事件
        checkInButton.setOnClickListener(v -> performCheckIn());

        // 设置签退按钮点击事件
        checkOutButton.setOnClickListener(v -> performCheckOut());
    }

    /**
     * 请求位置权限
     */
    private void requestLocationPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, LOCATION_PERMISSION_REQUEST_CODE);
        } else {
            getCurrentLocation();
        }
    }

    /**
     * 获取当前位置
     */
    private void getCurrentLocation() {
        // 这里需要实现获取当前位置的逻辑
        // 由于简单实现，这里使用模拟位置
        String mockLocation = "北京市海淀区中关村大街1号";
        currentLocationTextView.setText("当前位置：" + mockLocation);
    }

    /**
     * 更新当前时间
     */
    private void updateCurrentTime() {
        String currentTime = dateFormat.format(new Date());
        currentTimeTextView.setText("当前时间：" + currentTime);
    }

    /**
     * 观察今日打卡记录
     */
    private void observeTodayAttendance() {
        // 假设当前用户ID为"1001"
        attendanceViewModel.getTodayAttendanceRecord("1001").observe(this, record -> {
            if (record != null) {
                // 设置签到时间
                checkInTimeTextView.setText("签到时间：" + timeFormat.format(record.getCheckInTime()));
                checkInTimeTextView.setVisibility(View.VISIBLE);
                checkInButton.setEnabled(false);
                checkInButton.setText("已签到");

                // 设置签退时间
                if (record.getCheckOutTime() != null) {
                    checkOutTimeTextView.setText("签退时间：" + timeFormat.format(record.getCheckOutTime()));
                    checkOutTimeTextView.setVisibility(View.VISIBLE);
                    checkOutButton.setEnabled(false);
                    checkOutButton.setText("已签退");
                } else {
                    checkOutButton.setEnabled(true);
                }

                // 设置打卡类型
                // 可以根据需要显示打卡类型
            }
        });
    }

    /**
     * 执行签到操作
     */
    private void performCheckIn() {
        if (currentLocation != null) {
            // 假设当前用户ID为"1001"
            // 实际应用中应该从用户信息中获取
            String location = "北京市海淀区中关村大街1号";
            attendanceViewModel.checkIn("1001", location);
        } else {
            Toast.makeText(this, "请先获取位置信息", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * 执行签退操作
     */
    private void performCheckOut() {
        if (currentLocation != null) {
            // 假设当前用户ID为"1001"
            // 实际应用中应该从用户信息中获取
            String location = "北京市海淀区中关村大街1号";
            attendanceViewModel.checkOut("1001", location);
        } else {
            Toast.makeText(this, "请先获取位置信息", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * 处理权限请求结果
     */
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                getCurrentLocation();
            } else {
                Toast.makeText(this, "需要位置权限才能打卡", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // 更新当前时间
        updateCurrentTime();
        // 获取当前位置
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            getCurrentLocation();
        }
    }
}