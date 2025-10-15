package com.example.hrsystem.ui.attendance;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;

import com.example.hrsystem.R;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * 打卡Fragment
 * 用于员工签到、签退操作，显示当前时间和位置信息
 */
public class AttendanceFragment extends Fragment {

    private TextView currentTimeTextView;
    private TextView checkInTimeTextView;
    private TextView checkOutTimeTextView;
    private TextView currentLocationTextView;
    private Button checkInButton;
    private Button checkOutButton;

    private FusedLocationProviderClient fusedLocationClient;
    private boolean isCheckedIn = false;
    private boolean isCheckedOut = false;
    private Handler handler = new Handler(Looper.getMainLooper());

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_attendance, container, false);

        // 初始化UI组件
        initViews(view);

        // 初始化位置服务
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(getActivity());

        // 更新当前时间
        updateCurrentTime();

        // 获取当前位置
        getCurrentLocation();

        // 设置打卡按钮点击事件
        setupCheckInOutButtons();

        return view;
    }

    /**
     * 初始化UI组件
     */
    private void initViews(View view) {
        currentTimeTextView = view.findViewById(R.id.current_time_text_view);
        checkInTimeTextView = view.findViewById(R.id.check_in_time_text_view);
        checkOutTimeTextView = view.findViewById(R.id.check_out_time_text_view);
        currentLocationTextView = view.findViewById(R.id.current_location_text_view);
        checkInButton = view.findViewById(R.id.check_in_button);
        checkOutButton = view.findViewById(R.id.check_out_button);

        // 初始状态下，签退按钮不可用
        checkOutButton.setEnabled(false);
    }

    /**
     * 更新当前时间
     * 每秒更新一次时间显示
     */
    private void updateCurrentTime() {
        handler.post(new Runnable() {
            @Override
            public void run() {
                // 获取当前时间
                Calendar calendar = Calendar.getInstance();
                String currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(calendar.getTime());
                currentTimeTextView.setText(currentTime);

                // 每秒更新一次
                handler.postDelayed(this, 1000);
            }
        });
    }

    /**
     * 获取当前位置
     * 需要获取位置权限
     */
    private void getCurrentLocation() {
        // 检查位置权限
        if (ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED
                && ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // 请求位置权限
            requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
            return;
        }

        // 获取当前位置
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(getActivity(), new OnSuccessListener<Location>() {
                    @Override
                    public void onSuccess(Location location) {
                        if (location != null) {
                            // 位置获取成功，显示位置信息
                            double latitude = location.getLatitude();
                            double longitude = location.getLongitude();
                            currentLocationTextView.setText("当前位置：纬度 " + latitude + "，经度 " + longitude);
                        } else {
                            // 位置获取失败，显示默认信息
                            currentLocationTextView.setText("当前位置：无法获取位置信息");
                        }
                    }
                })
                .addOnFailureListener(getActivity(), new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        // 位置获取失败，显示错误信息
                        currentLocationTextView.setText("当前位置：获取位置失败");
                    }
                });
    }

    /**
     * 设置打卡按钮点击事件
     */
    private void setupCheckInOutButtons() {
        // 签到按钮点击事件
        checkInButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isCheckedIn) {
                    // 执行签到操作
                    performCheckIn();
                } else {
                    // 已经签到，显示提示
                    Toast.makeText(getActivity(), "您今天已经签到", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 签退按钮点击事件
        checkOutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isCheckedOut && isCheckedIn) {
                    // 执行签退操作
                    performCheckOut();
                } else if (!isCheckedIn) {
                    // 尚未签到，显示提示
                    Toast.makeText(getActivity(), "请先完成签到", Toast.LENGTH_SHORT).show();
                } else {
                    // 已经签退，显示提示
                    Toast.makeText(getActivity(), "您今天已经签退", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    /**
     * 执行签到操作
     */
    private void performCheckIn() {
        // 获取当前时间作为签到时间
        String checkInTime = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
        checkInTimeTextView.setText("签到时间：" + checkInTime);
        checkInTimeTextView.setVisibility(View.VISIBLE);

        // 更新状态
        isCheckedIn = true;
        checkInButton.setText("已签到");
        checkInButton.setEnabled(false);
        checkOutButton.setEnabled(true);

        // 显示签到成功提示
        Toast.makeText(getActivity(), "签到成功", Toast.LENGTH_SHORT).show();

        // 模拟保存签到记录到数据库
        // saveAttendanceRecord(true, checkInTime, currentLocationTextView.getText().toString());
    }

    /**
     * 执行签退操作
     */
    private void performCheckOut() {
        // 获取当前时间作为签退时间
        String checkOutTime = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
        checkOutTimeTextView.setText("签退时间：" + checkOutTime);
        checkOutTimeTextView.setVisibility(View.VISIBLE);

        // 更新状态
        isCheckedOut = true;
        checkOutButton.setText("已签退");
        checkOutButton.setEnabled(false);

        // 显示签退成功提示
        Toast.makeText(getActivity(), "签退成功", Toast.LENGTH_SHORT).show();

        // 模拟保存签退记录到数据库
        // saveAttendanceRecord(false, checkOutTime, currentLocationTextView.getText().toString());
    }

    /**
     * 处理权限请求结果
     */
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // 权限被授予，重新获取位置
                getCurrentLocation();
            } else {
                // 权限被拒绝，显示提示
                Toast.makeText(getActivity(), "需要位置权限才能获取当前位置", Toast.LENGTH_SHORT).show();
                currentLocationTextView.setText("当前位置：未授予位置权限");
            }
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        // 停止更新时间
        handler.removeCallbacksAndMessages(null);
    }
}