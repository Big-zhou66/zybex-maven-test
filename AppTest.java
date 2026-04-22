package com.zybex.app;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class AppTest {
    @Test
    public void testAddition() {
        // 预期结果是2，实际故意写3，触发持续集成报错
        assertEquals("冒烟测试：加法逻辑校验", 3, 1 + 1);
    }
}