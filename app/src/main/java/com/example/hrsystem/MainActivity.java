package com.example.hrsystem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;

import com.example.hrsystem.ui.home.HomeFragment;
import com.example.hrsystem.ui.attendance.AttendanceFragment;
import com.example.hrsystem.ui.user.ProfileFragment;
import com.example.hrsystem.ui.user.LoginActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "user_prefs";
    private static final String KEY_IS_LOGGED_IN = "is_logged_in";
    
    private BottomNavigationView bottomNavigationView;
    private FragmentManager fragmentManager;
    private Fragment currentFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // 检查登录状态
        if (!isUserLoggedIn()) {
            // 如果未登录，跳转到登录页面
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }
        
        setContentView(R.layout.activity_main);
        
        // 初始化Fragment管理器
        fragmentManager = getSupportFragmentManager();
        
        // 初始化底部导航栏
        initBottomNavigation();
        
        // 默认显示首页Fragment
        if (savedInstanceState == null) {
            replaceFragment(new HomeFragment());
        }
        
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
                        // 根据选中的导航项进行Fragment切换
                        if (item.getItemId() == R.id.nav_home) {
                            replaceFragment(new HomeFragment());
                            return true;
                        } else if (item.getItemId() == R.id.nav_attendance) {
                            replaceFragment(new AttendanceFragment());
                            return true;
                        } else if (item.getItemId() == R.id.nav_profile) {
                            replaceFragment(new ProfileFragment());
                            return true;
                        }
                        return false;
                    }
                });
    }
    
    /**
     * 切换Fragment
     * @param fragment 要显示的Fragment
     */
    private void replaceFragment(Fragment fragment) {
        if (currentFragment != fragment) {
            FragmentTransaction transaction = fragmentManager.beginTransaction();
            
            // 隐藏当前Fragment
            if (currentFragment != null) {
                transaction.hide(currentFragment);
            }
            
            // 显示新Fragment
            if (fragment.isAdded()) {
                transaction.show(fragment);
            } else {
                transaction.add(R.id.fragment_container, fragment);
            }
            
            transaction.commit();
            currentFragment = fragment;
        }
    }
    
    /**
     * 检查用户是否已登录
     * @return 用户是否已登录
     */
    private boolean isUserLoggedIn() {
        SharedPreferences preferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        return preferences.getBoolean(KEY_IS_LOGGED_IN, false);
    }
}