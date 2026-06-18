package com.example.demoproject1loginpage;

import com.example.demoproject1loginpage.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserTest {

    @Mock
    private User user;

    @BeforeEach
    void setup() {
        user = new User();
    }

    @Test
    void testGetId() {
        // Test normal case
        user.setId(1L);
        assertThat(user.getId()).isEqualTo(1L);

        // Test null case
        user.setId(null);
        assertThat(user.getId()).isNull();

        // Test edge case
        user.setId(Long.MAX_VALUE);
        assertThat(user.getId()).isEqualTo(Long.MAX_VALUE);
    }

    @Test
    void testSetId() {
        // Test normal case
        user.setId(1L);
        assertThat(user.getId()).isEqualTo(1L);

        // Test null case
        user.setId(null);
        assertThat(user.getId()).isNull();

        // Test edge case
        user.setId(Long.MIN_VALUE);
        assertThat(user.getId()).isEqualTo(Long.MIN_VALUE);
    }

    @Test
    void testGetUsername() {
        // Test normal case
        user.setUsername("test");
        assertThat(user.getUsername()).isEqualTo("test");

        // Test null case
        user.setUsername(null);
        assertThat(user.getUsername()).isNull();

        // Test edge case
        user.setUsername("");
        assertThat(user.getUsername()).isEqualTo("");
    }

    @Test
    void testSetUsername() {
        // Test normal case
        user.setUsername("test");
        assertThat(user.getUsername()).isEqualTo("test");

        // Test null case
        user.setUsername(null);
        assertThat(user.getUsername()).isNull();

        // Test edge case
        user.setUsername("a".repeat(100));
        assertThat(user.getUsername()).isEqualTo("a".repeat(100));
    }

    @Test
    void testGetPassword() {
        // Test normal case
        user.setPassword("test");
        assertThat(user.getPassword()).isEqualTo("test");

        // Test null case
        user.setPassword(null);
        assertThat(user.getPassword()).isNull();

        // Test edge case
        user.setPassword("");
        assertThat(user.getPassword()).isEqualTo("");
    }

    @Test
    void testSetPassword() {
        // Test normal case
        user.setPassword("test");
        assertThat(user.getPassword()).isEqualTo("test");

        // Test null case
        user.setPassword(null);
        assertThat(user.getPassword()).isNull();

        // Test edge case
        user.setPassword("a".repeat(100));
        assertThat(user.getPassword()).isEqualTo("a".repeat(100));
    }
}