package com.example.spring_session13.security;

import com.example.spring_session13.model.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

public class UserPrincipal implements UserDetails {

    private final User user; // Đối tượng lấy từ DB
    private final Collection<? extends GrantedAuthority> authorities; // Danh sách quyền

    // Constructor
    public UserPrincipal(User user, Collection<? extends GrantedAuthority> authorities) {
        this.user = user;
        this.authorities = authorities;
    }

    // --- CÁC PHƯƠNG THỨC CỦA USERDETAILS ---

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities; // Trả về danh sách quyền của user
    }

    @Override
    public String getPassword() {
        return user.getPassword(); // Trả về mật khẩu đã băm từ DB
    }

    @Override
    public String getUsername() {
        return user.getUsername(); // Trả về username từ DB
    }

    // Các tài khoản thường không có logic hết hạn, khóa... nên ta return true mặc định.
    // Nếu dự án thực tế có các cột is_locked, is_expired trong bảng user thì map tương ứng vào đây.

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return user.isEnabled(); // Map thẳng với cột enabled trong database
    }
}