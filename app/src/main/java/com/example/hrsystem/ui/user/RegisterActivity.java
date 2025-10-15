package com.example.hrsystem.ui.user;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.hrsystem.R;
import com.example.hrsystem.data.model.User;
import com.example.hrsystem.data.repository.UserRepository;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class RegisterActivity extends AppCompatActivity {

    private EditText phoneNumberEditText;
    private EditText verificationCodeEditText;
    private EditText passwordEditText;
    private EditText confirmPasswordEditText;
    private Button getVerificationCodeButton;
    private Button registerButton;
    private Button backButton;

    private CountDownTimer countDownTimer;
    private UserRepository userRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register_activity);

        // 初始化用户仓库
        userRepository = new UserRepository(getApplication());

        // 初始化UI组件
        phoneNumberEditText = findViewById(R.id.phone_number_edit_text);
        verificationCodeEditText = findViewById(R.id.verification_code_edit_text);
        passwordEditText = findViewById(R.id.password_edit_text);
        confirmPasswordEditText = findViewById(R.id.confirm_password_edit_text);
        getVerificationCodeButton = findViewById(R.id.get_verification_code_button);
        registerButton = findViewById(R.id.register_button);
        backButton = findViewById(R.id.back_button);

        // 设置返回按钮点击事件
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // 设置获取验证码按钮点击事件
        getVerificationCodeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleGetVerificationCode();
            }
        });

        // 设置注册按钮点击事件
        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleRegister();
            }
        });
    }

    /**
     * 处理获取验证码逻辑
     */
    private void handleGetVerificationCode() {
        String phoneNumber = phoneNumberEditText.getText().toString().trim();

        // 验证手机号格式
        if (!isValidPhoneNumber(phoneNumber)) {
            Toast.makeText(this, "请输入有效的手机号码", Toast.LENGTH_SHORT).show();
            return;
        }

        // 模拟发送验证码
        Toast.makeText(this, "验证码已发送", Toast.LENGTH_SHORT).show();

        // 倒计时60秒，期间按钮不可点击
        startCountDownTimer();
    }

    /**
     * 处理注册逻辑
     */
    private void handleRegister() {
        String phoneNumber = phoneNumberEditText.getText().toString().trim();
        String verificationCode = verificationCodeEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();
        String confirmPassword = confirmPasswordEditText.getText().toString().trim();

        // 输入校验
        if (!isValidPhoneNumber(phoneNumber)) {
            Toast.makeText(this, "请输入有效的手机号码", Toast.LENGTH_SHORT).show();
            return;
        }

        if (TextUtils.isEmpty(verificationCode) || verificationCode.length() != 6) {
            Toast.makeText(this, "请输入6位验证码", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!isValidPassword(password)) {
            Toast.makeText(this, "密码长度应为6-20位", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "两次输入的密码不一致", Toast.LENGTH_SHORT).show();
            return;
        }

        // 使用回调版本检查手机号是否已存在
        userRepository.isPhoneNumberExists(phoneNumber, new UserRepository.PhoneNumberExistsCallback() {
            @Override
            public void onResult(boolean exists) {
                if (exists) {
                    // 手机号已存在
                    Toast.makeText(RegisterActivity.this, "该手机号已注册，请更换手机号", Toast.LENGTH_SHORT).show();
                } else {
                    // 手机号不存在，创建新用户并保存到数据库
                    saveNewUserToDatabase(phoneNumber, password);
                }
            }
        });
    }

    /**
     * 保存新用户到数据库
     */
    private void saveNewUserToDatabase(String phoneNumber, String password) {
        // 创建新用户对象
        User user = new User();
        user.setPhoneNumber(phoneNumber);
        user.setPassword(password);
        // 为新用户设置默认值
        user.setName("新用户");
        user.setEmployeeId(generateEmployeeId());
        user.setDepartment("待定");
        user.setPosition("待定");
        user.setEmail(phoneNumber + "@example.com");
        user.setEntryDate(getCurrentDate());
        user.setUserType("普通员工");
        user.setActive(true);

        // 保存用户到数据库
        userRepository.insert(user);

        // 注册成功后跳转到登录页面，添加过渡动画
        Toast.makeText(this, "注册成功，请登录", Toast.LENGTH_SHORT).show();
        // 延迟一小段时间让用户看到Toast提示
        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                startActivity(intent);
                // 添加页面切换动画
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();
            }
        }, 1000);
    }

    /**
     * 生成员工工号
     */
    private String generateEmployeeId() {
        // 简单生成工号：EMP+当前时间戳
        long timestamp = System.currentTimeMillis();
        return "EMP" + timestamp;
    }

    /**
     * 获取当前日期，格式为yyyy-MM-dd
     */
    private String getCurrentDate() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return dateFormat.format(new Date());
    }

    /**
     * 验证手机号格式是否正确
     */
    private boolean isValidPhoneNumber(String phoneNumber) {
        // 简单的手机号格式校验，中国大陆手机号通常为11位数字
        return !TextUtils.isEmpty(phoneNumber) && phoneNumber.length() == 11 && phoneNumber.matches("[0-9]+");
    }

    /**
     * 验证密码格式是否正确
     */
    private boolean isValidPassword(String password) {
        // 密码长度校验
        return !TextUtils.isEmpty(password) && password.length() >= 6 && password.length() <= 20;
    }

    /**
     * 开始倒计时
     */
    private void startCountDownTimer() {
        getVerificationCodeButton.setEnabled(false);

        countDownTimer = new CountDownTimer(60000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                getVerificationCodeButton.setText("重新获取(" + millisUntilFinished / 1000 + ")");
            }

            @Override
            public void onFinish() {
                getVerificationCodeButton.setEnabled(true);
                getVerificationCodeButton.setText("获取验证码");
            }
        };

        countDownTimer.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // 确保在Activity销毁时取消倒计时
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}