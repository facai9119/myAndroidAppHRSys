package com.example.hrsystem.ui.user;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.hrsystem.R;
import com.example.hrsystem.data.model.User;

/**
 * 个人中心Fragment
 * 用于展示用户的个人信息
 */
public class ProfileFragment extends Fragment {

    private TextView userNameTextView;
    private TextView employeeIdTextView;
    private TextView departmentTextView;
    private TextView positionTextView;
    private TextView emailTextView;
    private TextView phoneNumberTextView;
    private TextView entryDateTextView;
    private Button logoutButton; // 退出登录按钮
    private TextView userTypeTextView;
    private TextView statusTextView;

    public ProfileFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // 初始化UI组件
        initViews(view);

        // 加载用户信息
        loadUserInfo();

        // 设置退出登录按钮点击事件
        setupLogoutButton();

        return view;
    }

    /**
     * 初始化UI组件
     */
    private void initViews(View view) {
        userNameTextView = view.findViewById(R.id.user_name_text_view);
        employeeIdTextView = view.findViewById(R.id.employee_id_text_view);
        departmentTextView = view.findViewById(R.id.department_text_view);
        positionTextView = view.findViewById(R.id.position_text_view);
        emailTextView = view.findViewById(R.id.email_text_view);
        phoneNumberTextView = view.findViewById(R.id.phone_number_text_view);
        entryDateTextView = view.findViewById(R.id.entry_date_text_view);
        userTypeTextView = view.findViewById(R.id.user_type_text_view);
        statusTextView = view.findViewById(R.id.status_text_view);
        logoutButton = view.findViewById(R.id.sign_out_button);
    }

    /**
     * 加载用户信息
     * 这里模拟从数据库或SharedPreferences中获取用户信息
     */
    private void loadUserInfo() {
        // 模拟用户信息，实际应用中应该从数据库或API获取
        User user = getSampleUser();

        // 回显用户信息
        if (user != null) {
            userNameTextView.setText(user.getName());
            employeeIdTextView.setText(user.getEmployeeId());
            departmentTextView.setText(user.getDepartment());
            positionTextView.setText(user.getPosition());
            emailTextView.setText(user.getEmail());
            phoneNumberTextView.setText(user.getPhoneNumber());
            entryDateTextView.setText(user.getEntryDate());
            userTypeTextView.setText(user.getUserType());
            statusTextView.setText(user.isActive() ? "在职" : "离职");
        }
    }

    /**
     * 设置退出登录按钮点击事件
     */
    private void setupLogoutButton() {
        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 清除登录状态
                clearLoginState();
                // 跳转到登录页面
                navigateToLoginActivity();
            }
        });
    }

    /**
     * 清除登录状态
     */
    private void clearLoginState() {
        SharedPreferences preferences = getActivity().getSharedPreferences("user_prefs", getActivity().MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putBoolean("is_logged_in", false);
        editor.putString("phone_number", "");
        editor.apply();
    }

    /**
     * 跳转到登录页面
     */
    private void navigateToLoginActivity() {
        getActivity().finish();
    }

    /**
     * 获取示例用户信息
     */
    private User getSampleUser() {
        User user = new User();
        user.setName("张三");
        user.setEmployeeId("EMP001");
        user.setDepartment("技术部");
        user.setPosition("软件工程师");
        user.setEmail("zhangsan@example.com");
        user.setPhoneNumber("13800138000");
        user.setEntryDate("2022-01-01");
        user.setUserType("普通员工");
        user.setActive(true);
        return user;
    }
}